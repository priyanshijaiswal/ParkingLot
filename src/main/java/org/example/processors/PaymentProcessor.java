package org.example.processors;

import org.example.strategy.ParkingRateStrategy;
import org.example.models.VehicleType;

public class PaymentProcessor {
    private ParkingRateStrategy rateStrategy;

    // Inject the initial pricing strategy via constructor
    public PaymentProcessor(ParkingRateStrategy rateStrategy) {
        this.rateStrategy = rateStrategy;
    }

    // 💡 The Magic Secret: We can swap the strategy dynamically at runtime!
    public void setRateStrategy(ParkingRateStrategy rateStrategy) {
        this.rateStrategy = rateStrategy;
    }

    public double processPayment(int hoursParked, VehicleType vehicleType) {
        if (rateStrategy == null) {
            throw new IllegalStateException("Pricing strategy has not been set.");
        }

        double finalAmount = rateStrategy.calculateFee(hoursParked, vehicleType);
        System.out.println("Processing payment of $" + finalAmount + " using " + rateStrategy.getClass().getSimpleName());
        return finalAmount;
    }
}