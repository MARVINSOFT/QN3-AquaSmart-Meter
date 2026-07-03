package com.kis.aquasmart;

import java.util.ArrayList;
import java.util.List;

/**
 * LeakDetector.java
 * Monitors consumption patterns and flags abnormal continuous flow for leak detection.
 * 
 * @author Kalangala Infrastructure Services Ltd
 * @version 1.0
 * @since 2026
 */
public class LeakDetector {
    
    private List<ConsumptionEvent> consumptionHistory;
    private double alertThreshold; // Litres per hour threshold for leak detection
    private int consecutiveAlertCount; // Number of alerts before flagging as leak
    
    /**
     * Constructor for LeakDetector
     */
    public LeakDetector() {
        this.consumptionHistory = new ArrayList<>();
        this.alertThreshold = 50.0; // Default: 50 litres per hour
        this.consecutiveAlertCount = 3; // Need 3 consecutive alerts to confirm leak
    }
    
    /**
     * Constructor with custom parameters
     * 
     * @param alertThreshold Threshold for flow rate alert
     * @param consecutiveAlertCount Number of consecutive alerts needed to confirm leak
     */
    public LeakDetector(double alertThreshold, int consecutiveAlertCount) {
        this.consumptionHistory = new ArrayList<>();
        this.alertThreshold = alertThreshold;
        this.consecutiveAlertCount = consecutiveAlertCount;
    }
    
    /**
     * Monitors a new consumption event
     * 
     * @param event The consumption event to monitor
     * @return true if a leak is suspected
     */
    public boolean monitorConsumption(ConsumptionEvent event) {
        consumptionHistory.add(event);
        
        if (event.isSuspectedLeak()) {
            // Check for pattern of consecutive alerts
            return checkForLeakPattern();
        }
        
        return false;
    }
    
    /**
     * Checks for leak pattern in consumption history
     * 
     * @return true if leak pattern detected
     */
    private boolean checkForLeakPattern() {
        if (consumptionHistory.size() < consecutiveAlertCount) {
            return false;
        }
        
        int alertCount = 0;
        int startIndex = consumptionHistory.size() - consecutiveAlertCount;
        
        // Check the most recent events for alerts
        for (int i = startIndex; i < consumptionHistory.size(); i++) {
            ConsumptionEvent event = consumptionHistory.get(i);
            if (event.isSuspectedLeak()) {
                alertCount++;
            }
        }
        
        return alertCount >= consecutiveAlertCount;
    }
    
    /**
     * Gets all suspected leaks
     * 
     * @return List of suspected leak events
     */
    public List<ConsumptionEvent> getSuspectedLeaks() {
        List<ConsumptionEvent> suspectedLeaks = new ArrayList<>();
        for (ConsumptionEvent event : consumptionHistory) {
            if (event.isSuspectedLeak()) {
                suspectedLeaks.add(event);
            }
        }
        return suspectedLeaks;
    }
    
    /**
     * Generates a leak report for a specific meter
     * 
     * @param meterId The meter to generate report for
     * @return String report of suspected leaks
     */
    public String generateLeakReport(String meterId) {
        StringBuilder report = new StringBuilder();
        report.append("=== LEAK DETECTION REPORT ===\n");
        report.append("Meter ID: ").append(meterId).append("\n");
        report.append("Alert Threshold: ").append(alertThreshold).append(" L/hr\n");
        report.append("Consecutive Alerts Required: ").append(consecutiveAlertCount).append("\n\n");
        
        List<ConsumptionEvent> leaks = getSuspectedLeaks();
        if (leaks.isEmpty()) {
            report.append("No suspected leaks detected.\n");
        } else {
            report.append("Suspected Leaks Found:\n");
            for (ConsumptionEvent event : leaks) {
                if (event.getMeterId().equals(meterId)) {
                    report.append("  - ").append(event).append("\n");
                }
            }
        }
        
        return report.toString();
    }
    
    // Getters
    public List<ConsumptionEvent> getConsumptionHistory() { return consumptionHistory; }
    public double getAlertThreshold() { return alertThreshold; }
    public int getConsecutiveAlertCount() { return consecutiveAlertCount; }
    
    @Override
    public String toString() {
        return String.format("LeakDetector[Threshold: %.2f L/hr, ConsecutiveAlerts: %d, EventsLogged: %d]",
                           alertThreshold, consecutiveAlertCount, consumptionHistory.size());
    }
}