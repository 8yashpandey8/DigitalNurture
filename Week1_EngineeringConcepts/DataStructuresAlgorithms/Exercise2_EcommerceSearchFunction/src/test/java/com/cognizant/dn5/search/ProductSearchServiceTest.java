package com.cognizant.dn5.search;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ProductSearchServiceTest {

    private ProductSearchService service;
    private List<Product> catalog;
    private List<Product> sortedCatalog;

    @BeforeEach
    void setUp() {
        service = new ProductSearchService();
        catalog = List.of(
            new Product(101, "Laptop",     75000.0, "Electronics"),
            new Product(102, "Headphones",  3500.0, "Electronics"),
            new Product(103, "Mouse",       1200.0, "Accessories"),
            new Product(104, "Keyboard",    2500.0, "Accessories"),
            new Product(105, "Monitor",    18000.0, "Electronics")
        );
        sortedCatalog = catalog.stream().sorted().toList();
    }

    @Test
    void linearSearch_findsProductByName() {
        Product result = service.linearSearchByName(catalog, "Mouse");
        assertNotNull(result);
        assertEquals(103, result.id());
    }

    @Test
    void linearSearch_isCaseInsensitive() {
        Product result = service.linearSearchByName(catalog, "laptop");
        assertNotNull(result);
        assertEquals(101, result.id());
    }

    @Test
    void linearSearch_returnsNullForMissing() {
        assertNull(service.linearSearchByName(catalog, "Tablet"));
    }

    @Test
    void binarySearch_findsProductById() {
        Product result = service.binarySearchById(sortedCatalog, 104);
        assertNotNull(result);
        assertEquals("Keyboard", result.name());
    }

    @Test
    void binarySearch_returnsNullForMissing() {
        assertNull(service.binarySearchById(sortedCatalog, 999));
    }

    @Test
    void binarySearchRecursive_findsProduct() {
        Product result = service.binarySearchRecursive(sortedCatalog, 105, 0, sortedCatalog.size() - 1);
        assertNotNull(result);
        assertEquals("Monitor", result.name());
    }

    @Test
    void binarySearchRecursive_findsFirstElement() {
        Product result = service.binarySearchRecursive(sortedCatalog, 101, 0, sortedCatalog.size() - 1);
        assertNotNull(result);
        assertEquals("Laptop", result.name());
    }
}
