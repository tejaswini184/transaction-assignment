package com.example.transactionstarter.controller;

import com.example.transactionstarter.model.Transaction;
import com.example.transactionstarter.service.TransactionService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return transactionService.createTransaction(transaction);
    }

    @GetMapping("/{transactionId}")
    public Transaction getTransaction(@PathVariable String transactionId) {
        return transactionService.getTransaction(transactionId);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }
    @GetMapping("/customer/{customerId}")
    public List<Transaction> getTransactionsByCustomerId(@PathVariable String customerId) {
        return transactionService.getTransactionsByCustomerId(customerId);
    }
    
    

    @PutMapping("/{transactionId}/status")
    public Transaction updateTransactionStatus(
            @PathVariable String transactionId,
            @RequestBody Map<String, String> request) {

        String newStatus = request.get("transactionStatus");

        return transactionService.updateTransactionStatus(
                transactionId, newStatus);
    }

    @DeleteMapping("/{transactionId}")
    public String deleteTransaction(@PathVariable String transactionId) {
        boolean deleted = transactionService.deleteTransaction(transactionId);

        if (deleted) {
            return "Transaction deleted successfully";
        }

        return "Transaction not found";
    }
}