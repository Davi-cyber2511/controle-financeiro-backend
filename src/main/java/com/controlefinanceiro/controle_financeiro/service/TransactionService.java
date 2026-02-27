package com.controlefinanceiro.controle_financeiro.service;

import com.controlefinanceiro.controle_financeiro.model.Transaction;
import com.controlefinanceiro.controle_financeiro.model.User;
import com.controlefinanceiro.controle_financeiro.repository.TransactionRepository;
import com.controlefinanceiro.controle_financeiro.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public TransactionService(TransactionRepository transactionRepository,
                              UserRepository userRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    public List<Transaction> listByUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return transactionRepository.findByUserOrderByDateDesc(user);
    }

    public Transaction create(UUID userId, Transaction transaction) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        transaction.setUser(user);
        return transactionRepository.save(transaction);
    }

    public void delete(Long id) {
        transactionRepository.deleteById(id);
    }
}
