package org.example.strategy;

import org.example.models.VehicleType;

public class FlatRateStrategy implements ParkingRateStrategy {
    @Override
    public double calculateFee(int hoursParked, VehicleType vehicleType) {
        return switch (vehicleType) {
            case BIKE -> 5.0;
            case CAR -> 12.0;
            case TRUCK -> 20.0;
            default -> 10.0;
        };
    }
}