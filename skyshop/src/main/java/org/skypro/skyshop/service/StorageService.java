package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StorageService {
    private final Map<UUID, Product> products = new HashMap<>();
    private final Map<UUID, Article> articles = new HashMap<>();

    public StorageService() { fillTestData(); }

    public Collection<Product> getAllProducts() { return products.values(); }
    public Collection<Article> getAllArticles() { return articles.values(); }

    public Collection<Searchable> getAllSearchables() {
        List<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(articles.values());
        return all;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

    private void fillTestData() {
        // продукты
        Product apple   = new SimpleProduct(UUID.randomUUID(), "Яблоко", 95);
        Product milk    = new SimpleProduct(UUID.randomUUID(), "Молоко", 115);
        Product tea     = new DiscountedProduct(UUID.randomUUID(), "Чай", 150, 20);
        Product salt    = new FixPriceProduct(UUID.randomUUID(), "Соль");
        products.put(apple.getId(), apple);
        products.put(milk.getId(), milk);
        products.put(tea.getId(), tea);
        products.put(salt.getId(), salt);

        // статьи
        Article appleArt = new Article(UUID.randomUUID(), "Польза яблок", "Яблоки содержат витамины");
        Article milkArt  = new Article(UUID.randomUUID(), "О молоке", "Молоко - источник кальция");
        articles.put(appleArt.getId(), appleArt);
        articles.put(milkArt.getId(), milkArt);
    }
}

