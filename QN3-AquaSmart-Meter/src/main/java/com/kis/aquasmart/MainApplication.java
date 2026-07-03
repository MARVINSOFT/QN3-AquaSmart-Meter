package com.kis.aquasmart;

import java.time.LocalDateTime;

/**
 * MainApplication.java
 * Demo application to test and demonstrate the AquaSmart system.
 * 
 * @author Kalangala Infrastructure Services Ltd
 * @version 1.0
 * @since 2026
 */
public class MainApplication {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    AQUASMART SYSTEM DEMO");
        System.out.println("    Kalangala Infrastructure Services");
        System.out.println("========================================\n");
        
        // 1. Create Smart Meter
        System.out.println("1. Creating Smart Meter...");
        SmartMeter meter = new SmartMeter("KIS-2026-001", 500.0);
        System.out.println("   " + meter);
        System.out.println();
        
        // 2. Normal Consumption
        System.out.println("2. Normal Consumption Test...");
        System.out.println("   Consuming 5 litres (Cost: UGX 250.00)");
        boolean dispensed = meter.recordConsumption(5.0);
        System.out.println("   Water dispensed: " + dispensed);
        System.out.println("   " + meter);
        System.out.println();
        
        // 3. Multiple Consumption
        System.out.println("3. Multiple Consumption Test...");
        System.out.println("   Consuming 3 litres (Cost: UGX 150.00)");
        dispensed = meter.recordConsumption(3.0);
        System.out.println("   Water dispensed: " + dispensed);
        System.out.println("   " + meter);
        System.out.println();
        
        // 4. Exhaust Credit
        System.out.println("4. Exhausting Credit Test...");
        System.out.println("   Consuming 2 litres (Cost: UGX 100.00)");
        dispensed = meter.recordConsumption(2.0);
        System.out.println("   Water dispensed: " + dispensed);
        System.out.println("   " + meter);
        System.out.println();
        
        // 5. Attempt Over-Consumption
        System.out.println("5. Over-Consumption Test...");
        System.out.println("   Attempting to consume 3 litres (Cost: UGX 150.00)");
        dispensed = meter.recordConsumption(3.0);
        System.out.println("   Water dispensed: " + dispensed);
        System.out.println("   " + meter);
        System.out.println();
        
        // 6. Load Token
        System.out.println("6. Loading Token Test...");
        System.out.println("   Loading UGX 1000.00 token");
        double newBalance = meter.loadToken(1000.0);
        System.out.println("   New Balance: UGX " + String.format("%.2f", newBalance));
        System.out.println("   " + meter);
        System.out.println();
        
        // 7. Create Customer
        System.out.println("7. Creating Customer...");
        Customer customer = new Customer("CUST-001", "John Doe", "+256-700-123-456", "0712345678");
        customer.assignMeter(meter);
        System.out.println("   " + customer);
        System.out.println("   Assigned Meter: " + customer.getAssignedMeter().getMeterId());
        System.out.println();
        
        // 8. Create Token
        System.out.println("8. Creating Token...");
        Token token = new Token(500.0, meter.getMeterId(), "MM-2026-12345");
        System.out.println("   " + token);
        System.out.println("   Token Valid: " + token.isValid());
        System.out.println();
        
        // 9. Create Consumption Event
        System.out.println("9. Creating Consumption Event...");
        ConsumptionEvent event = new ConsumptionEvent(
            meter.getMeterId(),
            10.0,
            500.0,
            LocalDateTime.now().minusHours(2),
            LocalDateTime.now()
        );
        System.out.println("   " + event);
        System.out.println("   Suspected Leak: " + event.isSuspectedLeak());
        System.out.println();
        
        // 10. Leak Detection
        System.out.println("10. Leak Detection Test...");
        LeakDetector leakDetector = new LeakDetector();
        boolean leakSuspected = leakDetector.monitorConsumption(event);
        System.out.println("   Leak Suspected: " + leakSuspected);
        System.out.println("   " + leakDetector);
        System.out.println();
        
        System.out.println("   " + leakDetector.generateLeakReport(meter.getMeterId()));
        
        System.out.println("========================================");
        System.out.println("    SYSTEM DEMO COMPLETED SUCCESSFULLY");
        System.out.println("========================================");
    }
}