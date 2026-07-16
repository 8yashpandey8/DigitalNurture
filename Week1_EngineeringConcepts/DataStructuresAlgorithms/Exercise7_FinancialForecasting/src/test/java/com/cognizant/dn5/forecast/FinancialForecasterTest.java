package com.cognizant.dn5.forecast;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FinancialForecasterTest {

    private FinancialForecaster forecaster;
    private static final double DELTA = 0.01;

    @BeforeEach
    void setUp() {
        forecaster = new FinancialForecaster();
    }

    @Test
    void compoundGrowth_baseCase_returnsOriginalValue() {
        assertEquals(1000.0, forecaster.compoundGrowthRecursive(1000.0, 0.1, 0), DELTA);
    }

    @Test
    void compoundGrowthRecursive_matchesFormula() {
        // 1000 * (1.1)^3 = 1331
        double expected = 1000.0 * Math.pow(1.1, 3);
        assertEquals(expected, forecaster.compoundGrowthRecursive(1000.0, 0.1, 3), DELTA);
    }

    @Test
    void compoundGrowthIterative_matchesRecursive() {
        double recursive = forecaster.compoundGrowthRecursive(50000, 0.08, 10);
        double iterative = forecaster.compoundGrowthIterative(50000, 0.08, 10);
        assertEquals(recursive, iterative, DELTA);
    }

    @Test
    void simpleMovingAverage_correctValues() {
        double[] prices = {100, 102, 104, 106, 108};
        double[] sma = forecaster.simpleMovingAverage(prices, 3);
        assertEquals(3, sma.length);
        assertEquals(102.0, sma[0], DELTA); // (100+102+104)/3
        assertEquals(104.0, sma[1], DELTA); // (102+104+106)/3
        assertEquals(106.0, sma[2], DELTA); // (104+106+108)/3
    }

    @Test
    void simpleMovingAverage_throwsForInvalidWindow() {
        assertThrows(IllegalArgumentException.class,
            () -> forecaster.simpleMovingAverage(new double[]{1, 2, 3}, 0));
        assertThrows(IllegalArgumentException.class,
            () -> forecaster.simpleMovingAverage(new double[]{1, 2, 3}, 10));
    }

    @Test
    void projectValues_hasCorrectLength() {
        double[] projection = forecaster.projectValues(10000, 0.05, 5);
        assertEquals(6, projection.length); // 0 to 5 inclusive
    }

    @Test
    void projectValues_firstValueIsPresentValue() {
        double[] projection = forecaster.projectValues(10000, 0.05, 5);
        assertEquals(10000.0, projection[0], DELTA);
    }
}
