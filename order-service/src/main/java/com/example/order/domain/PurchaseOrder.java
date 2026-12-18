package com.example.order.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name="purchase_orders")
public class PurchaseOrder {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private Long customerId;
    @Column(nullable=false,length=80) private String productCode;
    @Column(nullable=false) private Integer quantity;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal unitPrice;
    @Column(nullable=false) private Instant createdAt;
    protected PurchaseOrder() {}
    public PurchaseOrder(Long customerId,String productCode,Integer quantity,BigDecimal unitPrice) { this.customerId=customerId; this.productCode=productCode; this.quantity=quantity; this.unitPrice=unitPrice; this.createdAt=Instant.now(); }
    public Long getId(){return id;} public Long getCustomerId(){return customerId;} public String getProductCode(){return productCode;} public Integer getQuantity(){return quantity;} public BigDecimal getUnitPrice(){return unitPrice;} public Instant getCreatedAt(){return createdAt;}
}
