package com.cognizant.dn5.junit;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ShoppingCart {
    private final List<Map.Entry<String, Double>> items = new ArrayList<>();

    public void addItem(String name, double price) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Item name required");
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        items.add(Map.entry(name, price));
    }

    public void removeItem(String name) {
        items.removeIf(e -> e.getKey().equalsIgnoreCase(name));
    }

    public double getTotal() {
        return items.stream().mapToDouble(Map.Entry::getValue).sum();
    }

    public int getItemCount() { return items.size(); }

    public void clear() { items.clear(); }
}
