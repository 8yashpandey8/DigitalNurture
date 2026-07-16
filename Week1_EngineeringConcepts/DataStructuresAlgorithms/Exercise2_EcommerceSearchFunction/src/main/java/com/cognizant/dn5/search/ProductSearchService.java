package com.cognizant.dn5.search;

import java.util.List;

public class ProductSearchService {

    
    public Product linearSearchByName(List<Product> catalog, String name) {
        for (Product p : catalog) {                  // O(n) iterations
            if (p.name().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    
    public Product binarySearchById(List<Product> sortedCatalog, int targetId) {
        int low = 0, high = sortedCatalog.size() - 1;

        while (low <= high) {                        // O(log n) iterations
            int mid = low + (high - low) / 2;       // avoids integer overflow
            Product midProduct = sortedCatalog.get(mid);

            if (midProduct.id() == targetId) {
                return midProduct;
            } else if (midProduct.id() < targetId) {
                low = mid + 1;                       // discard left half
            } else {
                high = mid - 1;                      // discard right half
            }
        }
        return null;
    }

    
    public Product binarySearchRecursive(List<Product> sorted, int targetId, int low, int high) {
        if (low > high) return null;

        int mid = low + (high - low) / 2;
        Product midProduct = sorted.get(mid);

        if (midProduct.id() == targetId) return midProduct;
        if (midProduct.id() < targetId)  return binarySearchRecursive(sorted, targetId, mid + 1, high);
        return binarySearchRecursive(sorted, targetId, low, mid - 1);
    }
}
