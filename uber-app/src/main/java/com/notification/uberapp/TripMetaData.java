package com.notification.uberapp;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class TripMetaData {

    private FarePreference farePreference;
    private DriverePreference driverPreference;

    public TripMetaData(FarePreference farePreference, DriverePreference driverPreference) {
        this.farePreference = farePreference;
        this.driverPreference = driverPreference;
    }
}
