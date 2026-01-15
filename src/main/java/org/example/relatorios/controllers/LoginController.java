package org.example.relatorios.controllers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.relatorios.Main;
import org.example.relatorios.context.AppContext;
import org.example.relatorios.models.User;
import org.example.relatorios.services.MongoService;
import org.example.relatorios.services.UserService;


public class LoginController {
    private AppContext context = AppContext.getInstance();

    private UserService userService;

    @FXML
    private TextField userName;
    @FXML
    private TextField userPassword;

    @FXML
    private Label messageLabel;

    @FXML
    public void login(){
        String nome = userName.getText();
        String senha = userPassword.getText();

        User user;

        if(nome.isEmpty() || senha.isEmpty()){
            messageLabel.setText("preencha todos os campos!");
            return;
        }
        user = userService.autenticate(nome,senha);
        if(!user.isEmpty()){
            Main.changeScene("Pages/layout/MainPage.fxml");
            context.setLoggedUser(user);
        }else {
            messageLabel.setText("credenciais incorretas!");
        }
    }
    @FXML
    public void closeApp(ActionEvent e){
        Stage stage = (Stage) ((Node) e.getSource())
                .getScene()
                .getWindow();
        stage.close();
    }

    @FXML
    public void initialize(){
        initServices();
    }

    public void initServices() {
        this.userService = new UserService();
    }

    @FXML
    protected void closePage(ActionEvent e){
        Stage stage = (Stage) ((Node) e.getSource())
                .getScene()
                .getWindow();
        stage.close();
    }

}
