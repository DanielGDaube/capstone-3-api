package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.*;
import org.yearup.service.ProductService;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController
{
    // a shopping cart controller depends on the service layer
    private ShoppingCartService shoppingCartService;
    private UserService userService;
    private ProductService productService;

    // Constructor injects shoppingCartService, userService, and productService
    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService, ProductService productService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
        this.productService = productService;
    }

    // each method in this controller requires a Principal object as a parameter
    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        // get the currently logged in username
        String userName = principal.getName();
        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // use the shoppingCartService to get all items in the cart and return the cart
        return shoppingCartService.getByUserId(userId);
    }

    // Adds a product to the cart
    @PostMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> addToCart(@PathVariable int productId, Principal principal){
        String userName = principal.getName();

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        shoppingCartService.add(productId, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(getCart(principal));
    }

    // Updates the quantity of a cart item
    @PutMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> updateCartItem(@PathVariable int productId, @RequestBody ShoppingCartItem shoppingCartItem,Principal principal){
        String userName = principal.getName();
        ShoppingCart cart = getCart(principal);

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        if (productService.getById(productId) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        if (!cart.contains(productId))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);

        shoppingCartService.update(shoppingCartItem, userId, productId);
        return ResponseEntity.status(HttpStatus.OK).body(getCart(principal));
    }


    // Empties the cart to start new
    @Transactional
    @DeleteMapping
    public ResponseEntity<ShoppingCart> deleteCart(Principal principal){
        String userName = principal.getName();

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        shoppingCartService.delete(userId);
        return ResponseEntity.status(HttpStatus.OK).body(getCart(principal));
    }

}
