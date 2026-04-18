package com.example.recipeapp.controller;

import com.example.recipeapp.entity.Recipe;
import com.example.recipeapp.repository.RecipeRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeRestController {

    private final RecipeRepository repo;

    public RecipeRestController(RecipeRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Recipe> getAll() {
        return repo.findAll();
    }
}