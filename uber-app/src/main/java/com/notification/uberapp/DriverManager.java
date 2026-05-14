package com.notification.uberapp;

import com.notification.uberapp.exceptions.DriverNotFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DriverManager {

    private static volatile DriverManager instance;

    private DriverManager() {}

    public static DriverManager getInstance() {
        if(instance == null) {
            synchronized (DriverManager.class) {
                if(instance == null) {
                    instance = new DriverManager();
                }
            }
        }
        return instance;
    }

    private Map<String, Driver> driverMap; // driverId -> Driver

    public Driver getDriver(String driverId) throws DriverNotFoundException {
        if(driverMap == null) {
            throw new DriverNotFoundException("No driver found in your area");
        }
        return driverMap.get(driverId);
    }

    public void addDriver(Driver driver){
        if(driverMap == null) {
            this.driverMap = new HashMap<String, Driver>();
        }
        driverMap.put(driver.getDriverId(), driver);
    }

    public List<Driver> getAvailableDrivers() throws DriverNotFoundException{
        if(driverMap == null) {
            throw new DriverNotFoundException("No Drivers Found!");
        }
        return this.driverMap.values().stream().filter(driver->driver.getStatus().equals(DriverStatus.AVAILABLE)).toList();
    }
}
