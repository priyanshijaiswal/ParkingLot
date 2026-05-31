package org.example.strategy;

import org.example.models.VehicleType;

public interface ParkingRateStrategy {
    // Calculates the total cost based on hours parked and the type of vehicle
    double calculateFee(int hoursParked, VehicleType vehicleType);
}