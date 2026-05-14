package com.notification.uberapp;

public class PricingStrategyFactory {
    public static IPricingStrategy getPricingStrategy(FarePreference farePreference) {
        switch (farePreference) {
            case LOCATION_BASED -> {
                return LocationBasedPricingStrategy.getInstance();
            }
            case DEFAULT -> {
                return DefaultPricingStrategy.getInstance();
            }
            default -> throw new IllegalArgumentException("Invalid fare preference: " + farePreference);
        }
    }
}
