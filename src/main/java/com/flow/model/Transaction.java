package com.flow.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Links transaction to business owner
    @Column(nullable = false)
    private Long userId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private double amount;

    private String type; // CREDIT or PAYMENT

    private String description;

    private LocalDate date;

    // ── Loan-specific fields (nullable for regular transactions) ──
    private Double interestRate;   // annual %
    private Integer tenureMonths;
    private Double emi;
    private String interestType;   // "simple" or "compound"
    private Double principalAmount;
    private Double totalInterest;

    public Transaction() {}

    public Long getId()                  { return id; }
    public Long getUserId()              { return userId; }
    public Customer getCustomer()        { return customer; }
    public double getAmount()            { return amount; }
    public String getType()              { return type; }
    public String getDescription()       { return description; }
    public LocalDate getDate()           { return date; }
    public Double getInterestRate()      { return interestRate; }
    public Integer getTenureMonths()     { return tenureMonths; }
    public Double getEmi()               { return emi; }
    public String getInterestType()      { return interestType; }
    public Double getPrincipalAmount()   { return principalAmount; }
    public Double getTotalInterest()     { return totalInterest; }

    public void setUserId(Long userId)              { this.userId = userId; }
    public void setCustomer(Customer customer)      { this.customer = customer; }
    public void setAmount(double amount)            { this.amount = amount; }
    public void setType(String type)                { this.type = type; }
    public void setDescription(String description)  { this.description = description; }
    public void setDate(LocalDate date)             { this.date = date; }
    public void setInterestRate(Double v)           { this.interestRate = v; }
    public void setTenureMonths(Integer v)          { this.tenureMonths = v; }
    public void setEmi(Double v)                    { this.emi = v; }
    public void setInterestType(String v)           { this.interestType = v; }
    public void setPrincipalAmount(Double v)        { this.principalAmount = v; }
    public void setTotalInterest(Double v)          { this.totalInterest = v; }
}