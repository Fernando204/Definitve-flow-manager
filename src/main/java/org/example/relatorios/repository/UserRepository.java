package org.example.relatorios.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.relatorios.models.User;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;


public class UserRepository {
    private final MongoCollection<Document> users;

    public UserRepository(MongoDatabase database){
        this.users = database.getCollection("usuarios");
    }

    public void createUser(User user){
        Document userDoc = user.toDoc();

        users.insertOne(userDoc);
    }

    public User getUserByName(String name){
        Document filter = new Document("nome",name);
        Document docUser = users.find(filter).first();//users é a collection que contem os usuários salvos no banco

        Date date = docUser.getDate("createdAt");

        LocalDate createdAt = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        User user = new User(
                docUser.getString("nome"),
                docUser.getString("senha"),
                createdAt);
        return user;
    }

    public void updateUser(){}

    public void deleteUser(){}

}
