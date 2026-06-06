package org.example.managers;

import org.example.models.ParkingLot;
import org.example.models.Ticket;
import org.example.models.Vehicle;
import org.example.models.ProgressStatus;
import org.example.processors.PaymentProcessor;
import org.example.strategy.HourlyPricingStrategy;
import org.example.strategy.ParkingRateStrategy;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class ParkingLotManager {
    private static volatile ParkingLotManager instance;
    private final Map<String, ParkingLot> registry;

    // 🆕 Centralized Financial Controller
    private PaymentProcessor paymentProcessor;

    private ParkingLotManager() {
        this.registry = new ConcurrentHashMap<>();
        // Defaulting the entire corporate system to a standard Hourly Strategy
        this.paymentProcessor = new PaymentProcessor(new HourlyPricingStrategy());
    }

    public static ParkingLotManager getInstance() {
        if (instance == null) {
            synchronized (ParkingLotManager.class) {
                if (instance == null) {
                    instance = new ParkingLotManager();
                }
            }
        }
        return instance;
    }

    public void registerParkingLot(ParkingLot lot) {
        if (lot != null) {
            registry.put(lot.getLotId(), lot);
            System.out.println("🏢 Registered " + lot.getLocationName() + " (ID: " + lot.getLotId() + ") into corporate registry.");
        }
    }

    // Interchangeable global pricing configuration
    public void setGlobalPricingStrategy(ParkingRateStrategy strategy) {
        this.paymentProcessor.setRateStrategy(strategy);
        System.out.println("📈 Global corporate pricing strategy updated to: " + strategy.getClass().getSimpleName());
    }

    // 1. Entry Routing
    public Ticket processBooking(String lotId, Vehicle vehicle) {
        ParkingLot selectedLot = registry.get(lotId);
        if (selectedLot == null) {
            System.out.println("⚠️ Error: Selected Parking Lot ID [" + lotId + "] does not exist.");
            return null;
        }
        return selectedLot.parkVehicle(vehicle);
    }

    // 🆕 2. Centralized Exit & Payment Routing
    public boolean processExit(Ticket ticket, int hoursParked, String lotId) {
        if (ticket == null || ticket.getStatus() == ProgressStatus.COMPLETED) {
            System.out.println("⚠️ Invalid or already processed ticket.");
            return false;
        }

        ParkingLot selectedLot = registry.get(lotId);
        if (selectedLot == null) {
            System.out.println("⚠️ Error: Target physical lot tracking lost.");
            return false;
        }

        // A) Calculate fees using the manager's central Strategy pattern setup
        double finalFee = paymentProcessor.processPayment(hoursParked, ticket.getVehicle().getType());

        // B) Mutate the state of our unified ticket ledger
        ticket.markAsPaid(finalFee);
        ticket.completeTransaction();

        // C) Delegate down to the specific physical lot instance to free up its localized floor asset
        selectedLot.unparkVehicle(ticket);

        System.out.println("💳 Central Billing Complete. Ticket " + ticket.getTicketId() + " status: " + ticket.getStatus());
        return true;
    }
}