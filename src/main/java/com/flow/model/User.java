package com.flow.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String firstName;

    private String lastName;
    private String phone;
    private String businessName;
    private String businessType;

    public Long getId()             { return id; }
    public String getEmail()        { return email; }
    public String getPassword()     { return password; }
    public String getFirstName()    { return firstName; }
    public String getLastName()     { return lastName; }
    public String getPhone()        { return phone; }
    public String getBusinessName() { return businessName; }
    public String getBusinessType() { return businessType; }

    public void setId(Long id)                        { this.id = id; }
    public void setEmail(String email)                { this.email = email; }
    public void setPassword(String password)          { this.password = password; }
    public void setFirstName(String firstName)        { this.firstName = firstName; }
    public void setLastName(String lastName)          { this.lastName = lastName; }
    public void setPhone(String phone)                { this.phone = phone; }
    public void setBusinessName(String businessName)  { this.businessName = businessName; }
    public void setBusinessType(String businessType)  { this.businessType = businessType; }
}