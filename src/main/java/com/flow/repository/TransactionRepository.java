package com.flow.repository;

import com.flow.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserId(Long userId);

    List<Transaction> findByCustomer_IdAndUserId(Long customerId, Long userId);

    Optional<Transaction> findByIdAndUserId(Long id, Long userId);
}