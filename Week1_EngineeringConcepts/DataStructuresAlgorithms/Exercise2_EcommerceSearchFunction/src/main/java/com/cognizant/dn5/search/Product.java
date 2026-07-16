package com.cognizant.dn5.search;

public record Product(int id, String name, double price, String category) implements Comparable<Product> {
    @Override
    public int compareTo(Product other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return String.format("Product{id=%d, name='%s', price=%.2f, category='%s'}",
                id, name, price, category);
    }
}
