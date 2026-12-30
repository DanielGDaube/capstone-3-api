package org.yearup.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.CartItem;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
public class ShoppingCartRepositoryTest {

    @Autowired
    private ShoppingCartRepository shoppingCartRepository;

    @Test
    public void findByUserId_ShouldReturn_CorrectCartItems(){
        // Arrange
        int userId = 1;

        // Act
        List<CartItem> cart = shoppingCartRepository.findByUserId(userId);

        // Assert
        assertFalse(cart.isEmpty(), "User 1 should have cart items.");

        for (CartItem item : cart) {
            assertEquals(userId, item.getUserId(),
                    "Every cart item should belong to user 1.");
        }
    }

    @Test
    public void findByUserIdAndProductId_ShouldReturn_CorrectCartItem(){
        // Arrange
        int userId = 1;
        int productId = 2;

        // Act
        CartItem actual = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        // Assert
        assertNotNull(actual, "Because product 2 should exist in user 1's cart in the test database.");
        assertEquals(2, actual.getProductId(), "Because I tried to get product 2 from user 1's cart.");
    }
}
