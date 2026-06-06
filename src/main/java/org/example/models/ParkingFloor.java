package org.example.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingFloor {
    private final String floorId;
    private final List<ParkingSpot> spots;
    // Fine-grained lock specific ONLY to this floor
    private final ReentrantLock floorLock = new ReentrantLock();

    public ParkingFloor(String floorId) {
        this.floorId = floorId;
        this.spots = new ArrayList<>();
    }

    public void addParkingSpot(ParkingSpot spot) {
        this.spots.add(spot);
    }

    // Thread-safe allocation restricted strictly to this floor's collection
    public Optional<ParkingSpot> findAndReserveSpot(VehicleType type) {
        floorLock.lock(); // Acquire lock for this floor
        try {
            Optional<ParkingSpot> availableSpot = spots.stream()
                    .filter(spot -> spot.getSpotType().equals(type) && spot.isFree())
                    .findFirst();

            if (availableSpot.isPresent()) {
                ParkingSpot spot = availableSpot.get();
                spot.setFree(false); // Reserve it immediately inside the critical section
                return Optional.of(spot);
            }
            return Optional.empty();
        } finally {
            floorLock.unlock(); // Always release lock in a finally block
        }
    }

    public void releaseSpot(ParkingSpot spot) {
        floorLock.lock();
        try {
            spot.setFree(true);
        } finally {
            floorLock.unlock();
        }
    }

    public String getFloorId() { return floorId; }
}