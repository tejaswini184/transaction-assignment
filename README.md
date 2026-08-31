# Transaction Processing Service

## 1. Understanding of the Problem

This project implements a small transaction-processing service using Spring Boot.

The service supports four operations:

1. Create a transaction
2. Get a transaction by transaction ID
3. Update the status of an existing transaction
4. Retrieve all transactions belonging to a customer

Each transaction contains:

* Transaction ID
* Customer ID
* Amount
* Currency
* Transaction Type
* Transaction Status

## 2. Assumptions

* Transaction IDs are treated as unique identifiers.
* Only existing transactions can have their status updated.
* No additional currency, amount-limit, or transaction-type restrictions were specified, so the basic validation rules are applied.

## 3. Validation Rules

The application considers a transaction valid when:

* Transaction ID — required and unique.
* Customer ID — required.
* Amount — required and must be greater than 0.
* Currency — required.
* Transaction Type — required.
* Transaction Status — required.

Error handling:

* Getting a transaction that doesn't exist → 404 Not Found with Transaction not found.
* Updating a transaction that doesn't exist → 404 Not Found with Transaction not found.
* Duplicate transaction ID → 400 Bad Request with the message Transaction ID already exists.
* A transaction with PENDING status can transition to COMPLETED or FAILED, and once it reaches COMPLETED or FAILED, its status cannot be changed again.

## 4. API Endpoints

* POST `/transactions` — Creates a new transaction.
* GET `/transactions/{transactionId}` — Retrieves a transaction by transaction ID.
* PUT `/transactions/{transactionId}/status` — Updates the status of an existing transaction.
* GET `/transactions/customer/{customerId}` — Retrieves all transactions belonging to a customer.

## 5. Testing

Automated tests were implemented using JUnit 5, Spring Boot Test, and MockMvc.

The tests cover:

1. Successful transaction creation
2. Validation failure
3. Duplicate transaction ID rejection
4. Request for a transaction that does not exist


## 6. Known Limitations

* The test suite focuses on the required scenarios.
* Additional edge-case tests could be added.


## 7. AI Usage Disclosure

I used ChatGPT as an AI coding assistant during this exercise.
I used it to understand the requirements, discuss implementation approaches, troubleshoot API and test errors, and review test cases.
It suggested approaches for implementing and testing the transaction APIs. I reviewed and adapted the suggestions to the existing starter project.

### What I changed, corrected or rejected

I reviewed the AI suggestions against the starter project's existing code and adapted them where necessary. I corrected the API request format and endpoint usage during testing to match my implementation.

### Anything the AI got wrong

An initial approach for testing the PUT status-update endpoint did not match the implemented endpoint, which resulted in a `405 Method Not Allowed` error. I identified the mismatch, corrected it, and retested the endpoint. I also corrected an incorrectly formatted JSON request that caused a deserialization error.

### How I checked the final result

I tested the implemented APIs and added automated tests using MockMvc. I verified validation errors, duplicate transaction handling, transaction-not-found handling, and successful transaction creation. Finally, I ran `mvnw.cmd clean test`, which completed successfully with `BUILD SUCCESS`.

### Test Run Output

The complete test suite was executed using:

```text
mvnw.cmd clean test
```

The build completed successfully:

```text
[INFO] BUILD SUCCESS
```

The test class contains 4 automated test cases, and the test run completed without failures.













  
