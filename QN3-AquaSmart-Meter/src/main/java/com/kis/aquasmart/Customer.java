package com.kis.aquasmart;

/**
 * Customer.java
 * Represents a customer who purchases water tokens and manages account information.
 * 
 * @author Kalangala Infrastructure Services Ltd
 * @version 1.0
 * @since 2026
 */
public class Customer {
    
    private String customerId;
    private String name;
    private String phoneNumber;
    private String mobileMoneyAccount;
    private SmartMeter assignedMeter;
    
    /**
     * Constructor for Customer
     * 
     * @param customerId Unique customer identifier
     * @param name Customer's full name
     * @param phoneNumber Contact phone number
     * @param mobileMoneyAccount Mobile money account for transactions
     */
    public Customer(String customerId, String name, String phoneNumber, String mobileMoneyAccount) {
        this.customerId = customerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.mobileMoneyAccount = mobileMoneyAccount;
    }
    
    /**
     * Assigns a smart meter to this customer
     * 
     * @param meter The SmartMeter to assign
     */
    public void assignMeter(SmartMeter meter) {
        this.assignedMeter = meter;
    }
    
    /**
     * Purchases a token and loads it to the meter
     * 
     * @param amount Amount to purchase in UGX
     * @return New balance after loading
     */
    public double purchaseToken(double amount) {
        if (assignedMeter == null) {
            throw new IllegalStateException("No meter assigned to customer");
        }
        return assignedMeter.loadToken(amount);
    }
    
    // Getters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getMobileMoneyAccount() { return mobileMoneyAccount; }
    public SmartMeter getAssignedMeter() { return assignedMeter; }
    
    @Override
    public String toString() {
        return String.format("Customer[ID: %s, Name: %s, Phone: %s]",
                           customerId, name, phoneNumber);
    }
}