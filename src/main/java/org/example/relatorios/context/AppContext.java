package org.example.relatorios.context;

import javafx.scene.control.Label;
import javafx.scene.control.*;
import org.example.relatorios.connection.MongoConnection;
import org.example.relatorios.models.User;

import java.util.ArrayList;
import java.util.List;

public class AppContext {
    private static final AppContext INSTANCE = new AppContext();

    private List<String> entryCategoryes = new ArrayList<>();
    private List<String> outCategoryes = new ArrayList<>();

    private User loggedUser;

    public User getLoggedUser() {
        return loggedUser;
    }

    public void setLoggedUser(User loggedUser) {
        this.loggedUser = loggedUser;
        System.out.println("logado como: "+loggedUser.getName());
    }

    public List<String> getEntryCategoryes() {
        return entryCategoryes;
    }

    public void setEntryCategoryes(List<String> entryCategoryes) {
        this.entryCategoryes = entryCategoryes;
    }

    public List<String> getOutCategoryes() {
        return outCategoryes;
    }

    public void setOutCategoryes(List<String> outCategoryes) {
        this.outCategoryes = outCategoryes;
    }

    public static AppContext getInstance(){
        return INSTANCE;
    }

}
