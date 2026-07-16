package com.cognizant.dn5.search;

import java.util.List;

public class SearchDemo {
    public static void main(String[] args) {
        List<Product> catalog = List.of(
            new Product(101, "Laptop",    75000.0, "Electronics"),
            new Product(102, "Headphones", 3500.0, "Electronics"),
            new Product(103, "Mouse",      1200.0, "Accessories"),
            new Product(104, "Keyboard",   2500.0, "Accessories"),
            new Product(105, "Monitor",   18000.0, "Electronics")
        );

        ProductSearchService service = new ProductSearchService();

        System.out.println("=== Linear Search by Name ===");
        Product found = service.linearSearchByName(catalog, "Mouse");
        System.out.println("Found: " + found);

        System.out.println("\n=== Binary Search by ID (sorted catalog) ===");
        List<Product> sorted = catalog.stream().sorted().toList();
        Product byId = service.binarySearchById(sorted, 103);
        System.out.println("Found by ID 103: " + byId);

        System.out.println("\n=== Recursive Binary Search ===");
        Product recursive = service.binarySearchRecursive(sorted, 105, 0, sorted.size() - 1);
        System.out.println("Found by ID 105 (recursive): " + recursive);

        System.out.println("\n=== Not Found ===");
        System.out.println("Search ID 999: " + service.binarySearchById(sorted, 999));
    }
}
