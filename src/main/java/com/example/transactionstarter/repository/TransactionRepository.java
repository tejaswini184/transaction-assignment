package com.example.transactionstarter.repository;

import com.example.transactionstarter.model.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository {

    Transaction save(Transaction transaction);

    Optional<Transaction> findById(String transactionId);

    List<Transaction> findByCustomerId(String customerId);
}