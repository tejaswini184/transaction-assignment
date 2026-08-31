package com.example.transactionstarter.repository;

import com.example.transactionstarter.model.Transaction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryTransactionRepository implements TransactionRepository {

    private final ConcurrentMap<String, Transaction> transactions =
            new ConcurrentHashMap<>();

    @Override
    public Transaction save(Transaction transaction) {
        transactions.put(transaction.getTransactionId(), transaction);
        return transaction;
    }

    @Override
    public Optional<Transaction> findById(String transactionId) {
        return Optional.ofNullable(transactions.get(transactionId));
    }

    @Override
    public List<Transaction> findByCustomerId(String customerId) {
        List<Transaction> result = new ArrayList<>();

        for (Transaction transaction : transactions.values()) {
            if (transaction.getCustomerId().equals(customerId)) {
                result.add(transaction);
            }
        }

        return result;
    }
}