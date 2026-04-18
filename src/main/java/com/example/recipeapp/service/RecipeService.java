package com.example.recipeapp.service;

import com.example.recipeapp.entity.Recipe;
import com.example.recipeapp.repository.RecipeRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Setter
@Getter
public class RecipeService {

    private final RecipeRepository repo;

    public RecipeService(RecipeRepository repo) {
        this.repo = repo;
    }

    public List<Recipe> getAll() {
        return repo.findAll();
    }

    public void save(Recipe recipe) {
        repo.save(recipe);
    }
}