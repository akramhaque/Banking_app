package com.banking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fromAccountNumber;
    private Long toAccountNumber;
    private Double amount;

    public Transaction() {}

    public Transaction(Long fromAccountNumber, Long toAccountNumber, Double amount) {
        this.fromAccountNumber = fromAccountNumber;
        this.toAccountNumber = toAccountNumber;
        this.amount = amount;
    }

    public Long getId() { return id; }
    public Long getFromAccountNumber() { return fromAccountNumber; }
    public void setFromAccountNumber(Long fromAccountNumber) { this.fromAccountNumber = fromAccountNumber; }
    public Long getToAccountNumber() { return toAccountNumber; }
    public void setToAccountNumber(Long toAccountNumber) { this.toAccountNumber = toAccountNumber; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
