package com.example.transactionstarter.service;

import com.example.transactionstarter.model.Transaction;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    private final Map<String, Transaction> transactions = new HashMap<>();

    // A. Create Transaction
    public Transaction createTransaction(Transaction transaction) {

        // Validate Transaction ID
        if (transaction.getTransactionId() == null ||
                transaction.getTransactionId().isBlank()) {
            throw new IllegalArgumentException("Transaction ID is required");
        }

        // Validate Customer ID
        if (transaction.getCustomerId() == null ||
                transaction.getCustomerId().isBlank()) {
            throw new IllegalArgumentException("Customer ID is required");
        }

        // Validate Amount
        if (transaction.getAmount() == null ||
                transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        // Validate Currency
        if (transaction.getCurrency() == null ||
                transaction.getCurrency().isBlank()) {
            throw new IllegalArgumentException("Currency is required");
        }

        // Validate Transaction Type
        if (transaction.getTransactionType() == null ||
                transaction.getTransactionType().isBlank()) {
            throw new IllegalArgumentException("Transaction type is required");
        }

        // Validate Transaction Status
        if (transaction.getTransactionStatus() == null ||
                transaction.getTransactionStatus().isBlank()) {
            throw new IllegalArgumentException("Transaction status is required");
        }

        // Reject duplicate Transaction ID
        if (transactions.containsKey(transaction.getTransactionId())) {
            throw new IllegalArgumentException("Transaction ID already exists");
        }

        transactions.put(transaction.getTransactionId(), transaction);

        return transaction;
    }

    // B. Get Transaction by ID
    public Transaction getTransaction(String transactionId) {

        Transaction transaction = transactions.get(transactionId);

        if (transaction == null) {
            throw new RuntimeException("Transaction not found");
        }

        return transaction;
    }

    // Get All Transactions
    public List<Transaction> getAllTransactions() {

        return new ArrayList<>(transactions.values());
    }

    // D. Get Transactions by Customer ID
    public List<Transaction> getTransactionsByCustomerId(String customerId) {

        List<Transaction> customerTransactions = new ArrayList<>();

        for (Transaction transaction : transactions.values()) {

            if (transaction.getCustomerId().equals(customerId)) {
                customerTransactions.add(transaction);
            }
        }

        return customerTransactions;
    }

    // C. Update Transaction
    public Transaction updateTransactionStatus(
            String transactionId,
            String newStatus) {

        Transaction transaction = transactions.get(transactionId);

        if (transaction == null) {
            throw new RuntimeException("Transaction not found");
        }

        String currentStatus = transaction.getTransactionStatus();

        // Allow only PENDING -> COMPLETED or PENDING -> FAILED
        if (!currentStatus.equals("PENDING")) {
            throw new IllegalArgumentException(
                    "Status can only be changed from PENDING");
        }

        if (!newStatus.equals("COMPLETED") &&
                !newStatus.equals("FAILED")) {
            throw new IllegalArgumentException(
                    "Invalid status. Use COMPLETED or FAILED");
        }

        transaction.setTransactionStatus(newStatus);

        return transaction;
    }

    // Delete Transaction
    public boolean deleteTransaction(String transactionId) {

        return transactions.remove(transactionId) != null;
    }
}