package devisate.devisateconstrucoes;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class Main extends Application {

    Stage window;
    Scene start, dashboard, create, edit, listaEqui;
    Label totalClientes, totalLocacoes, totalEquipamento;
    private XYChart.Series<String, Number> serieLocacoes;
    private LineChart<String, Number> graficoLocacoes;
    private PieChart graficoCategorias;

    @Override
    public void start(Stage stage) throws Exception {
        window = stage;
        Image imagem = new Image(getClass().getResourceAsStream("/devisate/devisateconstrucoes/images/logo.png"));
        stage.getIcons().add(imagem);
        setStart();
        setDashboard();

        stage.setScene(start);
        stage.setTitle("Entrar");
        stage.show();

    }

    public void setStart() {
        Image imagem = new Image(getClass().getResourceAsStream("/devisate/devisateconstrucoes/images/logo.png"));
        ImageView imageView = new ImageView(imagem);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        Button btn = new Button("Entrar");
        btn.getStyleClass().add("btn");
        btn.setPrefWidth(200);
        btn.setPrefHeight(45);
        btn.setOnAction(e -> {
            window.setScene(dashboard);
            window.setTitle("Dashboard");
        });
        VBox entrada = new VBox();
        entrada.getStyleClass().add("fundo");


        imageView.fitWidthProperty().bind(entrada.widthProperty().multiply(0.5));

        window.fullScreenProperty().addListener((obs, oldVal, isFull) -> ajustarLogo(imageView, entrada));
        window.maximizedProperty().addListener((obs, oldVal, isMax) -> ajustarLogo(imageView, entrada));

        entrada.getChildren().addAll(imageView, btn);
        entrada.setAlignment(Pos.CENTER);
        entrada.setSpacing(25);

        start = new Scene(entrada, 800, 600);
        String css = getClass().getResource("/devisate/devisateconstrucoes/css/start.css").toExternalForm();
        start.getStylesheets().add(css);
    }


    public void setDashboard() {

        // Título
        Label titulo = new Label("Dashboard");
        titulo.getStyleClass().add("titulo");

        GridPane grid = new GridPane();
        for (int i = 0; i < 3; i++) {
            ColumnConstraints col = new ColumnConstraints();
            col.setHgrow(Priority.ALWAYS);
            col.setPercentWidth(100.0 / 3.0);
            grid.getColumnConstraints().add(col);
        }
        for (int i = 0; i < 3; i++) {
            RowConstraints row = new RowConstraints();
            row.setVgrow(Priority.ALWAYS);
            row.setPercentHeight(100.0/3.0);
            grid.getRowConstraints().add(row);
        }


        BorderPane totalEqui = cardDashboard("Equipamentos cadastrados",0,1);
        BorderPane totalClien = cardDashboard("Clientes cadastrados",0,2);
        grid.setHgap(20);
        grid.setVgap(20);
        BorderPane totalLoca = cardDashboard("Locações realizadas",0,3);
        LineChart<String, Number> graficoLinhas = criarGraficoLocacoes(LocalDate.now().getYear());
        totalLoca.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        totalEqui.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        totalClien.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        PieChart grafico = criarGrafico();
        grid.add(totalLoca, 0, 0);
        grid.add(graficoLinhas,0,1,2,1);
        grid.add(grafico,1,0,2,1);
        grid.add(totalClien,2,1);

        HBox menu =new HBox(20);
        menu.setAlignment(Pos.CENTER);
        Button btnListE =new Button("Equipamentos");
        btnListE.setOnAction(e->{
            window.setScene(listaEqui);
        });
        Button btnDash =new Button("Dashboard");
        btnDash.setOnAction(e->{
            atualizarDashboard();
        });
        Button btn_lista= new Button("Equipamentos");
        btn_lista.setOnAction(e->{
            window.setScene(listaEqui);
        });
        // Layout principal
        BorderPane layout = new BorderPane();
        layout.setTop(menu);
        layout.setCenter(grid);

        layout.getStyleClass().add("fundo");

        dashboard = new Scene(layout, 800, 600);
        String css = getClass().getResource("/devisate/devisateconstrucoes/css/dashboard.css").toExternalForm();
        dashboard.getStylesheets().add(css);
        atualizarDashboard();
    }


    private void ajustarLogo(ImageView imageView, VBox entrada) {
        if (window.isFullScreen() || window.isMaximized()) {
            imageView.fitWidthProperty().bind(entrada.widthProperty().multiply(0.25));
        } else {
            imageView.fitWidthProperty().bind(entrada.widthProperty().multiply(0.5));
        }
    }



    public PieChart criarGrafico() {

        graficoCategorias = new PieChart();

        graficoCategorias.getStyleClass().add("grafico");

        graficoCategorias.setTitle("Locações por categoria");

        graficoCategorias.getStylesheets().add(
                getClass().getResource(
                        "/devisate/devisateconstrucoes/css/grafico.css"
                ).toExternalForm()
        );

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
            System.out.println("Erro ao buscar categorias: " + e.getMessage());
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

        graficoLocacoes.setTitle("Locações em " + ano);
        graficoLocacoes.setAnimated(false);

        graficoLocacoes.getStylesheets().add(
                getClass().getResource(
                        "/devisate/devisateconstrucoes/css/graficolinha.css"
                ).toExternalForm()
        );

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

        graficoLocacoes.setTitle("Locações em " + ano);

        for (int i = 0; i < 12; i++) {

            serieLocacoes.getData().get(i).setYValue(valores[i]);

        }
    }

    public void atualizarDashboard() {

        DashboardDAO dao = new DashboardDAO();

        try {

            // Atualiza os cartões
            totalEquipamento.setText(
                    String.valueOf(dao.buscarTotalProdutos())
            );

            totalClientes.setText(
                    String.valueOf(dao.buscarTotalClientes())
            );

            totalLocacoes.setText(
                    String.valueOf(dao.buscarTotalLocacoes())
            );

            // Atualiza os gráficos
            atualizarGraficoPizza();
            atualizarGraficoLocacoes(2026);

        } catch (Exception e) {

            System.out.println(
                    "Erro ao atualizar dashboard: " + e.getMessage()
            );
        }
    }


    public BorderPane cardDashboard(String label, int info, int tipo) {

        Label total = new Label(label);
        total.getStyleClass().add("label");
        Label quantidade = new Label(Integer.toString(info));
        quantidade.getStyleClass().add("texto-dashboard");

        switch (tipo) {
            case 1 -> totalEquipamento = quantidade;
            case 2 -> totalClientes = quantidade;
            case 3 -> totalLocacoes = quantidade;
        }
        BorderPane pane = new BorderPane();
        pane.setTop(total);
        BorderPane.setAlignment(total, Pos.CENTER);
        pane.setCenter(quantidade);
        pane.getStyleClass().add("card-dashboard");
        return pane;
    }

    public void setListaEqui(){

    }

    public static void main(String[] args) {
        launch(args);
    }
}

