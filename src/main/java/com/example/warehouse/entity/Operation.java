package com.example.warehouse.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "operations", indexes = {
        @Index(name = "idx_operations_product_time", columnList = "product_id, timestamp"),
        @Index(name = "idx_operations_time", columnList = "timestamp")
})
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false, updatable = false)
    private Product product;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false, length = 20)
    private OperationType type;

    @Column(nullable = false, updatable = false)
    private int quantity;

    @Column(nullable = false, updatable = false, length = 120)
    private String recipient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "performed_by_id", nullable = false, updatable = false)
    private User performedBy;

    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false, updatable = false)
    private int balanceBefore;

    @Column(nullable = false, updatable = false)
    private int balanceAfter;

    @Column(updatable = false, length = 500)
    private String comment;

    protected Operation() {
    }

    public Operation(Product product,
                     OperationType type,
                     int quantity,
                     String recipient,
                     User performedBy,
                     LocalDateTime timestamp,
                     int balanceBefore,
                     int balanceAfter,
                     String comment) {
        this.product = product;
        this.type = type;
        this.quantity = quantity;
        this.recipient = recipient;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.comment = comment;
    }

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public OperationType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getRecipient() {
        return recipient;
    }

    public User getPerformedBy() {
        return performedBy;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getBalanceBefore() {
        return balanceBefore;
    }

    public int getBalanceAfter() {
        return balanceAfter;
    }

    public String getComment() {
        return comment;
    }
}
