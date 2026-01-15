package org.example.relatorios.connection;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.relatorios.context.AppContext;

import java.util.concurrent.TimeUnit;

public class MongoConnection {
    private String dbUrl = System.getenv("MONGODB_URI");

    private  static MongoConnection instance;
    private MongoClient mongoClient;
    private static MongoDatabase dataBase;

    public MongoConnection(){}

    public static   MongoConnection getInstance(){
        if(instance == null){
            instance =  new MongoConnection();
        }
        return instance;
    }

    public void connect() {
        if (dbUrl == null || dbUrl.isBlank()){
            throw new RuntimeException("Variavel de ambiente não encontrada");
        }

        ConnectionString cs = new ConnectionString(dbUrl);

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(cs)
                .build();

        MongoClient client = MongoClients.create(settings);
        this.dataBase = client.getDatabase("relatorios");

        // validação REAL
        this.dataBase.runCommand(new Document("ping", 1));
    }

    public static MongoDatabase getDb(){
        return dataBase;
    }

    public void close(){
        if (mongoClient != null){
            mongoClient.close();
        }
    }

}
