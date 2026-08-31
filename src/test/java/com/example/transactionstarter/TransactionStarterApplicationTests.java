package com.example.transactionstarter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TransactionStarterApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    // 1. A transaction is created successfully
    @Test
    void createTransactionSuccessfully() throws Exception {

        String transaction = """
                {
                    "transactionId": "TEST001",
                    "customerId": "CUST001",
                    "amount": 5000,
                    "currency": "INR",
                    "transactionType": "PAYMENT",
                    "transactionStatus": "PENDING"
                }
                """;

        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transaction))
                .andExpect(status().isOk());
    }

    // 2. A transaction is rejected because it fails validation
    @Test
    void rejectInvalidTransaction() throws Exception {

        String transaction = """
                {
                    "transactionId": "",
                    "customerId": "CUST001",
                    "amount": -500,
                    "currency": "INR",
                    "transactionType": "PAYMENT",
                    "transactionStatus": "PENDING"
                }
                """;

        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transaction))
                .andExpect(status().isBadRequest());
    }

    // 3. A duplicate Transaction ID is rejected
    @Test
    void rejectDuplicateTransactionId() throws Exception {

        String transaction = """
                {
                    "transactionId": "TXN100",
                    "customerId": "CUST001",
                    "amount": 1000,
                    "currency": "INR",
                    "transactionType": "PAYMENT",
                    "transactionStatus": "PENDING"
                }
                """;

        // First creation - should succeed
        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transaction))
                .andExpect(status().isOk());

        // Second creation with the same Transaction ID - should fail
        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transaction))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Transaction ID already exists"));
    }

    // 4. A request for a transaction that does not exist
    @Test
    void getNonExistingTransaction() throws Exception {

        mockMvc.perform(get("/transactions/DOES_NOT_EXIST"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Transaction not found"));
    }
    
    
}