package org.example.relatorios.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;
import org.example.relatorios.Main;

public class RegisterController {
    @FXML
    public void cadastro(){

    }

    @FXML
    public void gotoLogin(){
        Main.changeScene("/org/example/relatorios/Pages/auth/LoginPage.fxml");
    }
    @FXML
    public void closeApp(ActionEvent e){
        Stage stage = (Stage) ((Node) e.getSource())
                .getScene()
                .getWindow();
        stage.close();
    }
}
