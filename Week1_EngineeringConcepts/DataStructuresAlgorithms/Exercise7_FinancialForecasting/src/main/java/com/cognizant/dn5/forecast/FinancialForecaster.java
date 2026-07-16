package com.cognizant.dn5.forecast;

public class FinancialForecaster {

    
    public double compoundGrowthRecursive(double presentValue, double annualRate, int years) {
        if (years == 0) return presentValue;                     
        // Tail-recursive decomposition
        return compoundGrowthRecursive(presentValue * (1 + annualRate), annualRate, years - 1);
    }

    
    public double compoundGrowthIterative(double presentValue, double annualRate, int years) {
        double value = presentValue;
        for (int i = 0; i < years; i++) {
            value *= (1 + annualRate);
        }
        return value;
    }

    
    public double[] simpleMovingAverage(double[] prices, int window) {
        if (window <= 0 || window > prices.length) {
            throw new IllegalArgumentException("Window must be between 1 and prices.length");
        }
        int resultLen = prices.length - window + 1;
        double[] averages = new double[resultLen];

        for (int i = 0; i < resultLen; i++) {
            double sum = 0;
            for (int j = i; j < i + window; j++) {   
                sum += prices[j];
            }
            averages[i] = sum / window;
        }
        return averages;
    }

    
    public double[] projectValues(double presentValue, double annualRate, int periods) {
        double[] projection = new double[periods + 1];
        projection[0] = presentValue;
        for (int i = 1; i <= periods; i++) {
            projection[i] = projection[i - 1] * (1 + annualRate);
        }
        return projection;
    }
}
