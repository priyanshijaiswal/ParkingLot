package org.example.strategy;

import org.example.models.VehicleType;

public class WeekendPremiumStrategy implements ParkingRateStrategy {
    @Override
    public double calculateFee(int hoursParked, VehicleType vehicleType) {
        // Base hourly calculation + 50% weekend premium surcharge
        double baseRate = new HourlyPricingStrategy().calculateFee(hoursParked, vehicleType);
        return baseRate * 1.5;
    }
}