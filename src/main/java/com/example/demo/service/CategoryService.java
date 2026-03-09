package com.example.demo.service;

import com.example.demo.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    List<Category> listCategory = new ArrayList<>();


    public CategoryService() {

        listCategory.add(new Category(1, "Laptop"));
        listCategory.add(new Category(2, "Phone"));
        listCategory.add(new Category(3, "Accessory"));
    }


    public List<Category> getAll() {
        return listCategory;
    }


    public Category get(int id) {

        return listCategory.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}