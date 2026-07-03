package com.kis.aquasmart;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * SmartMeterTest.java
 * JUnit test class for SmartMeter with comprehensive test coverage.
 * 
 * @author Kalangala Infrastructure Services Ltd
 * @version 1.0
 * @since 2026
 */
public class SmartMeterTest {
    
    private SmartMeter meter;
    private static final double DELTA = 0.001; // Tolerance for double comparisons
    
    @BeforeEach
    void setUp() {
        // Initialize meter with ID and credit before each test
        meter = new SmartMeter("KIS-2026-001", 500.0);
    }
    
    /**
     * Test 1: Verify that loading a token re-opens a closed valve
     */
    @Test
    @DisplayName("Loading a token should re-open a closed valve")
    void testLoadTokenReopensClosedValve() {
        // Arrange - Consume all credit to close valve
        meter.recordConsumption(10.0); // Uses 10 * 50 = 500 UGX
        
        // Verify valve is closed
        assertFalse(meter.isValveOpen(), "Valve should be closed after credit exhausted");
        assertEquals(0.0, meter.getCreditBalance(), DELTA, "Balance should be zero");
        
        // Act - Load new token
        double newBalance = meter.loadToken(1000.0);
        
        // Assert - Valve should be open again
        assertTrue(meter.isValveOpen(), "Valve should reopen after loading token");
        assertEquals(1000.0, newBalance, DELTA, "Balance should be updated correctly");
        assertEquals(1000.0, meter.getCreditBalance(), DELTA, "Balance getter should return correct value");
    }
    
    /**
     * Test 2: Verify that consumption beyond available credit closes the valve
     */
    @Test
    @DisplayName("Consumption beyond available credit should close the valve")
    void testConsumptionBeyondCreditClosesValve() {
        // Arrange - Meter has 500 UGX (10 litres capacity)
        assertEquals(500.0, meter.getCreditBalance(), DELTA);
        assertTrue(meter.isValveOpen());
        
        // Act - Try to consume more than available credit (15 litres would cost 750 UGX)
        boolean waterDispensed = meter.recordConsumption(15.0);
        
        // Assert - Water should not be dispensed and valve should close
        assertFalse(waterDispensed, "Water should not be dispensed due to insufficient credit");
        assertFalse(meter.isValveOpen(), "Valve should be closed when credit insufficient");
        assertEquals(0.0, meter.getCreditBalance(), DELTA, "Balance should be zero");
    }
    
    /**
     * Test 3: Verify normal consumption works correctly
     */
    @Test
    @DisplayName("Normal consumption should work correctly with sufficient credit")
    void testNormalConsumption() {
        // Act - Consume 5 litres (cost 250 UGX)
        boolean waterDispensed = meter.recordConsumption(5.0);
        
        // Assert
        assertTrue(waterDispensed, "Water should be dispensed with sufficient credit");
        assertEquals(250.0, meter.getCreditBalance(), DELTA, "Balance should be 250 UGX");
        assertTrue(meter.isValveOpen(), "Valve should remain open with remaining credit");
    }
    
    /**
     * Test 4: Verify multiple consumptions work correctly
     */
    @Test
    @DisplayName("Multiple consumptions should work correctly")
    void testMultipleConsumptions() {
        // Act - Two consumptions
        boolean firstDispense = meter.recordConsumption(3.0); // Cost: 150 UGX
        boolean secondDispense = meter.recordConsumption(4.0); // Cost: 200 UGX
        
        // Assert
        assertTrue(firstDispense, "First consumption should succeed");
        assertTrue(secondDispense, "Second consumption should succeed");
        assertEquals(150.0, meter.getCreditBalance(), DELTA, "Balance should be 150 UGX");
        assertTrue(meter.isValveOpen(), "Valve should remain open");
    }
    
    /**
     * Test 5: Verify exact credit exhaustion closes valve
     */
    @Test
    @DisplayName("Exact credit exhaustion should close valve")
    void testExactCreditExhaustion() {
        // Act - Consume exactly 10 litres (cost: 500 UGX)
        boolean waterDispensed = meter.recordConsumption(10.0);
        
        // Assert
        assertTrue(waterDispensed, "Water should be dispensed for exact credit");
        assertEquals(0.0, meter.getCreditBalance(), DELTA, "Balance should be exactly zero");
        assertFalse(meter.isValveOpen(), "Valve should close when credit reaches zero");
    }
    
    /**
     * Test 6: Verify constructor works correctly
     */
    @Test
    @DisplayName("Constructor should properly initialize meter")
    void testConstructor() {
        SmartMeter newMeter = new SmartMeter("KIS-2026-002", 1000.0);
        
        assertEquals("KIS-2026-002", newMeter.getMeterId(), "Meter ID should match");
        assertEquals(1000.0, newMeter.getCreditBalance(), DELTA, "Balance should match");
        assertTrue(newMeter.isValveOpen(), "Valve should be open initially");
    }
    
    /**
     * Test 7: Verify consumption with zero or negative values throws exception
     */
    @Test
    @DisplayName("Consumption with invalid litres should throw exception")
    void testInvalidConsumption() {
        assertThrows(IllegalArgumentException.class, () -> {
            meter.recordConsumption(0);
        }, "Zero litres should throw exception");
        
        assertThrows(IllegalArgumentException.class, () -> {
            meter.recordConsumption(-5.0);
        }, "Negative litres should throw exception");
    }
    
    /**
     * Test 8: Verify loading token with invalid amount throws exception
     */
    @Test
    @DisplayName("Loading token with invalid amount should throw exception")
    void testInvalidTokenLoad() {
        assertThrows(IllegalArgumentException.class, () -> {
            meter.loadToken(0);
        }, "Zero amount should throw exception");
        
        assertThrows(IllegalArgumentException.class, () -> {
            meter.loadToken(-100.0);
        }, "Negative amount should throw exception");
    }
    
    /**
     * Test 9: Verify valve remains closed after multiple failed attempts
     */
    @Test
    @DisplayName("Valve should remain closed after multiple failed attempts")
    void testMultipleFailedAttempts() {
        // First attempt - Should close valve
        meter.recordConsumption(15.0);
        assertFalse(meter.isValveOpen());
        
        // Second attempt - Should remain closed
        boolean secondAttempt = meter.recordConsumption(5.0);
        assertFalse(secondAttempt, "Second attempt should fail");
        assertFalse(meter.isValveOpen(), "Valve should remain closed");
        assertEquals(0.0, meter.getCreditBalance(), DELTA, "Balance should stay at zero");
    }
    
    /**
     * Test 10: Verify toString method works correctly
     */
    @Test
    @DisplayName("toString should return proper format")
    void testToString() {
        String expected = "SmartMeter[ID: KIS-2026-001, Balance: UGX 500.00, Valve: OPEN]";
        assertEquals(expected, meter.toString(), "toString should match expected format");
        
        // After consumption
        meter.recordConsumption(10.0);
        expected = "SmartMeter[ID: KIS-2026-001, Balance: UGX 0.00, Valve: CLOSED]";
        assertEquals(expected, meter.toString(), "toString should reflect updated state");
    }
}