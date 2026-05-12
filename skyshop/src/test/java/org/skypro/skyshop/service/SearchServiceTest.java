package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.SearchResult;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    void searchShouldReturnEmptyListWhenStorageIsEmpty() {

        when(storageService.getAllSearchables())
                .thenReturn(List.of());

        Collection<SearchResult> results =
                searchService.search("яблоко");

        assertThat(results).isEmpty();
    }

    @Test
    void searchShouldReturnEmptyListWhenNoMatchesFound() {

        Product product = new SimpleProduct(
                UUID.randomUUID(),
                "Молоко",
                100
        );

        when(storageService.getAllSearchables())
                .thenReturn(List.of(product));

        Collection<SearchResult> results =
                searchService.search("Хлеб");

        assertThat(results).isEmpty();
    }

    @Test
    void searchShouldReturnOneResultWhenMatchExists() {

        Product product = new SimpleProduct(
                UUID.randomUUID(),
                "Тестовый продукт",
                100
        );

        when(storageService.getAllSearchables())
                .thenReturn(List.of(product));

        Collection<SearchResult> results =
                searchService.search("Тест");

        assertThat(results).hasSize(1);

        SearchResult result = results.iterator().next();

        assertThat(result.getName())
                .isEqualTo("Тестовый продукт");
    }
}