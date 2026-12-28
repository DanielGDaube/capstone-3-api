package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        // load the user's cart rows, look up each product, and build the ShoppingCart
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);
        Map<Integer, ShoppingCartItem> items = new HashMap<>();

        cartItems.stream()
                .map(CartItem::getProductId)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.collectingAndThen(Collectors.counting(), Long::intValue)))
                .forEach((productId, quantity) -> {
                    ShoppingCartItem item = new ShoppingCartItem();

                    item.setProduct(productService.getById(productId));
                    item.setQuantity(quantity);

                    items.put(productId, item);
                });
        ShoppingCart cart = new ShoppingCart();
        cart.setItems(items);

        return cart;
    }

    // add additional methods here
}
