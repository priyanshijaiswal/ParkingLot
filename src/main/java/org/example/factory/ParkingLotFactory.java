package org.example.factory;

import org.example.models.*;

public class ParkingLotFactory {
     public  static ParkingSpot createSpot(VehicleType vehicleType, String spotID){
         if(vehicleType==null)
         {
             throw new RuntimeException("VehicleType cannot be null");
         }
         return switch (vehicleType) {
             case CAR -> new CarParkingSpot(spotID);
             case BIKE -> new BikeParkingSpot(spotID);
             case TRUCK -> new TruckParkingSpot(spotID);
             default -> throw new IllegalArgumentException("Unknown vehicle type: " + vehicleType);
         };
     }
}
