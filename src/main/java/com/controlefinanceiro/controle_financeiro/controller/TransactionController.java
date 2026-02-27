package com.controlefinanceiro.controle_financeiro.controller;

import com.controlefinanceiro.controle_financeiro.model.Transaction;
import com.controlefinanceiro.controle_financeiro.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transactions")  // ← MUDOU AQUI
@CrossOrigin(origins = "http://localhost:5173")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Transaction>> listByUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(transactionService.listByUser(userId));
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<Transaction> create(@PathVariable UUID userId,
                                              @RequestBody Transaction transaction) {
        Transaction saved = transactionService.create(userId, transaction);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        transactionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
