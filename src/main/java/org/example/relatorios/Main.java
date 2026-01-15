package org.example.relatorios;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.example.relatorios.connection.MongoConnection;

import java.io.IOException;

public class Main extends Application {
    private static Stage primaryStage;
    public static MongoConnection conn = new MongoConnection();

    private static boolean maximedScreen = true;

    public static void makeAlert(String content, Alert.AlertType type){
        Alert alert = new Alert(type);
        alert.setContentText(content);
        alert.initOwner(Main.getPrimaryStage());

        alert.showAndWait();
    }
    public static void makeAlert(String content){
        makeAlert(content, Alert.AlertType.INFORMATION);
    }

    private void loadScreen(Stage stage, String fxml){
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxml));
            Parent root = loader.load();

            Scene scene = new Scene(root);

            scene.getStylesheets().add(
                    getClass().getResource("/org/example/relatorios/styles/app.css").toExternalForm()
            );

            stage.setTitle("Hello!");
            stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
            stage.setFullScreenExitHint("");

            //stage.initStyle(StageStyle.UNDECORATED);
            stage.setScene(scene);
            stage.show();
            stage.setMaximized(maximedScreen);
//          stage.setFullScreen(true);

        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("erro ao carregar tela!");
        }
    }

    @Override
    public void start(Stage stage) throws IOException {
        System.out.println("iniciando app");
        primaryStage = stage;

        MongoConnection conn = MongoConnection.getInstance();

        try {
            conn.connect();
            System.out.println("conectado");
        }catch (Exception ex){
            System.out.println("falha ao conectar");

            loadScreen(stage,"Pages/errorPage.fxml");
            return;
        }

        loadScreen(stage,"Pages/auth/LoginPage.fxml");

        //loadScreen("auth/LoginPage.fxml");

    }

    public static void changeScene(String fxml) {
        try {
            Parent root = FXMLLoader.load(
                    Main.class.getResource(fxml)
            );
            primaryStage.setScene(new Scene(root));
            primaryStage.setMaximized(maximedScreen);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void stop(){
        conn.close();
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch();
    }
}