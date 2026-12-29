package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.*;
import org.yearup.repository.OrderLineItemRepository;
import org.yearup.repository.OrderRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class OrderService {

    // 3 private fields
    private final OrderRepository orderRepository;
    private final OrderLineItemRepository orderLineItemRepository;
    private final ProfileService profileService;

    // Constructor
    public OrderService(OrderRepository orderRepository, ProfileService profileService,
                        OrderLineItemRepository orderLineItemRepository) {

        this.orderRepository = orderRepository;
        this.profileService = profileService;
        this.orderLineItemRepository = orderLineItemRepository;
    }

    // Creates a new order to be sent to the database
    public Order create(int userId, ShoppingCart cart){

        LocalDateTime date = LocalDateTime.now();

        // Uses the current users profile to set the order address
        Profile profile = profileService.getById(userId);
        String address = profile.getAddress();
        String city = profile.getCity();
        String state = profile.getState();
        String zip = profile.getZip();

        // Uses the users cart to calculate the order total
        BigDecimal cartTotal = cart.getTotal();
        BigDecimal shippingFee = cartTotal.divide(new BigDecimal("10"), 2, RoundingMode.HALF_UP);
        BigDecimal shippingAmount = cartTotal.add(shippingFee);

        Order order = new Order(0, userId, date, address, city, state, zip, shippingAmount);
        orderRepository.save(order);

        // Creates order line items from the items in the current users cart
        Map<Integer, ShoppingCartItem> cartItems = cart.getItems();
        cartItems.forEach((productId, item ) -> {
            OrderLineItem orderItem = new OrderLineItem();

            orderItem.setOrderLineItemId(0);
            orderItem.setOrderId(order.getOrderId());
            orderItem.setProductId(productId);
            orderItem.setSalesPrice(item.getLineTotal());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setDiscount(item.getDiscountPercent());
            orderLineItemRepository.save(orderItem);
        });

        return order;
    }
}
