package org.example.relatorios.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import org.bson.Document;
import org.example.relatorios.Main;

public class ProductController {
    @FXML
    private TextField nameInput;
    @FXML
    private TextField descriptionInput;
    @FXML
    private TextField priceInput;

    @FXML
    protected void saveProduct(){
        String name = nameInput.getText();
        String description = descriptionInput.getText();
        String price = priceInput.getText();

        Document doc = new Document("nome",name)
                .append("descrição",description)
                .append("preço",price);

    }
}
