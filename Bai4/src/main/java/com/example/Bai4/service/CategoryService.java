package com.example.Bai4.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Bai4.model.Category;

@Service
public class CategoryService {

    private List<Category> categories = new ArrayList<>();

    public CategoryService() {
        categories.add(new Category(1, "Điện thoại"));
        categories.add(new Category(2, "Laptop"));
        categories.add(new Category(3, "Phụ kiện"));
    }

    public List<Category> getALL() {
        return categories;
    }

    public Category get(int id) {
        return categories.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}