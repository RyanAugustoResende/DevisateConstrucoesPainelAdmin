
package devisate.devisateconstrucoes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Locale;

public class EquipamentosView extends BorderPane {

    private Stage window;
    private Scene dashboard;

    private TableView<Equipamento> tabela;
    private ObservableList<Equipamento> equipamentos;
    private FilteredList<Equipamento> equipamentosFiltrados;

    private TextField campoPesquisa;

    public EquipamentosView(Stage window, Scene dashboard) {

        this.window = window;
        this.dashboard = dashboard;

        getStylesheets().add(
                getClass().getResource(
                        "/devisate/devisateconstrucoes/css/equipamentos.css"
                ).toExternalForm()
        );

        equipamentos = FXCollections.observableArrayList();
        equipamentosFiltrados = new FilteredList<>(equipamentos);

        criarTela();
        carregarEquipamentos();
    }

    private void criarTela() {

        VBox conteudo = new VBox(20);
        conteudo.setId("conteudoEquipamentos");
        conteudo.setPadding(new Insets(30));

        Label titulo = new Label("Equipamentos");
        titulo.setId("tituloEquipamentos");

        Label descricao = new Label(
                "Consulte e pesquise os equipamentos cadastrados."
        );
        descricao.setId("descricaoEquipamentos");

        Button voltar = new Button("Voltar ao Dashboard");
        voltar.setOnAction(e -> window.setScene(dashboard));

        Button atualizar = new Button("Atualizar");
        atualizar.setOnAction(e -> carregarEquipamentos());

        campoPesquisa = new TextField();
        campoPesquisa.setPromptText("Pesquisar equipamento pelo nome...");
        campoPesquisa.setPrefWidth(300);

        campoPesquisa.textProperty().addListener(
                (observable, antigo, novo) -> pesquisarEquipamentos(novo)
        );

        HBox ferramentas = new HBox(10);
        ferramentas.setAlignment(Pos.CENTER_LEFT);
        ferramentas.getChildren().addAll(
                campoPesquisa,
                atualizar
        );

        tabela = new TableView<>();
        tabela.setItems(equipamentosFiltrados);
        tabela.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );
        tabela.setFixedCellSize(75);

        criarColunas();

        VBox.setVgrow(tabela, Priority.ALWAYS);

        HBox cabecalho = new HBox();
        cabecalho.setAlignment(Pos.CENTER_LEFT);
        cabecalho.getChildren().addAll(titulo, new Region());

        HBox.setHgrow(cabecalho.getChildren().get(1), Priority.ALWAYS);
        cabecalho.getChildren().add(voltar);

        conteudo.getChildren().addAll(
                cabecalho,
                descricao,
                ferramentas,
                tabela
        );

        setCenter(conteudo);
    }

    private void criarColunas() {

        TableColumn<Equipamento, String> colunaImagem =
                new TableColumn<>("Imagem");

        colunaImagem.setCellValueFactory(
                dado -> new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getImagem()
                )
        );

        colunaImagem.setCellFactory(coluna -> new TableCell<>() {

            private final ImageView imagem = new ImageView();

            {
                imagem.setFitWidth(65);
                imagem.setFitHeight(55);
                imagem.setPreserveRatio(false);
                imagem.setSmooth(true);
                setAlignment(Pos.CENTER);
            }

            @Override
            protected void updateItem(String caminho, boolean vazio) {

                super.updateItem(caminho, vazio);

                if (vazio || caminho == null || caminho.isBlank()) {
                    imagem.setImage(null);
                    setGraphic(null);
                } else {
                    Image foto = new Image(caminho, true);

                    imagem.setImage(foto);
                    setGraphic(imagem);
                }
            }
        });

        TableColumn<Equipamento, String> colunaNome =
                new TableColumn<>("Nome");

        colunaNome.setCellValueFactory(
                dado -> new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getNome()
                )
        );

        TableColumn<Equipamento, String> colunaCategoria =
                new TableColumn<>("Categoria");

        colunaCategoria.setCellValueFactory(
                dado -> new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getCategoria()
                )
        );

        TableColumn<Equipamento, String> colunaMarca =
                new TableColumn<>("Marca");

        colunaMarca.setCellValueFactory(
                dado -> new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getMarca()
                )
        );

        TableColumn<Equipamento, String> colunaModelo =
                new TableColumn<>("Modelo");

        colunaModelo.setCellValueFactory(
                dado -> new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getModelo()
                )
        );

        TableColumn<Equipamento, String> colunaEstoque =
                new TableColumn<>("Estoque");

        colunaEstoque.setCellValueFactory(
                dado -> new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getDisponivel() + " / " +
                                dado.getValue().getTotal()
                )
        );

        TableColumn<Equipamento, String> colunaPreco =
                new TableColumn<>("Preço por dia");

        colunaPreco.setCellValueFactory(
                dado -> new javafx.beans.property.SimpleStringProperty(
                        String.format(
                                Locale.forLanguageTag("pt-BR"),
                                "R$ %.2f",
                                dado.getValue().getPreco()
                        )
                )
        );

        TableColumn<Equipamento, String> colunaPromocao =
                new TableColumn<>("Preço promocional");

        colunaPromocao.setCellValueFactory(
                dado -> new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getPrecoPromocional() > 0
                                ? String.format(
                                Locale.forLanguageTag("pt-BR"),
                                "R$ %.2f",
                                dado.getValue().getPrecoPromocional()
                        )
                                : "Sem promoção"
                )
        );

        tabela.getColumns().addAll(
                colunaImagem,
                colunaNome,
                colunaCategoria,
                colunaMarca,
                colunaModelo,
                colunaEstoque,
                colunaPreco,
                colunaPromocao
        );
    }

    private void carregarEquipamentos() {

        try {

            EquipamentoDAO dao = new EquipamentoDAO();

            equipamentos.setAll(dao.buscarTodos());

            System.out.println(
                    "Equipamentos encontrados: " + equipamentos.size()
            );

        } catch (Exception e) {

            e.printStackTrace();

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText("Não foi possível carregar os equipamentos");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    private void pesquisarEquipamentos(String pesquisa) {

        String texto = pesquisa.toLowerCase().trim();

        equipamentosFiltrados.setPredicate(equipamento ->
                equipamento.getNome() != null &&
                        equipamento.getNome().toLowerCase().contains(texto)
        );
    }
}
