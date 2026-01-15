package org.example.relatorios.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import org.example.relatorios.Main;
import org.example.relatorios.services.UserService;

public class ConfigController {
    private UserService userService;

    @FXML
    private TextField userName;
    @FXML
    private TextField userPassword;

    @FXML
    protected void adicionarUser(){
        String nome = userName.getText();
        String senha = userPassword.getText();

        if(nome.isEmpty() || senha.isEmpty()){
            Main.makeAlert("Preencha todos os campos!", Alert.AlertType.ERROR);
        }

        userService.createUser(nome, senha);

    }

    @FXML
    public void initialize(){
        userService = new UserService();
    }
}
