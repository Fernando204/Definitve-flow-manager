package org.example.relatorios.services;

import javafx.concurrent.Service;
import javafx.concurrent.Task;
import org.example.relatorios.Main;
import org.example.relatorios.connection.MongoConnection;

public class MongoService extends Service<Boolean> {

    @Override
    protected Task<Boolean> createTask() {
        return new Task<>() {
            @Override
            protected Boolean call() throws  Exception{
                Main.conn.connect();
                System.out.println("finalizou conexão");
                return true;
            }
        };
    }

}
