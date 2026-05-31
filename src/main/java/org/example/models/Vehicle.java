package org.example.models;

public abstract class Vehicle {
    String licenseNumber;
    VehicleType type;

    Vehicle(String licenseNumber,VehicleType type){
        this.licenseNumber=licenseNumber;
        this.type=type;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
}
