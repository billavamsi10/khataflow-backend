package com.flow.service;

import com.flow.model.Customer;
import com.flow.model.Transaction;
import com.flow.repository.CustomerRepository;
import com.flow.repository.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final CustomerRepository customerRepository;

    public TransactionService(TransactionRepository transactionRepository,
                              CustomerRepository customerRepository) {
        this.transactionRepository = transactionRepository;
        this.customerRepository = customerRepository;
    }

    public Transaction addTransaction(Transaction transaction, Long userId) {
        transaction.setUserId(userId);

        Customer customer = transaction.getCustomer();
        if (customer == null || customer.getId() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Customer is required");

        // Verify customer belongs to this user
        customer = customerRepository.findByIdAndUserId(customer.getId(), userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        // Update customer balance
        if ("CREDIT".equals(transaction.getType())) {
            customer.setBalance(customer.getBalance() + transaction.getAmount());
        } else if ("PAYMENT".equals(transaction.getType())) {
            customer.setBalance(customer.getBalance() - transaction.getAmount());
        }

        customerRepository.save(customer);
        transaction.setCustomer(customer);
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    public List<Transaction> getTransactionsByCustomer(Long customerId, Long userId) {
        return transactionRepository.findByCustomer_IdAndUserId(customerId, userId);
    }

    public void deleteTransaction(Long id, Long userId) {
        Transaction transaction = transactionRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Transaction not found"));

        Customer customer = transaction.getCustomer();
        if (customer != null) {
            // Reverse the balance effect
            if ("CREDIT".equals(transaction.getType())) {
                customer.setBalance(customer.getBalance() - transaction.getAmount());
            } else if ("PAYMENT".equals(transaction.getType())) {
                customer.setBalance(customer.getBalance() + transaction.getAmount());
            }
            customerRepository.save(customer);
        }

        transactionRepository.deleteById(id);
    }
}