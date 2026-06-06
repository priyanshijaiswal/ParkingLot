package org.example.models;

import java.time.LocalDateTime;

public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;

    // Mutable transaction state fields
    private LocalDateTime exitTime;
    private double amountCharged;
    private ProgressStatus status;

    public Ticket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now(); // Captures real system time upon creation
        this.status = ProgressStatus.ACTIVE;  // Ticket starts as active/unpaid
    }

    // Core state-changing methods
    public void markAsPaid(double amount) {
        this.amountCharged = amount;
        this.status = ProgressStatus.PAID;
    }

    public void completeTransaction() {
        this.exitTime = LocalDateTime.now();
        this.status = ProgressStatus.COMPLETED;
    }

    // Getters
    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getParkingSpot() { return parkingSpot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getAmountCharged() { return amountCharged; }
    public ProgressStatus getStatus() { return status; }
}