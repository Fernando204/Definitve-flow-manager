package org.example.relatorios.models;


import org.bson.Document;

public class Category {
    private String name;
    private String type;

    public Category(){}
    public Category(String name, String type){
        this.name = name;
        this.type = type;
    }
    public Category(Document doc){
        this.name = doc.getString("nome");
        this.type = doc.getString("tipo");
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Document toDoc(){
        return new Document("nome", name).append("tipo",type);
    }
}
