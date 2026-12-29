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

    private final OrderRepository orderRepository;
    private final OrderLineItemRepository orderLineItemRepository;
    private final ShoppingCartService shoppingCartService;
    private final ProfileService profileService;

    public OrderService(OrderRepository orderRepository, ShoppingCartService shoppingCartService,
                        ProfileService profileService, OrderLineItemRepository orderLineItemRepository) {

        this.orderRepository = orderRepository;
        this.shoppingCartService = shoppingCartService;
        this.profileService = profileService;
        this.orderLineItemRepository = orderLineItemRepository;
    }

    public Order create(int userId){

        LocalDateTime date = LocalDateTime.now();

        Profile profile = profileService.getById(userId);
        String address = profile.getAddress();
        String city = profile.getCity();
        String state = profile.getState();
        String zip = profile.getZip();

        ShoppingCart cart = shoppingCartService.getByUserId(userId);
        BigDecimal cartTotal = cart.getTotal();
        BigDecimal shippingFee = cartTotal.divide(new BigDecimal("10"), 2, RoundingMode.HALF_UP);
        BigDecimal shippingAmount = cartTotal.add(shippingFee);

        Order order = new Order(0, userId, date, address, city, state, zip, shippingAmount);
        orderRepository.save(order);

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

        shoppingCartService.delete(userId);

        return order;
    }
}
