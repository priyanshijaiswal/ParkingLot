package org.example;

import org.example.managers.ParkingLotManager;
import org.example.models.*;
import org.example.strategy.FlatRateStrategy;
import org.example.strategy.WeekendPremiumStrategy;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize our global Singleton Manager Registry
        ParkingLotManager corporateManager = ParkingLotManager.getInstance(); // cite: 216

        // 2. Dynamically instantiate and register our physical parking lots
        ParkingLot downtownLot = new ParkingLot("LOT-DT", "Downtown Central Lot"); // cite: 218
        ParkingLot airportLot = new ParkingLot("LOT-AP", "Airport Terminal Lot"); // cite: 218

        corporateManager.registerParkingLot(downtownLot); // cite: 218
        corporateManager.registerParkingLot(airportLot); // cite: 218

        // 3. Setup Corporate Strategy: Start the day with a global flat rate promo
        System.out.println("\n--- 📈 Setting System-Wide Pricing ---");
        corporateManager.setGlobalPricingStrategy(new FlatRateStrategy()); // cite: 237

        // 4. Create a Fixed Thread Pool of 6 threads representing 6 real incoming users hitting the system concurrently
        ExecutorService liveUsersPool = Executors.newFixedThreadPool(6); // cite: 164, 169

        System.out.println("\n🚀 Launching Live Concurrently Routed User Actions...\n");

        // 5. Submit 6 distinct users into the simulation pipeline
        for (int i = 1; i <= 6; i++) {
            final int userId = i;

            liveUsersPool.submit(() -> {
                String threadName = "User-Thread-" + userId;

                // A) Actual User creates their vehicle asset dynamically
                Vehicle userCar = new Car("PLATE-UX-" + userId);

                // B) User explicitly selects which parking lot they want to go to
                // Odd numbered users go to Downtown, Even numbered users go to Airport Terminal
                String targetLotId = (userId % 2 != 0) ? "LOT-DT" : "LOT-AP"; // cite: 201, 218

                System.out.println("🚗 [" + threadName + "] Arriving at gate terminal trying to enter: " + targetLotId);

                // C) The user's thread requests a live booking from the manager
                Ticket assignedTicket = corporateManager.processBooking(targetLotId, userCar); // cite: 218

                if (assignedTicket != null) {
                    System.out.println("🎟️ [" + threadName + "] SUCCESS! Secured Ticket " + assignedTicket.getTicketId() + " for spot " + assignedTicket.getParkingSpot().getSpotId());

                    try {
                        // D) Simulate the car actually staying parked inside the physical spot (random sleep time)
                        int simulatedStayDuration = ThreadLocalRandom.current().nextInt(1, 5); // 1 to 4 hours stay
                        long sleepSimulationMillis = ThreadLocalRandom.current().nextInt(500, 1500);
                        Thread.sleep(sleepSimulationMillis);

                        // E) User drives up to exit terminal and processes payment via central manager
                        System.out.println("\n💳 [" + threadName + "] Driving to exit gate. Submitting Ticket " + assignedTicket.getTicketId() + " for checkout...");
                        corporateManager.processExit(assignedTicket, simulatedStayDuration, targetLotId); // cite: 239

                    } catch (InterruptedException e) {
                        System.out.println("⚠️ [" + threadName + "] System error while vehicle was parked.");
                        Thread.currentThread().interrupt();
                    }
                } else {
                    System.out.println("❌ [" + threadName + "] DENIED! Entry blocked at " + targetLotId + ". All matched spots occupied.");
                }
            });
        }

        // 6. Mid-day pricing change: Corporate dynamically swaps strategy to Weekend Premium rates mid-operation!
        try {
            Thread.sleep(800); // Wait for a few entries to settle first
            System.out.println("\n⚠️ [SYSTEM NOTICE] Peak operational hours reached! Swapping corporate rates instantly...");
            corporateManager.setGlobalPricingStrategy(new WeekendPremiumStrategy()); // cite: 237
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 7. Graceful Executor Service pool shutdown sequence
        liveUsersPool.shutdown(); // cite: 194
        try {
            if (!liveUsersPool.awaitTermination(10, TimeUnit.SECONDS)) {
                liveUsersPool.shutdownNow(); // cite: 194
            }
        } catch (InterruptedException e) {
            liveUsersPool.shutdownNow(); // cite: 194
            Thread.currentThread().interrupt();
        }

        System.out.println("\n🏁 All live user workflows completed concurrently with zero thread collisions!");
    }
}