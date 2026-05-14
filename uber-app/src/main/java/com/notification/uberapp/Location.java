package com.notification.uberapp;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Location {
    private double latitude;
    private double longitude;

    public Location(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
