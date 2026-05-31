package org.example.strategy;

import org.example.models.VehicleType;

public class HourlyPricingStrategy implements ParkingRateStrategy {
    @Override
    public double calculateFee(int hoursParked, VehicleType vehicleType) {
        double hourlyRate = switch (vehicleType) {
            case BIKE -> 2.0;
            case CAR -> 5.0;
            case TRUCK -> 10.0;
            default -> 4.0;
        };
        return hoursParked * hourlyRate;
    }
}