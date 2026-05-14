package com.notification.uberapp;

import com.notification.uberapp.exceptions.DriverNotFoundException;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
public class RatingBasedDriverMatchingStrategy implements IDriverMatchingStrategy{

    private RatingBasedDriverMatchingStrategy() {}

    private static RatingBasedDriverMatchingStrategy instance = null;

    public static RatingBasedDriverMatchingStrategy getInstance() {
        if (instance == null) {
            synchronized (RatingBasedDriverMatchingStrategy.class) {
                if (instance == null) {
                    instance = new RatingBasedDriverMatchingStrategy();
                }
            }
        }
        return instance;
    }

    @Override
    public Driver findDriver(Trip trip) throws DriverNotFoundException {
        List<Driver> availableDrivers = new ArrayList<>();
        try{
            availableDrivers = DriverManager.getInstance().getAvailableDrivers();
        } catch (DriverNotFoundException e) {
            log.error("Driver Not Found!", e);
            throw e;
        }
        Optional<Driver> driver = availableDrivers.stream().filter(d->d.getRating().equals("A")).findAny();
        return driver.orElse(null);
    }
}
