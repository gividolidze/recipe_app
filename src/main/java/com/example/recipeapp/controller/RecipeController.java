package com.example.recipeapp.controller;

import com.example.recipeapp.entity.Recipe;
import com.example.recipeapp.repository.CategoryRepository;
import com.example.recipeapp.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
public class RecipeController {

    private final RecipeService recipeService;
    private final CategoryRepository categoryRepo;

    public RecipeController(RecipeService recipeService, CategoryRepository categoryRepo) {
        this.recipeService = recipeService;
        this.categoryRepo = categoryRepo;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("recipes", recipeService.getAll());
        model.addAttribute("categories", categoryRepo.findAll());
        model.addAttribute("recipe", new Recipe());
        return "index";
    }

    @PostMapping("/add")
    public String addRecipe(@Valid Recipe recipe,
                            BindingResult result,
                            @RequestParam("file") MultipartFile file,
                            Model model) throws IOException {

        if (result.hasErrors()) {
            model.addAttribute("recipes", recipeService.getAll());
            model.addAttribute("categories", categoryRepo.findAll());
            return "index";
        }

        // FIX upload path (important)
        String uploadDir = "src/main/resources/static/uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        if (!file.isEmpty()) {
            String fileName = file.getOriginalFilename();
            file.transferTo(new File(uploadDir + fileName));
            recipe.setImagePath("/uploads/" + fileName);
        }

        recipeService.save(recipe);
        return "redirect:/";
    }
}