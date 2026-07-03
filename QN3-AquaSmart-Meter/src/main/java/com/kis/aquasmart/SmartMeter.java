package com.kis.aquasmart;

/**
 * SmartMeter.java
 * Represents a prepaid smart water meter that manages credit and valve operations.
 * 
 * @author Kalangala Infrastructure Services Ltd
 * @version 1.0
 * @since 2026
 */
public class SmartMeter {
    
    // Private fields for encapsulation
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;
    private static final double COST_PER_LITRE = 50.0; // UGX 50 per litre
    
    /**
     * Constructor that initializes a SmartMeter with given ID and credit
     * 
     * @param meterId Unique identifier for the meter
     * @param openingBalance Initial credit balance in UGX
     */
    public SmartMeter(String meterId, double openingBalance) {
        this.meterId = meterId;
        this.creditBalance = openingBalance;
        this.valveOpen = true; // Valve opens on installation
    }
    
    /**
     * Loads credit token into the meter
     * 
     * @param amount Amount of credit to add in UGX
     * @return New credit balance after loading
     * @throws IllegalArgumentException if amount is not positive
     */
    public double loadToken(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Token amount must be positive");
        }
        
        // Add credit
        this.creditBalance += amount;
        
        // Re-open valve if it was closed
        if (!this.valveOpen) {
            this.valveOpen = true;
        }
        
        return this.creditBalance;
    }
    
    /**
     * Records water consumption and deducts credit
     * 
     * @param litres Amount of water consumed in litres
     * @return true if water was dispensed, false if insufficient credit
     * @throws IllegalArgumentException if litres is not positive
     */
    public boolean recordConsumption(double litres) {
        if (litres <= 0) {
            throw new IllegalArgumentException("Litres must be positive");
        }
        
        // Check if valve is closed
        if (!this.valveOpen) {
            return false;
        }
        
        // Calculate cost
        double cost = litres * COST_PER_LITRE;
        
        // Check if user has sufficient credit
        if (this.creditBalance < cost) {
            // Close valve and set balance to 0
            this.valveOpen = false;
            this.creditBalance = 0.0;
            return false; // Water not dispensed
        }
        
        // Deduct cost and dispense water
        this.creditBalance -= cost;
        
        // If balance is now zero, close valve
        if (this.creditBalance == 0.0) {
            this.valveOpen = false;
        }
        
        return true; // Water dispensed successfully
    }
    
    // Getters for monitoring (read-only access)
    public String getMeterId() {
        return meterId;
    }
    
    public double getCreditBalance() {
        return creditBalance;
    }
    
    public boolean isValveOpen() {
        return valveOpen;
    }
    
    @Override
    public String toString() {
        return String.format("SmartMeter[ID: %s, Balance: UGX %.2f, Valve: %s]",
                           meterId, creditBalance, valveOpen ? "OPEN" : "CLOSED");
    }
}