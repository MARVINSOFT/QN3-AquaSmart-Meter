package com.kis.aquasmart;

import java.time.LocalDateTime;
import java.time.Duration;

/**
 * ConsumptionEvent.java
 * Logs water usage details including timestamps, flow rates, and consumption patterns.
 * 
 * @author Kalangala Infrastructure Services Ltd
 * @version 1.0
 * @since 2026
 */
public class ConsumptionEvent {
    
    private String eventId;
    private String meterId;
    private double litresConsumed;
    private double costIncurred;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double flowRate; // litres per hour
    private String status; // COMPLETED, INTERRUPTED, SUSPECTED_LEAK
    
    /**
     * Constructor for ConsumptionEvent
     * 
     * @param meterId The meter that recorded consumption
     * @param litresConsumed Amount of water consumed in litres
     * @param costIncurred Cost in UGX
     * @param startTime When consumption started
     * @param endTime When consumption ended
     */
    public ConsumptionEvent(String meterId, double litresConsumed, double costIncurred, 
                           LocalDateTime startTime, LocalDateTime endTime) {
        this.eventId = generateEventId();
        this.meterId = meterId;
        this.litresConsumed = litresConsumed;
        this.costIncurred = costIncurred;
        this.startTime = startTime;
        this.endTime = endTime;
        this.flowRate = calculateFlowRate();
        this.status = "COMPLETED";
    }
    
    /**
     * Generates a unique event ID
     * 
     * @return Unique event identifier
     */
    private String generateEventId() {
        return "EVT-" + System.currentTimeMillis() + "-" + 
               String.format("%04d", (int)(Math.random() * 10000));
    }
    
    /**
     * Calculates the flow rate in litres per hour
     * 
     * @return Flow rate in L/hour
     */
    private double calculateFlowRate() {
        if (startTime == null || endTime == null || startTime.equals(endTime)) {
            return 0.0;
        }
        long hours = Duration.between(startTime, endTime).toHours();
        if (hours == 0) {
            hours = 1; // Minimum 1 hour for calculation
        }
        return litresConsumed / hours;
    }
    
    /**
     * Checks if consumption pattern suggests a leak
     * 
     * @return true if flow rate exceeds normal threshold
     */
    public boolean isSuspectedLeak() {
        // If flow rate exceeds 50 litres per hour, flag as suspected leak
        return flowRate > 50.0;
    }
    
    // Getters
    public String getEventId() { return eventId; }
    public String getMeterId() { return meterId; }
    public double getLitresConsumed() { return litresConsumed; }
    public double getCostIncurred() { return costIncurred; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public double getFlowRate() { return flowRate; }
    public String getStatus() { return status; }
    
    /**
     * Updates event status
     */
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return String.format("ConsumptionEvent[ID: %s, Meter: %s, Litres: %.2f, Cost: UGX %.2f, FlowRate: %.2f L/hr, Status: %s]",
                           eventId, meterId, litresConsumed, costIncurred, flowRate, status);
    }
}