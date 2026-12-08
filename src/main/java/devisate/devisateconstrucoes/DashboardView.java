
package devisate.devisateconstrucoes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class DashboardView extends BorderPane {

    @FXML
    private Button botaoAtualizar;

    @FXML
    private Label totalEquipamento;

    @FXML
    private Label totalClientes;

    @FXML
    private Label totalLocacoes;

    @FXML
    private VBox painelGraficoLocacoes;

    @FXML
    private VBox painelGraficoCategorias;

    private PieChart graficoCategorias;
    private LineChart<String, Number> graficoLocacoes;

    private XYChart.Series<String, Number> serieLocacoes;

    public Scene[] scenes;
    public Stage window;

    public DashboardView(Stage window, Scene[] scenes) {

        this.window = window;
        this.scenes = scenes;

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/devisate/devisateconstrucoes/views/dashboard.fxml"
                )
        );

        loader.setRoot(this);
        loader.setController(this);

        try {
            loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar dashboard", e);
        }

        iniciarDashboard();
    }

    private void iniciarDashboard() {

        botaoAtualizar.setOnAction(event -> atualizarDashboard());

        graficoLocacoes = criarGraficoLocacoes(
                LocalDate.now().getYear()
        );

        graficoCategorias = criarGrafico();

        painelGraficoLocacoes.getChildren().add(graficoLocacoes);
        painelGraficoCategorias.getChildren().add(graficoCategorias);

        atualizarDashboard();
    }

    @FXML
    public void abrirEquipamentos() {

        if (scenes[2] != null) {
            window.setScene(scenes[2]);
            window.setTitle("Equipamentos");
        }
    }

    @FXML
    public void abrirClientes() {

        if (scenes[3] != null) {
            window.setScene(scenes[3]);
            window.setTitle("Clientes");
        }
    }

    public PieChart criarGrafico() {

        graficoCategorias = new PieChart();

        graficoCategorias.getStyleClass().add("grafico");

        var css = getClass().getResource(
                "/devisate/devisateconstrucoes/css/grafico.css"
        );

        if (css != null) {
            graficoCategorias.getStylesheets().add(
                    css.toExternalForm()
            );
        }

        graficoCategorias.setData(buscarLocacoesPorCategoria());

        return graficoCategorias;
    }

    public void atualizarGraficoPizza() {

        ObservableList<PieChart.Data> novosDados =
                buscarLocacoesPorCategoria();

        graficoCategorias.setData(novosDados);
    }

    public ObservableList<PieChart.Data> buscarLocacoesPorCategoria() {

        ObservableList<PieChart.Data> dados =
                FXCollections.observableArrayList();

        String sql = """
                SELECT e.categoria, COUNT(l.id_locacao) AS quantidade
                FROM locacoes l
                JOIN vw_mostrar_equipamentos e
                ON l.id_equipamento = e.id_equipamento
                GROUP BY e.categoria
                """;

        try (Connection conexao = Conexao.getConexao();
             PreparedStatement smt = conexao.prepareStatement(sql);
             ResultSet rs = smt.executeQuery()) {

            while (rs.next()) {

                String categoria = rs.getString("categoria");
                int quantidade = rs.getInt("quantidade");

                PieChart.Data fatia =
                        new PieChart.Data(categoria, quantidade);

                fatia.setName(categoria + " (" + quantidade + ")");

                dados.add(fatia);
            }

        } catch (SQLException e) {
            System.out.println(
                    "Erro ao buscar categorias: " + e.getMessage()
            );
        }

        return dados;
    }

    public LineChart<String, Number> criarGraficoLocacoes(int ano) {

        DashboardDAO dao = new DashboardDAO();

        int[] valores = dao.buscarLocacoesPorMes(ano);

        String[] meses = {
                "Jan", "Fev", "Mar", "Abr",
                "Mai", "Jun", "Jul", "Ago",
                "Set", "Out", "Nov", "Dez"
        };

        CategoryAxis eixoX = new CategoryAxis();
        NumberAxis eixoY = new NumberAxis();

        eixoX.setLabel("Meses");
        eixoY.setLabel("Locações feitas");

        graficoLocacoes = new LineChart<>(eixoX, eixoY);

        graficoLocacoes.setAnimated(false);

        var css = getClass().getResource(
                "/devisate/devisateconstrucoes/css/graficolinha.css"
        );

        if (css != null) {
            graficoLocacoes.getStylesheets().add(
                    css.toExternalForm()
            );
        }

        serieLocacoes = new XYChart.Series<>();
        serieLocacoes.setName("Locações");

        for (int i = 0; i < 12; i++) {
            serieLocacoes.getData().add(
                    new XYChart.Data<>(meses[i], valores[i])
            );
        }

        graficoLocacoes.getData().add(serieLocacoes);

        return graficoLocacoes;
    }

    public void atualizarGraficoLocacoes(int ano) {

        DashboardDAO dao = new DashboardDAO();

        int[] valores = dao.buscarLocacoesPorMes(ano);

        for (int i = 0; i < 12; i++) {
            serieLocacoes.getData().get(i).setYValue(valores[i]);
        }
    }

    @FXML
    public void atualizarDashboard() {

        DashboardDAO dao = new DashboardDAO();

        try {

            totalEquipamento.setText(
                    String.valueOf(dao.buscarTotalProdutos())
            );

            totalClientes.setText(
                    String.valueOf(dao.buscarTotalClientes())
            );

            totalLocacoes.setText(
                    String.valueOf(dao.buscarTotalLocacoes())
            );

            atualizarGraficoPizza();
            atualizarGraficoLocacoes(LocalDate.now().getYear());

        } catch (Exception e) {

            System.out.println(
                    "Erro ao atualizar dashboard: " + e.getMessage()
            );
        }
    }
}
