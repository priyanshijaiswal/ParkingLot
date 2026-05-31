package org.example.models;

import org.example.factory.ParkingLotFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ParkingLot {
    // 1. The single, private static instance of the class
    private static volatile ParkingLot instance;

    // 2. A collection to hold the single source of truth for spots
    private List<ParkingSpot> spots;

    // 3. A PRIVATE constructor so no one can type "new ParkingLot()" outside this class
    private ParkingLot() {
        this.spots = new ArrayList<>();
        ParkingSpot p1= ParkingLotFactory.createSpot(VehicleType.CAR,"1");
        ParkingSpot p2= ParkingLotFactory.createSpot(VehicleType.BIKE,"2");
        ParkingSpot p3= ParkingLotFactory.createSpot(VehicleType.CAR,"3");
        ParkingSpot p4= ParkingLotFactory.createSpot(VehicleType.BIKE,"4");
        ParkingSpot p5= ParkingLotFactory.createSpot(VehicleType.CAR,"5");
        ParkingSpot p6= ParkingLotFactory.createSpot(VehicleType.TRUCK,"6");
        ParkingSpot p7= ParkingLotFactory.createSpot(VehicleType.TRUCK,"7");
        spots.add(p1);spots.add(p2);
        spots.add(p3);spots.add(p4);
        spots.add(p5);spots.add(p6);
        spots.add(p7);
        // Initialize spots here...
    }

    // 4. The global access point to get the one and only instance
    public static ParkingLot getInstance() {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot();
                }
            }
        }
        return instance;
    }

    // Core business logic methods
    public synchronized boolean parkVehicle(Vehicle vehicle) {
        // Find a spot and park...
        Optional<ParkingSpot> spot=this.spots.stream().
                filter(a->a.getSpotType().equals(vehicle.getType()) && a.isFree()).findFirst();

        return spot.map(s->s.assignVehicle(vehicle)).orElse(false);
    }
}