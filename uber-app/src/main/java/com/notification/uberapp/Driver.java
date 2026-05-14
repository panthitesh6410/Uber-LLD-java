package com.notification.uberapp;

import lombok.Data;
import lombok.ToString;

import java.util.UUID;

@Data
@ToString
public class Driver {
    private String driverId;
    private String driverName;
    private String phoneNumber;
    private String rating;
    private Location currentLocation;;
    private  Vehicle vehicle;
    private DriverStatus status;

    public Driver(String driverName, String phoneNumber,  Location currentLocation, Vehicle vehicle) {
        this.driverId = UUID.randomUUID().toString();
        this.driverName = driverName;
        this.phoneNumber = phoneNumber;
        this.currentLocation = currentLocation;
        this.vehicle = vehicle;
    }
}
