package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ShoppingCartServiceTest {

    @Mock
    private ShoppingCartRepository shoppingCartRepository;
    @Mock
    private ProductService productService;
    @InjectMocks
    private ShoppingCartService shoppingCartService;

    @BeforeEach
    void setUp() {
        shoppingCartService = new ShoppingCartService(shoppingCartRepository, productService);
    }

    @Test
    public void getByUserId_UsersId_ReturnsShoppingCartOfCartItems(){
        // Arrange
        CartItem item1 = new CartItem();
        item1.setUserId(1);
        item1.setProductId(1);
        item1.setQuantity(4);

        CartItem item2 = new CartItem();
        item2.setUserId(1);
        item2.setProductId(2);
        item2.setQuantity(3);

        List<CartItem> cartItems = List.of(item1, item2);
        when(shoppingCartRepository.findByUserId(1)).thenReturn(cartItems);

        // Act
        ShoppingCart shoppingCart = shoppingCartService.getByUserId(1);

        // Assert
        assertNotNull(shoppingCart);
        assertEquals(cartItems.get(0).getQuantity(), shoppingCart.getItems().get(1).getQuantity());
    }

    @Test
    public void add_ExistingItem_QuantityIsPlus1(){
        // Arrange
        CartItem item = new CartItem();
        item.setUserId(1);
        item.setProductId(1);
        item.setQuantity(1);
        when(shoppingCartRepository.findByUserIdAndProductId(1,1)).thenReturn(item);
        when(shoppingCartRepository.save(any(CartItem.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        CartItem actual = shoppingCartService.add(1,1);

        // Assert
        assertNotNull(actual);
        assertEquals(2,actual.getQuantity());
    }
}
