package com.cognizant.dn5.forecast;

import java.util.Arrays;

public class ForecastingDemo {
    public static void main(String[] args) {
        FinancialForecaster forecaster = new FinancialForecaster();

        System.out.println("=== Financial Forecasting Demo ===");

        // Compound Growth
        double pv = 100_000.0;
        double rate = 0.08; // 8% annual
        int years = 10;

        double fvRecursive  = forecaster.compoundGrowthRecursive(pv, rate, years);
        double fvIterative  = forecaster.compoundGrowthIterative(pv, rate, years);

        System.out.printf("%nPrincipal: %.2f | Rate: %.0f%% | Years: %d%n", pv, rate * 100, years);
        System.out.printf("Future Value (recursive): %.2f%n", fvRecursive);
        System.out.printf("Future Value (iterative): %.2f%n", fvIterative);

        // Moving Average
        double[] historicalPrices = {100, 102, 101, 105, 110, 108, 112, 115, 113, 118};
        int window = 3;
        double[] sma = forecaster.simpleMovingAverage(historicalPrices, window);

        System.out.printf("%n%d-period Simple Moving Average of stock prices:%n", window);
        System.out.println("Prices: " + Arrays.toString(historicalPrices));
        System.out.println("SMA:    " + Arrays.toString(sma));

        // Projection chart
        System.out.println("\n=== 5-Year Value Projection (8% annual growth) ===");
        double[] projection = forecaster.projectValues(50_000.0, 0.08, 5);
        for (int i = 0; i < projection.length; i++) {
            System.out.printf("Year %d: %.2f%n", i, projection[i]);
        }
    }
}
