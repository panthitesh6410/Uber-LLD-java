package com.notification.uberapp;

public class DriverMatchingFactory {
    public static IDriverMatchingStrategy getDriverMatchingStrategy(DriverePreference strategyType) {
        if(strategyType.equals(DriverePreference.PROXIMITY_BASED)){
            return ProximityDriverMatchStrategy.getInstance();
        } else if(strategyType.equals(DriverePreference.RATING_BASED)){
            return RatingBasedDriverMatchingStrategy.getInstance();
        } else{
            throw new IllegalStateException("Unexpected value: " + strategyType);
        }
    }
}
