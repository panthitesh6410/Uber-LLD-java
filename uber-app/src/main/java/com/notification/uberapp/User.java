package com.notification.uberapp;

import lombok.Data;
import lombok.ToString;

import java.util.UUID;

@ToString
@Data
public class User {
    private String userId;
    private String name;
    private String phoneNumber;
    private String rating;
    private Location currentLocation;

    public User(String name, String phoneNumber, Location currentLocation) {
        this.userId = UUID.randomUUID().toString();
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.currentLocation = currentLocation;
    }

}

