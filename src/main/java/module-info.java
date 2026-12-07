module devisate.devisateconstrucoes {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;

    requires java.sql;
    requires io.github.cdimascio.dotenv.java;

    opens devisate.devisateconstrucoes to javafx.fxml;
    exports devisate.devisateconstrucoes;
}