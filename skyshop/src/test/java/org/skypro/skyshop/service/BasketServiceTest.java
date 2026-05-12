package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @Test
    void addNonExistingProductShouldThrowException() {

        UUID invalidId = UUID.randomUUID();

        when(storageService.getProductById(invalidId))
                .thenReturn(Optional.empty());

        assertThrows(
                NoSuchProductException.class,
                () -> basketService.addProduct(invalidId)
        );
    }

    @Test
    void addExistingProductShouldCallAddProduct() {

        UUID validId = UUID.randomUUID();

        Product product = new SimpleProduct(
                validId,
                "Яблоко",
                100
        );

        when(storageService.getProductById(validId))
                .thenReturn(Optional.of(product));

        basketService.addProduct(validId);

        verify(productBasket, times(1))
                .addProduct(validId);
    }

    @Test
    void getUserBasketShouldReturnEmptyBasket() {

        when(productBasket.getProducts())
                .thenReturn(Map.of());

        UserBasket userBasket =
                basketService.getUserBasket();

        assertThat(userBasket.getItems()).isEmpty();

        assertThat(userBasket.getTotal()).isZero();
    }

    @Test
    void getUserBasketShouldReturnBasketWithProducts() {

        UUID productId = UUID.randomUUID();

        Product product = new SimpleProduct(
                productId,
                "Молоко",
                200
        );

        Map<UUID, Integer> basketMap = new HashMap<>();

        basketMap.put(productId, 3);

        when(productBasket.getProducts())
                .thenReturn(basketMap);

        when(storageService.getProductById(productId))
                .thenReturn(Optional.of(product));

        UserBasket userBasket =
                basketService.getUserBasket();

        assertThat(userBasket.getItems())
                .hasSize(1);

        assertThat(userBasket.getTotal())
                .isEqualTo(600);
    }
}