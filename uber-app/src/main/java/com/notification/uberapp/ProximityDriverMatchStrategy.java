package com.notification.uberapp;

import com.notification.uberapp.exceptions.DriverNotFoundException;

import java.util.List;
import java.util.Optional;

public class ProximityDriverMatchStrategy implements IDriverMatchingStrategy{

    private ProximityDriverMatchStrategy() {}

    private static ProximityDriverMatchStrategy instance = null;

    public static ProximityDriverMatchStrategy getInstance() {
        if (instance == null) {
            synchronized (ProximityDriverMatchStrategy.class) {
                if (instance == null) {
                    instance = new ProximityDriverMatchStrategy();
                }
            }
        }
        return instance;
    }

    @Override
    public Driver findDriver(Trip trip) throws DriverNotFoundException{
        User user = trip.getUser();
        List<Driver> availableDrivers = DriverManager.getInstance().getAvailableDrivers();
        Optional<Driver> driver = availableDrivers.stream().filter(d->d.getCurrentLocation().equals(user.getCurrentLocation())).findAny();
        if(driver.isPresent()) {
            return driver.get();
        } else {
            throw new DriverNotFoundException("No driver found in your area");
        }
    }
}
