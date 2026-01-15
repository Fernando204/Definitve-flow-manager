package org.example.relatorios.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.example.relatorios.Main;
import org.example.relatorios.context.AppContext;

public class MainController {
    AppContext context = AppContext.getInstance();

    @FXML
    private Button salesBt;
    @FXML
    private Button clientsBt;
    @FXML
    private Button flowBt;
    @FXML
    private Button productBt;
    @FXML
    private Button categoryBt;
    @FXML
    private Button relatoryBt;

    private Button actualBt;

    private void changeClass(Button bt){
        actualBt.getStyleClass().remove("activeButton");
        actualBt.getStyleClass().add("navButton");

        bt.getStyleClass().remove("navButton");
        bt.getStyleClass().add("activeButton");

        actualBt = bt;
    }

    public void changePage(String fxml){
        try {
            Parent flowPage = FXMLLoader.load(getClass().getResource(fxml));

            contentPane.getChildren().clear();
            contentPane.getChildren().add(flowPage);
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    @FXML
    protected Pane contentPane;

    @FXML
    protected void closePage(ActionEvent e){
        Stage stage = (Stage) ((Node) e.getSource())
                .getScene()
                .getWindow();
        stage.close();
    }

    @FXML
    protected void openFlowManager(){
        changeClass(flowBt);
        changePage("/org/example/relatorios/Pages/features/flow-manager.fxml");
    }

    @FXML
    protected  void openProductPage(){
        changeClass(productBt);
        changePage("/org/example/relatorios/Pages/features/productPage.fxml");
    }

    @FXML
    protected void openCategoryPage(){
        changeClass(categoryBt);
        changePage("/org/example/relatorios/Pages/features/category-page.fxml");
    }

    @FXML
    protected void openSalesPage(){
        changeClass(salesBt);
        changePage("/org/example/relatorios/Pages/features/salesPage.fxml");
    }

    @FXML
    protected void openRelatoriosPage(){
        changeClass(relatoryBt);
        changePage("/org/example/relatorios/Pages/features/relatorios-page.fxml");
    }

    @FXML
    protected void openClientPage(){
        changeClass(clientsBt);
        changePage("/org/example/relatorios/Pages/features/client-page.fxml");
    }

    @FXML
    protected void openConfigs(){
        if(context.getLoggedUser().getName().equals("admim")){
            changePage("/org/example/relatorios/Pages/features/config-page.fxml");
        }else{
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Não autorizado!");
            alert.setContentText("Somente administradores podem acessar as configurações!");

            alert.initOwner(Main.getPrimaryStage());

            alert.show();
        }
    }

    @FXML
    public void initialize(){
        actualBt = salesBt;
    }
}