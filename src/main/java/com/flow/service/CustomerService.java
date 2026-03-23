package com.flow.service;

import com.flow.model.Customer;
import com.flow.repository.CustomerRepository;
import com.flow.repository.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    public CustomerService(CustomerRepository customerRepository,
                           TransactionRepository transactionRepository) {
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    public Customer saveCustomer(Customer customer, Long userId) {
        customer.setUserId(userId);
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers(Long userId) {
        return customerRepository.findByUserId(userId);
    }

    public void deleteCustomer(Long id, Long userId) {
        // Verify ownership
        customerRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        // Check for existing transactions
        List<?> txns = transactionRepository.findByCustomer_IdAndUserId(id, userId);
        if (!txns.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Cannot delete customer with existing transactions. Delete transactions first.");
        }

        customerRepository.deleteById(id);
    }
}