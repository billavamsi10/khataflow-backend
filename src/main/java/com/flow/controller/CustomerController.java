package com.flow.controller;

import com.flow.model.Customer;
import com.flow.model.User;
import com.flow.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Customer> addCustomer(
            @RequestBody Customer customer,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.saveCustomer(customer, user.getId()));
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getCustomers(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.getAllCustomers(user.getId()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(
            @PathVariable Long id,
            @AuthenticationPrincipal User user) {
        service.deleteCustomer(id, user.getId());
        return ResponseEntity.ok().build();
    }
}