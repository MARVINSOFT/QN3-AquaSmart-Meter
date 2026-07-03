package com.kis.aquasmart;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Token.java
 * Generates and validates unique water credit tokens for the AquaSmart system.
 * 
 * @author Kalangala Infrastructure Services Ltd
 * @version 1.0
 * @since 2026
 */
public class Token {
    
    private String tokenId;
    private double amount;
    private LocalDateTime issueDate;
    private LocalDateTime expiryDate;
    private boolean isUsed;
    private String meterId;
    private String transactionReference;
    
    /**
     * Constructor for creating a new token
     * 
     * @param amount Token value in UGX
     * @param meterId The meter this token is for
     * @param transactionReference Mobile money transaction reference
     */
    public Token(double amount, String meterId, String transactionReference) {
        this.tokenId = generateTokenId();
        this.amount = amount;
        this.issueDate = LocalDateTime.now();
        this.expiryDate = issueDate.plusDays(30); // Token expires after 30 days
        this.isUsed = false;
        this.meterId = meterId;
        this.transactionReference = transactionReference;
    }
    
    /**
     * Generates a unique token ID
     * 
     * @return Unique token identifier
     */
    private String generateTokenId() {
        return "AQUA-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    /**
     * Validates if token is still valid (not expired and not used)
     * 
     * @return true if token is valid
     */
    public boolean isValid() {
        return !isUsed && LocalDateTime.now().isBefore(expiryDate);
    }
    
    /**
     * Marks token as used
     */
    public void markAsUsed() {
        this.isUsed = true;
    }
    
    // Getters
    public String getTokenId() { return tokenId; }
    public double getAmount() { return amount; }
    public LocalDateTime getIssueDate() { return issueDate; }
    public LocalDateTime getExpiryDate() { return expiryDate; }
    public boolean isUsed() { return isUsed; }
    public String getMeterId() { return meterId; }
    public String getTransactionReference() { return transactionReference; }
    
    @Override
    public String toString() {
        return String.format("Token[ID: %s, Amount: UGX %.2f, Valid: %s, Used: %s]",
                           tokenId, amount, isValid(), isUsed);
    }
}