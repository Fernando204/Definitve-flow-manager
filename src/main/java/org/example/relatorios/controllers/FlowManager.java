package org.example.relatorios.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.bson.Document;
import org.example.relatorios.Main;
import org.example.relatorios.connection.MongoConnection;
import org.example.relatorios.context.AppContext;
import org.example.relatorios.services.MongoService;
import org.example.relatorios.services.UserService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.function.UnaryOperator;

public class FlowManager {
    AppContext context = AppContext.getInstance();
    @FXML
    private TextField entryDescription;

    @FXML
    private ChoiceBox<String> entryCategory;
    @FXML
    private ChoiceBox<String> entryPayment;
    @FXML
    private ChoiceBox<String> entryStatus;

    @FXML
    private TextField entryValue;
    @FXML
    private DatePicker entryData;

    @FXML
    public void confirmEntry(){
        String descricao = entryDescription.getText();

        String categoria = entryCategory.getValue();
        String formaDePagamento = entryPayment.getValue();
        String status = entryStatus.getValue();

        String stringValor = entryValue.getText();
        BigDecimal valor;
        LocalDate data = entryData.getValue();

        if(descricao.isEmpty()){
            messageLabel.setText("insira uma descrição!");
            return;
        }

        if("Selecionar categoria".equals(categoria)){
            messageLabel.setText("Selecione uma categoria");
            return;
        }

        if("Selecionar status".equals(status)){
            messageLabel.setText("Selecione um status!");
            return;
        }

        if(stringValor.isEmpty()){
            messageLabel.setText("Insira um valor!");
            return;
        }else{
            System.out.println(stringValor);
            valor = new BigDecimal(stringValor);
        }

        if(data == null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmação");
            alert.setHeaderText("Deseja continuar?");
            alert.setContentText("Você não inseriu uma data, ao continuar será usada a data atual!");

            Optional<ButtonType> resultado = alert.showAndWait();

            if(resultado.isPresent() && resultado.get() == ButtonType.OK){
                data = LocalDate.now();
            }else {
                messageLabel.setText("entrada não salva!");
                return;
            }
        }

        messageLabel.setText("entrada salva!");

        Document doc = new Document("descricao",descricao)
                .append("categoria",categoria)
                .append("forma de pagamento",formaDePagamento)
                .append("status",status)
                .append("valor",valor)
                .append("data",data);


    }

    @FXML
    private ChoiceBox<String> outCategory;
    @FXML
    private ChoiceBox<String> outPayment;
    @FXML
    private ChoiceBox<String> outStatus;

    @FXML
    public void confirmOut(){

    }

    @FXML
    private Label messageLabel;

    @FXML
    public void initialize(){
        ObservableList<String> status = FXCollections.observableArrayList("Selecionar status","pago","pendente");
        ObservableList<String> formaDePagamento = FXCollections.observableArrayList("Dinheiro","cartão de débito","cartão de crédito");

        ObservableList<String> categoriaDeEntrada = FXCollections.observableArrayList("Selecionar categoria","Venda de produto");//trocar para enum futuramente

        outStatus.setItems(status);
        entryStatus.setItems(status);

        outPayment.setItems(formaDePagamento);
        entryPayment.setItems(formaDePagamento);
        outPayment.setValue("Dinheiro");
        entryPayment.setValue("Dinheiro");

        entryCategory.setItems(categoriaDeEntrada);
        entryCategory.setValue("Selecionar categoria");

        entryStatus.setValue("Selecionar status");
        outStatus.setValue("Selecionar status");

        UnaryOperator<TextFormatter.Change> filter = change -> {
            String text = change.getControlNewText();
            if (text.matches("\\d*(\\.\\d*)?")) {
                return change;
            }
            return null;
        };

        entryValue.setTextFormatter(new TextFormatter<>(filter));;



    }

}
