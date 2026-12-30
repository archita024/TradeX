package com.TradeX.tradex.model;

// Instead of manually writing SQL to insert every stock, we can eventually
// create an Instrument object and save it through a repository.
// The Instrument class represents a stock (like RELIANCE or TCS) in your TradeX application.
// It allows JPA to store and retrieve that stock's information from the PostgreSQL instruments table.

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

// With @Entity, Hibernate can map its objects to rows in your
// Supabase instruments table.
@Entity
@Table(name = "instruments")
public class Instrument {

    @Id // Tells JPA that id is the primary key.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Database generates the ID.
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true, length = 20)
    private String symbol;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String name;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String exchange;

    @NotNull
    @Positive
    @Column(name = "current_price", nullable = false, precision = 19, scale = 2)
    private BigDecimal currentPrice;

    @NotNull
    @Positive
    @Column(name = "previous_close", nullable = false, precision = 19, scale = 2)
    private BigDecimal previousClose;

    @NotNull
    @Positive
    @Column(name = "day_open", nullable = false, precision = 19, scale = 2)
    private BigDecimal dayOpen;

    @Column(nullable = false)
    private boolean deleted = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    // Required by JPA
    protected Instrument() {
    }

    public Instrument(String symbol, String name, String exchange,
                      BigDecimal currentPrice, BigDecimal previousClose,
                      BigDecimal dayOpen) {
        this.symbol = symbol;
        this.name = name;
        this.exchange = exchange;
        this.currentPrice = currentPrice;
        this.previousClose = previousClose;
        this.dayOpen = dayOpen;
    }

    // Automatically set timestamps before inserting a new instrument
    @PrePersist
    protected void onCreate() {
        OffsetDateTime now = OffsetDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    // Automatically update updatedAt before updating an instrument
    @PreUpdate
    protected void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public String getExchange() {
        return exchange;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public BigDecimal getPreviousClose() {
        return previousClose;
    }

    public BigDecimal getDayOpen() {
        return dayOpen;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    // Setters

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExchange(String exchange) {
        this.exchange = exchange;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public void setPreviousClose(BigDecimal previousClose) {
        this.previousClose = previousClose;
    }

    public void setDayOpen(BigDecimal dayOpen) {
        this.dayOpen = dayOpen;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}