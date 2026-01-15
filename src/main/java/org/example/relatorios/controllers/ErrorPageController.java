package org.example.relatorios.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ErrorPageController {
    @FXML
    private ImageView alertImage;

    @FXML
    public void initialize(){
        Image image = new Image(
                getClass().getResourceAsStream("/org/example/relatorios/images/alerta.png")
        );

        alertImage.setImage(image);
    }

    @FXML
    protected void closePage(ActionEvent e){
        Stage stage = (Stage) ((Node) e.getSource())
                .getScene()
                .getWindow();
        stage.close();
    }
}
