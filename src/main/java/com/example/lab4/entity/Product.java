package com.example.lab4.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "stock_count", nullable = false)
    private int stockCount;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    protected Product() {
    }

    private Product(Builder builder) {
        this.id = builder.id != null ? builder.id : UUID.randomUUID();
        this.name = builder.name;
        this.price = builder.price;
        this.stockCount = builder.stockCount;
        this.store = builder.store;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockCount() {
        return stockCount;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        if (this.store == store) {
            return;
        }
        this.store = store;
        if (store != null && !store.getProducts().contains(this)) {
            store.addProduct(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product other)) return false;
        return id != null && Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        String storeIdStr = (store != null) ? store.getId().toString() : "null";
        return "Product[id=" + id + ", name='" + name + "', price=" + price
                + ", stockCount=" + stockCount + ", storeId=" + storeIdStr + "]";
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private String name;
        private double price;
        private int stockCount;
        private Store store;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        public Builder stockCount(int stockCount) {
            this.stockCount = stockCount;
            return this;
        }

        public Builder store(Store store) {
            this.store = store;
            return this;
        }

        public Product build() {
            Objects.requireNonNull(name, "name must not be null");
            Product product = new Product(this);
            return product;
        }
    }
}