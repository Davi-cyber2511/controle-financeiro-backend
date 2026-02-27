package com.controlefinanceiro.controle_financeiro.controller;

import com.controlefinanceiro.controle_financeiro.model.Category;
import com.controlefinanceiro.controle_financeiro.model.enums.TransactionType;
import com.controlefinanceiro.controle_financeiro.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    // Criar categoria para um usuário
    @PostMapping("/user/{userId}")
    public ResponseEntity<Category> createCategory(
            @PathVariable UUID userId,
            @Valid @RequestBody Category category
    ) {
        Category newCategory = categoryService.createCategory(userId, category);
        return new ResponseEntity<>(newCategory, HttpStatus.CREATED);
    }

    // Listar todas as categorias de um usuário
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Category>> getAllCategoriesByUser(@PathVariable UUID userId) {
        List<Category> categories = categoryService.findAllByUser(userId);
        return ResponseEntity.ok(categories);
    }

    // Listar categorias de um usuário por tipo (RECEITA/DESPESA)
    @GetMapping("/user/{userId}/type/{type}")
    public ResponseEntity<List<Category>> getCategoriesByUserAndType(
            @PathVariable UUID userId,
            @PathVariable TransactionType type
    ) {
        List<Category> categories = categoryService.findAllByUserAndType(userId, type);
        return ResponseEntity.ok(categories);
    }

    // Atualizar uma categoria
    @PutMapping("/{categoryId}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable UUID categoryId,
            @Valid @RequestBody Category categoryDetails
    ) {
        try {
            Category updatedCategory = categoryService.updateCategory(categoryId, categoryDetails);
            return ResponseEntity.ok(updatedCategory);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Deletar uma categoria
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID categoryId) {
        try {
            categoryService.deleteCategory(categoryId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}



