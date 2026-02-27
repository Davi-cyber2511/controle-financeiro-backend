package com.controlefinanceiro.controle_financeiro.repository;

import com.controlefinanceiro.controle_financeiro.model.Transaction;
import com.controlefinanceiro.controle_financeiro.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserOrderByDateDesc(User user);

}
