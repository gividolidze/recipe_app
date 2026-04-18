package com.example.recipeapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Recipe {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Recipe name is required")
    private String name;

    @Size(min = 5, message = "Description too short")
    private String description;

    private String imagePath;

    @ManyToOne
    private Category category;
}