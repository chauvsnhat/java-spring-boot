package com.whisper.shop_app.services;

import com.whisper.shop_app.dtos.CategoryDTO;
import com.whisper.shop_app.models.Category;
import java.util.List;

public interface ICategoryService {
    Category createCategory(CategoryDTO categoryDTO);
    Category getCategoryById(long id);
    List<Category> getAllCategories();
    Category updateCategory(long categoryId, CategoryDTO categoryDTO);
    void deleteCategory(long id);
}