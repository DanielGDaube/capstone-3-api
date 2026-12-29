package org.yearup.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_line_items")
public class OrderLineItem {

    // 6 private fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_line_item_id")
    private int orderLineItemId;

    @Column(name = "order_id")
    private int orderId;

    @Column(name = "product_id")
    private int productId;

    @Column(name = "sales_price")
    private BigDecimal salesPrice;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "discount")
    private BigDecimal discount;

    // Getters/Setters
    public int getOrderLineItemId() {return orderLineItemId;}

    public OrderLineItem setOrderLineItemId(int orderLineItemId) {
        this.orderLineItemId = orderLineItemId;
        return this;
    }

    public int getOrderId() {return orderId;}

    public OrderLineItem setOrderId(int orderId) {
        this.orderId = orderId;
        return this;
    }

    public int getProductId() {return productId;}

    public OrderLineItem setProductId(int productId) {
        this.productId = productId;
        return this;
    }

    public BigDecimal getSalesPrice() {return salesPrice;}

    public OrderLineItem setSalesPrice(BigDecimal salesPrice) {
        this.salesPrice = salesPrice;
        return this;
    }

    public int getQuantity() {return quantity;}

    public OrderLineItem setQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    public BigDecimal getDiscount() {return discount;}

    public OrderLineItem setDiscount(BigDecimal discount) {
        this.discount = discount;
        return this;
    }
}
