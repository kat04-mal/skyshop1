package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

public abstract class Product implements Searchable {
    private final UUID id;
    private final String name;

    public Product(UUID id, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        }
        this.id = id;
        this.name = name;
    }

    @Override
    public UUID getId() { return id; }

    @Override
    public String getName() { return name; }

    public abstract int getPrice();

    public boolean isSpecial() { return false; }

    @JsonIgnore
    @Override
    public String getSearchTerm() { return name; }

    @JsonIgnore
    @Override
    public String getContentType() { return "PRODUCT"; }
}
