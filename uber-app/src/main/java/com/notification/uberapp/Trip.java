package com.notification.uberapp;

import lombok.Data;
import lombok.ToString;

import java.sql.Timestamp;
import java.util.UUID;

@Data
@ToString
public class Trip {
    private String tripId;
    private User user;
    private Driver driver;
    private Location source;
    private Location destination;
    private Timestamp startTime;
    private Timestamp endTime;
    private double fare;
    private TripStatus status;

    public Trip(User user, Location source, Location destination, Timestamp startTime) {
        this.tripId = UUID.randomUUID().toString();
        this.user = user;
        this.source = source;
        this.destination = destination;
        this.startTime = startTime;
        this.status = TripStatus.REQUESTED;
    }
}
