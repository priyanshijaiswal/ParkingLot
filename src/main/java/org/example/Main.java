package org.example;

import org.example.models.*;

public class Main {
    public static void main(String[] args) {
        // Get our Singleton Parking Lot instance
        ParkingLot lot = ParkingLot.getInstance();

        // Create a couple of cars
        Vehicle car1 = new Car("ABC-123");
        Vehicle car2 = new Car("XYZ-789");
        Vehicle car3 = new Car("MNO-456");
        Vehicle car4 = new Car("FULL-EXT"); // 4th car

        // In your constructor, you initialized exactly 3 CarParkingSpots (IDs: 2, 5, 6)
        System.out.println("Parking Car 1: " + lot.parkVehicle(car1)); // true (Spot 2)
        System.out.println("Parking Car 2: " + lot.parkVehicle(car2)); // true (Spot 5)
        System.out.println("Parking Car 3: " + lot.parkVehicle(car3));// true (Spot 6)

        //System.out.println("Parking Car 3: " + ); // true (Spot 6)

        System.out.println("Parking Car 4: " + lot.parkVehicle(car4)); // false (All car spots full!)
    }
}