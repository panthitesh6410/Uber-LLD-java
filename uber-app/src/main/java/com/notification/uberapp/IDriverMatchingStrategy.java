package com.notification.uberapp;

import com.notification.uberapp.exceptions.DriverNotFoundException;

public interface IDriverMatchingStrategy {
    Driver findDriver(Trip trip) throws DriverNotFoundException;
}
