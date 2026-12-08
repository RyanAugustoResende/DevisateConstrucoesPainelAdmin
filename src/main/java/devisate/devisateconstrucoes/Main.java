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
    Scene[] scenes = {create, edit, listaEqui};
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
        dashboardView = new DashboardView(window,listaEqui);
        dashboard = new Scene(dashboardView, 800, 600);
        String css = getClass().getResource("/devisate/devisateconstrucoes/css/dashboard.css").toExternalForm();
        dashboard.getStylesheets().add(css);
    }

    public void setListaEqui(){

    }

    public static void main(String[] args) {
        launch(args);
    }
}

