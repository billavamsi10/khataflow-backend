package com.flow.controller;

import com.flow.model.Transaction;
import com.flow.model.User;
import com.flow.repository.CustomerRepository;
import com.flow.repository.TransactionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final CustomerRepository customerRepo;
    private final TransactionRepository transactionRepo;

    public DashboardController(CustomerRepository customerRepo,
                               TransactionRepository transactionRepo) {
        this.customerRepo = customerRepo;
        this.transactionRepo = transactionRepo;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getStats(@AuthenticationPrincipal User user) {
        Long userId = user.getId();

        List<Transaction> transactions = transactionRepo.findByUserId(userId);
        long totalCustomers = customerRepo.findByUserId(userId).size();

        double totalCredit = 0, totalPayment = 0;
        for (Transaction t : transactions) {
            if ("CREDIT".equals(t.getType())) totalCredit  += t.getAmount();
            if ("PAYMENT".equals(t.getType())) totalPayment += t.getAmount();
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCustomers", totalCustomers);
        stats.put("totalCredit",    totalCredit);
        stats.put("totalPayment",   totalPayment);

        return ResponseEntity.ok(stats);
    }
}