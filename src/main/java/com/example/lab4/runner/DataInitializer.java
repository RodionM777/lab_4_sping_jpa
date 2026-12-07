package com.example.lab4.runner;

import com.example.lab4.entity.Product;
import com.example.lab4.entity.Store;
import com.example.lab4.service.ProductService;
import com.example.lab4.service.StoreService;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class DataInitializer {

    private final StoreService storeService;
    private final ProductService productService;

    public DataInitializer(StoreService storeService, ProductService productService) {
        this.storeService = storeService;
        this.productService = productService;
    }

    public void seedData() {
        Store techHub = storeService.save(Store.builder()
                .name("TechHub")
                .city("Gdansk")
                .foundedYear(2015)
                .build());

        Store homeStyle = storeService.save(Store.builder()
                .name("HomeStyle")
                .city("Sopot")
                .foundedYear(2019)
                .build());

        Store bookNook = storeService.save(Store.builder()
                .name("BookNook")
                .city("Gdynia")
                .foundedYear(2021)
                .build());

        productService.save(Product.builder()
                .name("Laptop")
                .price(1299.99)
                .stockCount(12)
                .store(techHub)
                .build());

        productService.save(Product.builder()
                .name("Wireless Mouse")
                .price(39.99)
                .stockCount(45)
                .store(techHub)
                .build());

        productService.save(Product.builder()
                .name("Desk Lamp")
                .price(59.50)
                .stockCount(30)
                .store(homeStyle)
                .build());

        productService.save(Product.builder()
                .name("Ergonomic Chair")
                .price(249.00)
                .stockCount(5)
                .store(homeStyle)
                .build());

        productService.save(Product.builder()
                .name("Java Guide")
                .price(49.00)
                .stockCount(20)
                .store(bookNook)
                .build());

        System.out.println("[DataInitializer] Initial data populated via service layer.");
    }
}