package org.yearup.models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    // 8 private fields with column names
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private int orderId;

    @Column(name = "user_id")
    private int userId;

    @Column(name = "date")
    private LocalDateTime date;

    @Column(name = "address")
    private String address;

    @Column(name = "city")
    private String city;

    @Column(name = "state")
    private String state;

    @Column(name = "zip")
    private String zip;

    @Column(name = "shipping_amount")
    private BigDecimal shippingAmount;

    // Empty Constructor
    public Order() {
    }

    // Constructor with 8 parameters
    public Order(int orderId, int userId, LocalDateTime date, String address, String city, String state, String zip, BigDecimal shippingAmount) {
        this.orderId = orderId;
        this.userId = userId;
        this.date = date;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.shippingAmount = shippingAmount;
    }

    // Getters/Setters
    public int getOrderId() {return orderId;}

    public Order setOrderId(int orderId) {
        this.orderId = orderId;
        return this;
    }

    public int getUserId() {return userId;}

    public Order setUserId(int userId) {
        this.userId = userId;
        return this;
    }

    public LocalDateTime getDate() {return date;}

    public Order setDate(LocalDateTime date) {
        this.date = date;
        return this;
    }

    public String getAddress() {return address;}

    public Order setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getCity() {return city;}

    public Order setCity(String city) {
        this.city = city;
        return this;
    }

    public String getState() {return state;}

    public Order setState(String state) {
        this.state = state;
        return this;
    }

    public String getZip() {return zip;}

    public Order setZip(String zip) {
        this.zip = zip;
        return this;
    }

    public BigDecimal getShippingAmount() {return shippingAmount;}

    public Order setShippingAmount(BigDecimal shippingAmount) {
        this.shippingAmount = shippingAmount;
        return this;
    }
}
