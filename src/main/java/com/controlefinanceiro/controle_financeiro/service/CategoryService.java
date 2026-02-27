package com.controlefinanceiro.controle_financeiro.service;

import com.controlefinanceiro.controle_financeiro.model.Category;
import com.controlefinanceiro.controle_financeiro.model.User;
import com.controlefinanceiro.controle_financeiro.model.enums.TransactionType;
import com.controlefinanceiro.controle_financeiro.repository.CategoryRepository;
import com.controlefinanceiro.controle_financeiro.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    @Transactional
    public Category createCategory(UUID userId, Category category) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com ID: " + userId));

        category.setUser(user);
        return categoryRepository.save(category);
    }

    public List<Category> findAllByUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com ID: " + userId));

        return categoryRepository.findByUser(user);
    }

    public List<Category> findAllByUserAndType(UUID userId, TransactionType type) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com ID: " + userId));

        return categoryRepository.findByUserAndType(user, type);
    }

    @Transactional
    public Category updateCategory(UUID categoryId, Category categoryDetails) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada com ID: " + categoryId));

        category.setName(categoryDetails.getName());
        category.setType(categoryDetails.getType());

        return categoryRepository.save(category);
    }

    @Transactional
    public void deleteCategory(UUID categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new IllegalArgumentException("Categoria não encontrada com ID: " + categoryId);
        }
        categoryRepository.deleteById(categoryId);
    }

}
