package org.example.relatorios.services;

import com.mongodb.client.MongoDatabase;
import org.example.relatorios.connection.MongoConnection;
import org.example.relatorios.models.Category;
import org.example.relatorios.repository.CategoryRepository;

public class CategoryService {
    private final CategoryRepository categoryRepository;
    public CategoryService(){
        MongoDatabase db = MongoConnection.getDb();
        this.categoryRepository = new CategoryRepository(db);
    }
    public boolean save(Category category){
        try {
            categoryRepository.createCategory(category);
            return true;
        }catch (Exception ex){
            ex.printStackTrace();
            return false;
        }
    }
}
