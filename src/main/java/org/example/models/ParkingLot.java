package org.example.models;

import org.example.factory.ParkingLotFactory;
import org.example.processors.PaymentProcessor;
import org.example.strategy.HourlyPricingStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ParkingLot {
    // 1. The single, private static instance of the class
    private final String lotId;
    private final String locationName;

    // 2. A collection to hold the single source of truth for spots
    private final List<ParkingFloor> floors;


    // 3. A PRIVATE constructor so no one can type "new ParkingLot()" outside this class
    public ParkingLot(String lotId, String locationName) {
        this.lotId = lotId;
        this.locationName = locationName;
        this.floors = new ArrayList<>();
        initializeLot();

        // Initialize spots here...
    }

    private void initializeLot() {
        // Create Floor 1
        ParkingFloor floor1 = new ParkingFloor("Floor-1");
        floor1.addParkingSpot(ParkingLotFactory.createSpot(VehicleType.CAR, "1A"));
        floor1.addParkingSpot(ParkingLotFactory.createSpot(VehicleType.BIKE, "1B"));

        // Create Floor 2
        ParkingFloor floor2 = new ParkingFloor("Floor-2");
        floor2.addParkingSpot(ParkingLotFactory.createSpot(VehicleType.CAR, "2A"));
        floor2.addParkingSpot(ParkingLotFactory.createSpot(VehicleType.TRUCK, "2B"));

        floors.add(floor1);
        floors.add(floor2);
    }

    // 4. The global access point to get the one and only instance


    // High performance: Concurrently searches across floors using fine-grained locking
    public Ticket parkVehicle(Vehicle vehicle) {
        // Find a spot and park...
        for (ParkingFloor floor : floors) {
            Optional<ParkingSpot> reservedSpot = floor.findAndReserveSpot(vehicle.getType());

            if (reservedSpot.isPresent()) {
                ParkingSpot spot = reservedSpot.get();
                spot.assignVehicle(vehicle); // Attach vehicle to the pre-reserved spot

                String generatedTicketId = "TCK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                System.out.println("Generated ticket is " + generatedTicketId);
                return new Ticket(generatedTicketId, vehicle, spot);
            }
        }
        System.out.println("❌ Parking failed: No available spots for " + vehicle.getType());
        return null;
    }

    public boolean unparkVehicle(Ticket ticket) {
        if (ticket == null || ticket.getStatus() == ProgressStatus.COMPLETED) {
            System.out.println("⚠️ Invalid Ticket.");
            return false;
        }

//        ParkingSpot spot = ticket.getParkingSpot();
//        Vehicle vehicle = ticket.getVehicle();
//
//        double finalFee = paymentProcessor.processPayment(hoursParked, vehicle.getType());
//        ticket.markAsPaid(finalFee);
        ticket.completeTransaction();
//
//        // Release via the floor's synchronized lock execution
//        //floor.releaseSpot(spot);
//        spot.removeVehicle();
        ParkingSpot spot = ticket.getParkingSpot();

        // Find the correct floor via matching the floor ID prefix or scanning your floor registry
        for (ParkingFloor floor : floors) {
            // Releasing the lock and spot strictly at the level asset bounds
            floor.releaseSpot(spot);
        }
        spot.removeVehicle();

        return true;
    }

    public String getLotId() {
        return lotId;
    }

    public String getLocationName() {
        return locationName;
    }
}
