# Exercise 7 – Financial Forecasting

## Problem Statement
Implement financial forecasting algorithms using arrays and recursion:
1. **Compound Growth Projection** – project future investment value
2. **Simple Moving Average** – smooth historical price data to identify trends

## Algorithms

### Compound Growth (Recursive)
$$FV = PV \times (1 + r)^n$$
Implemented recursively (reduces `years` by 1 each call) and iteratively.

### Simple Moving Average (SMA)
For a window of size `w`, the SMA at index `i` is:
$$SMA_i = \frac{1}{w} \sum_{j=i}^{i+w-1} price_j$$

## Time Complexity

| Function | Time | Space |
|---|---|---|
| `compoundGrowthRecursive` | O(n) | O(n) stack |
| `compoundGrowthIterative` | O(n) | O(1) |
| `simpleMovingAverage` | O(n × w) | O(n) |

## How to Run
```bash
mvn compile exec:java -Dexec.mainClass="com.cognizant.dn5.forecast.ForecastingDemo"
```

## How to Test
```bash
mvn test -Dtest=FinancialForecasterTest
```
