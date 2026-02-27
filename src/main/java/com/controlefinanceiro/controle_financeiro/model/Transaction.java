package com.controlefinanceiro.controle_financeiro.model;

import com.controlefinanceiro.controle_financeiro.model.enums.TransactionType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Descrição geral do lançamento
    private String description;

    // Valor (positivo sempre, o tipo define se é receita ou despesa)
    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type; // INCOME / EXPENSE

    // Para RECEITA: categoria fixa (Aluguéis, Salário, etc.)
    private String incomeCategory;

    // Para DESPESA: texto livre (Luz, Mercado, etc.)
    private String expenseLabel;

    // Relacionamento com usuário
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    // getters e setters (pode gerar com Lombok se já estiver usando)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getIncomeCategory() {
        return incomeCategory;
    }

    public void setIncomeCategory(String incomeCategory) {
        this.incomeCategory = incomeCategory;
    }

    public String getExpenseLabel() {
        return expenseLabel;
    }

    public void setExpenseLabel(String expenseLabel) {
        this.expenseLabel = expenseLabel;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
