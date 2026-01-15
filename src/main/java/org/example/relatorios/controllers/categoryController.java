package org.example.relatorios.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import org.example.relatorios.Main;
import org.example.relatorios.models.Category;
import org.example.relatorios.services.CategoryService;

public class categoryController {
    private CategoryService categoryService;

    @FXML
    private TextField categoryName;
    @FXML
    private ChoiceBox<String> categoryType;

    @FXML
    protected void saveCategory(){
        String nome = categoryName.getText();
        String tipo = categoryType.getValue();

        if (nome.isBlank()){
            Main.makeAlert("Preencha todos os campos!");
            return;
        }
        if(tipo.equals("Selecionar um tipo")){
            Main.makeAlert("Selecione um tipo de categoria!");
            return;
        }

        Category category = new Category(nome, tipo);
        categoryService.save(category);

        Main.makeAlert("Categoria salva com sucesso!", Alert.AlertType.CONFIRMATION);
    }
    @FXML
    public void initialize(){
        ObservableList<String> types = FXCollections.observableArrayList("Selecionar um tipo","saida","entrada","produto");

        categoryType.setItems(types);
        categoryType.setValue("Selecionar um tipo");

        this.categoryService = new CategoryService();
    }
}
