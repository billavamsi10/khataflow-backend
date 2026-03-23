package com.flow.controller;

import com.flow.model.Transaction;
import com.flow.model.User;
import com.flow.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Transaction> addTransaction(
            @RequestBody Transaction transaction,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.addTransaction(transaction, user.getId()));
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.getAllTransactions(user.getId()));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Transaction>> getByCustomer(
            @PathVariable Long customerId,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.getTransactionsByCustomer(customerId, user.getId()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTransaction(
            @PathVariable Long id,
            @AuthenticationPrincipal User user) {
        service.deleteTransaction(id, user.getId());
        return ResponseEntity.ok().build();
    }
}