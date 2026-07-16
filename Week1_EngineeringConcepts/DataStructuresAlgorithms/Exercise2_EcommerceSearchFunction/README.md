# Exercise 2 – E-Commerce Search Function

## Problem Statement
Implement efficient search over a product catalog. Two approaches:
1. **Linear Search** – for small/unsorted catalogs, searching by name
2. **Binary Search** – for sorted catalogs, searching by product ID

## Time Complexity Analysis

| Algorithm | Best Case | Average Case | Worst Case | Space |
|---|---|---|---|---|
| Linear Search | O(1) | O(n) | O(n) | O(1) |
| Binary Search (iterative) | O(1) | O(log n) | O(log n) | O(1) |
| Binary Search (recursive) | O(1) | O(log n) | O(log n) | O(log n) |

For a catalog of 1,000,000 products, binary search takes at most ~20 comparisons vs 1,000,000 for linear search.

## How to Run
```bash
mvn compile exec:java -Dexec.mainClass="com.cognizant.dn5.search.SearchDemo"
```

## How to Test
```bash
mvn test -Dtest=ProductSearchServiceTest
```
