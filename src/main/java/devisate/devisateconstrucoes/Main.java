
package devisate.devisateconstrucoes;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    Stage window;
    Scene start, dashboard, create, edit, listaEqui, listaClientes;

    Scene[] scenes = {create, edit, listaEqui, listaClientes};

    private DashboardView dashboardView;

    private void ajustarLogo(ImageView imageView, VBox entrada) {

        if (window.isFullScreen() || window.isMaximized()) {
            imageView.fitWidthProperty().bind(
                    entrada.widthProperty().multiply(0.25)
            );
        } else {
            imageView.fitWidthProperty().bind(
                    entrada.widthProperty().multiply(0.5)
            );
        }
    }

    @Override
    public void start(Stage stage) throws Exception {

        window = stage;

        Image imagem = new Image(
                getClass().getResourceAsStream(
                        "/devisate/devisateconstrucoes/images/logo.png"
                )
        );

        stage.getIcons().add(imagem);

        setStart();
        setDashboard();
        setListaEqui();
        setListaClientes();

        stage.setScene(start);
        stage.setTitle("Entrar");
        stage.show();
    }

    public void setStart() {

        Image imagem = new Image(
                getClass().getResourceAsStream(
                        "/devisate/devisateconstrucoes/images/logo.png"
                )
        );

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

        imageView.fitWidthProperty().bind(
                entrada.widthProperty().multiply(0.5)
        );

        window.fullScreenProperty().addListener(
                (obs, oldVal, isFull) -> ajustarLogo(imageView, entrada)
        );

        window.maximizedProperty().addListener(
                (obs, oldVal, isMax) -> ajustarLogo(imageView, entrada)
        );

        entrada.getChildren().addAll(imageView, btn);

        entrada.setAlignment(Pos.CENTER);
        entrada.setSpacing(25);

        start = new Scene(entrada, 800, 600);

        String css = getClass().getResource(
                "/devisate/devisateconstrucoes/css/start.css"
        ).toExternalForm();

        start.getStylesheets().add(css);
    }

    public void setDashboard() {

        dashboardView = new DashboardView(window, scenes);

        dashboard = new Scene(dashboardView, 800, 600);

        String css = getClass().getResource(
                "/devisate/devisateconstrucoes/css/dashboard.css"
        ).toExternalForm();

        dashboard.getStylesheets().add(css);
    }

    public void setListaEqui() {

        listaEqui = new Scene(
                new EquipamentosView(window, dashboard),
                1200,
                750
        );

        scenes[2] = listaEqui;
    }

    public void setListaClientes() {

        listaClientes = new Scene(
                new ClientesView(window, dashboard),
                1200,
                750
        );

        scenes[3] = listaClientes;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
