package org.example.relatorios.services;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.relatorios.Main;
import org.example.relatorios.connection.MongoConnection;
import org.example.relatorios.models.User;
import org.example.relatorios.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

public class UserService {
    private final UserRepository reposotory;

    public UserService(){
        MongoDatabase db = MongoConnection.getDb();
        this.reposotory = new UserRepository(db);
    }

    public User autenticate(String nome, String senha){
        //String hash = BCrypt.hashpw(senha, BCrypt.gensalt());
        //return BCrypt.checkpw(senha, senhaBanco);
        //adicionar criptografia para senhas

        User user = reposotory.getUserByName(nome);

        if(user == null)return new User();

        String senhaBanco = user.getSenha();
        if(BCrypt.checkpw(senha, senhaBanco)){
            return user;
        }else {
            return new User();
        }
    }

    public boolean createUser(String name, String senha){
        try {
            User user = new User(name, BCrypt.hashpw(senha, BCrypt.gensalt()));
            reposotory.createUser(user);
            return true;
        }catch (Exception ex){
            ex.printStackTrace();
            return false;
        }

    }
}
