package org.example.relatorios.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.relatorios.models.Category;

import javax.print.Doc;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepository {
    private final MongoCollection<Document> categories;

    public CategoryRepository(MongoDatabase database){
        this.categories = database.getCollection("categorias");
    }

    public void createCategory(Category category){
        categories.insertOne(category.toDoc());
    }

    public List<Category> getAll(){
        List<Category> list = new ArrayList<>();

        for(Document doc : categories.find()){
            list.add(new Category(doc));
        }
        return list;
    }
}
