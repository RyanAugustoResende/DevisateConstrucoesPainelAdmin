
package devisate.devisateconstrucoes;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Locale;

public class ClientesView extends BorderPane {

    private Stage window;
    private Scene dashboard;

    private TableView<Cliente> tabela;
    private ObservableList<Cliente> clientes;
    private FilteredList<Cliente> clientesFiltrados;

    private TextField campoPesquisa;

    public ClientesView(Stage window, Scene dashboard) {

        this.window = window;
        this.dashboard = dashboard;

        getStylesheets().add(
                getClass().getResource(
                        "/devisate/devisateconstrucoes/css/clientes.css"
                ).toExternalForm()
        );

        clientes = FXCollections.observableArrayList();
        clientesFiltrados = new FilteredList<>(clientes);

        criarTela();
        carregarClientes();
    }

    private void criarTela() {

        VBox conteudo = new VBox(20);
        conteudo.setId("conteudoClientes");
        conteudo.setPadding(new Insets(30));

        Label titulo = new Label("Clientes");
        titulo.setId("tituloClientes");

        Label descricao = new Label(
                "Consulte e pesquise os clientes cadastrados."
        );
        descricao.setId("descricaoClientes");

        Button voltar = new Button("Voltar ao Dashboard");
        voltar.setOnAction(e -> window.setScene(dashboard));

        Button atualizar = new Button("Atualizar");
        atualizar.setOnAction(e -> carregarClientes());

        campoPesquisa = new TextField();
        campoPesquisa.setPromptText(
                "Pesquisar por nome, e-mail ou documento..."
        );
        campoPesquisa.setPrefWidth(350);

        campoPesquisa.textProperty().addListener(
                (observable, antigo, novo) -> pesquisarClientes(novo)
        );

        HBox ferramentas = new HBox(10);
        ferramentas.setAlignment(Pos.CENTER_LEFT);
        ferramentas.getChildren().addAll(
                campoPesquisa,
                atualizar
        );

        tabela = new TableView<>();
        tabela.setItems(clientesFiltrados);
        tabela.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );
        tabela.setFixedCellSize(55);

        criarColunas();

        VBox.setVgrow(tabela, Priority.ALWAYS);

        HBox cabecalho = new HBox();
        cabecalho.setAlignment(Pos.CENTER_LEFT);
        cabecalho.getChildren().addAll(titulo, new Region());

        HBox.setHgrow(
                cabecalho.getChildren().get(1),
                Priority.ALWAYS
        );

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

        TableColumn<Cliente, Integer> colunaId =
                new TableColumn<>("ID");

        colunaId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Cliente, String> colunaNome =
                new TableColumn<>("Nome");

        colunaNome.setCellValueFactory(
                new PropertyValueFactory<>("nome")
        );

        TableColumn<Cliente, String> colunaEmail =
                new TableColumn<>("E-mail");

        colunaEmail.setCellValueFactory(
                new PropertyValueFactory<>("email")
        );

        TableColumn<Cliente, String> colunaDocumento =
                new TableColumn<>("Documento");

        colunaDocumento.setCellValueFactory(
                new PropertyValueFactory<>("documento")
        );

        TableColumn<Cliente, String> colunaTelefone =
                new TableColumn<>("Telefone");

        colunaTelefone.setCellValueFactory(
                new PropertyValueFactory<>("telefone")
        );

        TableColumn<Cliente, String> colunaCidade =
                new TableColumn<>("Cidade");

        colunaCidade.setCellValueFactory(
                new PropertyValueFactory<>("cidade")
        );

        TableColumn<Cliente, String> colunaEstado =
                new TableColumn<>("Estado");

        colunaEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado")
        );

        TableColumn<Cliente, String> colunaPerfil =
                new TableColumn<>("Perfil");

        colunaPerfil.setCellValueFactory(
                new PropertyValueFactory<>("perfil")
        );

        TableColumn<Cliente, String> colunaAtivo =
                new TableColumn<>("Situação");

        colunaAtivo.setCellValueFactory(
                dados -> new ReadOnlyStringWrapper(
                        dados.getValue().isAtivo() ? "Ativo" : "Inativo"
                )
        );

        tabela.getColumns().addAll(
                colunaId,
                colunaNome,
                colunaEmail,
                colunaDocumento,
                colunaTelefone,
                colunaCidade,
                colunaEstado,
                colunaPerfil,
                colunaAtivo
        );
    }

    private void carregarClientes() {

        try {

            ClienteDAO dao = new ClienteDAO();

            clientes.setAll(dao.buscarTodos());

        } catch (Exception e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText("Não foi possível carregar os clientes");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    private void pesquisarClientes(String pesquisa) {

        String texto = pesquisa.toLowerCase(Locale.ROOT).trim();

        clientesFiltrados.setPredicate(cliente -> {

            if (texto.isEmpty()) {
                return true;
            }

            return cliente.getNome().toLowerCase(Locale.ROOT).contains(texto)
                    || cliente.getEmail().toLowerCase(Locale.ROOT).contains(texto)
                    || (cliente.getDocumento() != null
                    && cliente.getDocumento().contains(texto));
        });
    }
}
