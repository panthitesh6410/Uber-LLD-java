package com.notification.uberapp;

import com.notification.uberapp.exceptions.TripNotFoundException;

import java.util.HashMap;
import java.util.Map;

public class TripManager {

    private TripManager() {
    }

    private static volatile TripManager instance;

    public static TripManager getInstance() {
        if (instance == null) {
            synchronized (TripManager.class) {
                if (instance == null) {
                    instance = new TripManager();
                }
            }
        }
        return instance;
    }

    private Map<String, Trip> trips;

    public void addTrip(Trip trip) {
        if (trips == null) {
            trips = new HashMap<>();
        }
        trips.put(trip.getTripId(), trip);
    }

    public Trip getTrip(String tripId) throws TripNotFoundException {
        if (trips == null) {
            throw new TripNotFoundException("No trips found");
        }
        return trips.get(tripId);
    }

    public void assignDriverAndStartTrip(Trip trip, Driver driver, double fare) {
        trip.setDriver(driver);
        trip.setFare(fare);
        trip.setStatus(TripStatus.IN_PROGRESS);
        driver.setStatus(DriverStatus.ON_TRIP);
    }

    public void completeTrip(Trip trip) {
        trip.setStatus(TripStatus.COMPLETED);
        trip.getDriver().setStatus(DriverStatus.AVAILABLE);
    }

    public TripStatus getTripStatus(Trip trip) {
        if (trip == null) {
            return TripStatus.IN_PROGRESS;
        }
        return trip.getStatus();
    }
}
