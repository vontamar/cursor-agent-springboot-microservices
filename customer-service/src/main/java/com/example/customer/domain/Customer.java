package com.example.customer.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "customers", uniqueConstraints = @UniqueConstraint(name = "uk_customer_email", columnNames = "email"))
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 80) private String firstName;
    @Column(nullable = false, length = 80) private String lastName;
    @Column(nullable = false, unique = true, length = 160) private String email;
    protected Customer() {}
    public Customer(String firstName, String lastName, String email) { this.firstName=firstName; this.lastName=lastName; this.email=email; }
    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public void update(String firstName, String lastName, String email) { this.firstName=firstName; this.lastName=lastName; this.email=email; }
}
