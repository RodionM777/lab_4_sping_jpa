package com.example.lab4.runner;

import com.example.lab4.entity.Product;
import com.example.lab4.entity.Store;
import com.example.lab4.service.ProductService;
import com.example.lab4.service.StoreService;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.UUID;

@Component
@Order(2)
public class CliRunner {

    private final StoreService storeService;
    private final ProductService productService;

    public CliRunner(StoreService storeService, ProductService productService) {
        this.storeService = storeService;
        this.productService = productService;
    }

    public void runInteractiveLoop() {
        Scanner scanner = new Scanner(System.in);
        printCommands();

        boolean running = true;
        while (running) {
            System.out.print("\n> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String cmd = scanner.nextLine().trim().toLowerCase();

            switch (cmd) {
                case "help", "commands" -> printCommands();
                case "categories" -> listCategories();
                case "elements" -> listElements(scanner);
                case "add" -> addElement(scanner);
                case "delete" -> deleteElement(scanner);
                case "stop", "exit", "quit" -> {
                    System.out.println("Stopping application...");
                    running = false;
                }
                default -> System.out.println("Unknown command. Type 'help' to list available commands.");
            }
        }
    }

    private void printCommands() {
        System.out.println("=== Available Commands ===");
        System.out.println("  help       - List available commands");
        System.out.println("  categories - List all categories");
        System.out.println("  elements   - List all elements (or filter by category)");
        System.out.println("  add        - Add a new element with category selection");
        System.out.println("  delete     - Delete an existing element");
        System.out.println("  stop       - Stop the application");
    }

    private void listCategories() {
        List<Store> stores = storeService.findAll();
        if (stores.isEmpty()) {
            System.out.println("No categories found.");
            return;
        }
        System.out.println("--- All Categories ---");
        for (int i = 0; i < stores.size(); i++) {
            System.out.println((i + 1) + ". " + stores.get(i));
        }
    }

    private void listElements(Scanner scanner) {
        System.out.print("Filter by category? (y/N): ");
        String choice = scanner.nextLine().trim().toLowerCase();

        List<Product> products;
        if ("y".equals(choice) || "yes".equals(choice)) {
            Optional<Store> category = selectCategory(scanner);
            if (category.isEmpty()) {
                return;
            }
            products = productService.findAllByStore(category.get());
        } else {
            products = productService.findAll();
        }

        if (products.isEmpty()) {
            System.out.println("No elements found.");
            return;
        }
        System.out.println("--- Elements ---");
        products.forEach(System.out::println);
    }

    private void addElement(Scanner scanner) {
        Optional<Store> category = selectCategory(scanner);
        if (category.isEmpty()) {
            return;
        }

        System.out.print("Element name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Stock count: ");
        int stockCount = Integer.parseInt(scanner.nextLine().trim());

        Product product = Product.builder()
                .name(name)
                .price(price)
                .stockCount(stockCount)
                .store(category.get())
                .build();

        productService.save(product);
        System.out.println("Saved element: " + product);
    }

    private void deleteElement(Scanner scanner) {
        List<Product> all = productService.findAll();
        if (all.isEmpty()) {
            System.out.println("No elements to delete.");
            return;
        }
        all.forEach(System.out::println);

        System.out.print("Enter element UUID to delete: ");
        String rawId = scanner.nextLine().trim();
        try {
            UUID id = UUID.fromString(rawId);
            if (productService.findById(id).isEmpty()) {
                System.out.println("No element found with UUID: " + id);
                return;
            }
            productService.deleteById(id);
            System.out.println("Deleted element with UUID: " + id);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid UUID format.");
        }
    }

    private Optional<Store> selectCategory(Scanner scanner) {
        List<Store> stores = storeService.findAll();
        if (stores.isEmpty()) {
            System.out.println("No categories available.");
            return Optional.empty();
        }
        System.out.println("Select category:");
        for (int i = 0; i < stores.size(); i++) {
            System.out.println((i + 1) + ". " + stores.get(i).getName() + " [" + stores.get(i).getId() + "]");
        }
        System.out.print("Enter number (1-" + stores.size() + "): ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (idx < 0 || idx >= stores.size()) {
                System.out.println("Selection out of range.");
                return Optional.empty();
            }
            return Optional.of(stores.get(idx));
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return Optional.empty();
        }
    }
}