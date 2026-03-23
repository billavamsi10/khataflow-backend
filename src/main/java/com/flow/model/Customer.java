package com.flow.model;

import jakarta.persistence.*;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Links this customer to the business owner (User)
    @Column(nullable = false)
    private Long userId;

    private String name;
    private String phone;
    private double balance;

    public Customer() {}

    public Long getId()           { return id; }
    public Long getUserId()       { return userId; }
    public String getName()       { return name; }
    public String getPhone()      { return phone; }
    public double getBalance()    { return balance; }

    public void setUserId(Long userId)    { this.userId = userId; }
    public void setName(String name)      { this.name = name; }
    public void setPhone(String phone)    { this.phone = phone; }
    public void setBalance(double balance){ this.balance = balance; }
}