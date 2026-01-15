module org.example.relatorios {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.bson;
    requires org.mongodb.driver.core;
    requires java.desktop;
    requires jbcrypt;

    opens org.example.relatorios to javafx.fxml;
    exports org.example.relatorios;
    exports org.example.relatorios.context;
    opens org.example.relatorios.context to javafx.fxml;
    exports org.example.relatorios.controllers;
    opens org.example.relatorios.controllers to javafx.fxml;
    exports org.example.relatorios.connection;
    opens org.example.relatorios.connection to javafx.fxml;
}