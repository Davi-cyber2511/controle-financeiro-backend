package com.controlefinanceiro.controle_financeiro.repository;

import com.controlefinanceiro.controle_financeiro.model.Category;
import com.controlefinanceiro.controle_financeiro.model.User;
import com.controlefinanceiro.controle_financeiro.model.enums.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID>{

    List<Category> findByUser(User user);

    List<Category> findByUserAndType(User user, TransactionType type);

}
