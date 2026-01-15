package org.example.relatorios.models;

import org.bson.Document;

import java.time.LocalDate;

public class User {
    private String name;
    private String senha;
    private LocalDate createdAt;

    private boolean empty = true;

    public User(){}
    public User(String name, String senha){
        this.name = name;
        this.senha = senha;
        this.createdAt = LocalDate.now();

        this.empty = false;
    }
    public User(String name, String senha, LocalDate createdAt){
        this.createdAt = createdAt;
        this.senha = senha;
        this.name = name;

        this.empty = false;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getSenha() {
        return senha;
    }

    public Document toDoc(){
        return new Document("nome",name)
                .append("senha",senha)
                .append("createdAt",createdAt);
    }

    public boolean isEmpty() {
        return empty;
    }

    //senha do admim: ZCwC^1X75o:{
}
