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

        // Creates ShoppingCartItems from the found CartItems
        cartItems.forEach(cartItem -> {
                    ShoppingCartItem item = new ShoppingCartItem();

                    item.setProduct(productService.getById(cartItem.getProductId()));
                    item.setQuantity(cartItem.getQuantity());

                    items.put(cartItem.getProductId(), item);
                });

        // Creates a shopping cart and adds the ShoppingCartItems
        ShoppingCart cart = new ShoppingCart();
        cart.setItems(items);

        return cart;
    }

    // Adds a new item to the cart, existing items have their quantity increased
    public CartItem add(int productId, int userId){
        CartItem cartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (cartItem != null){
            int quantity = cartItem.getQuantity() + 1;

            cartItem.setQuantity(quantity);
        }

        else {
            cartItem = new CartItem();

            cartItem.setCartItemId(0);
            cartItem.setProductId(productId);
            cartItem.setUserId(userId);

        }

        return shoppingCartRepository.save(cartItem);
    }

    // Updates the quantity of an existing cart item
    public CartItem update(ShoppingCartItem shoppingCartItem, int userId, int productId){

        CartItem existing = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        existing.setQuantity(shoppingCartItem.getQuantity());

        return shoppingCartRepository.save(existing);
    }

    public void delete(int userId){

        shoppingCartRepository.deleteByUserId(userId);
    }
}
