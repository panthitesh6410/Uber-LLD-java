package com.notification.uberapp;

public class LocationBasedPricingStrategy implements IPricingStrategy {

    private LocationBasedPricingStrategy() {}

    private static LocationBasedPricingStrategy instance = null;

    public static LocationBasedPricingStrategy getInstance() {
        if (instance == null) {
            synchronized (LocationBasedPricingStrategy.class) {
                if (instance == null) {
                    instance = new LocationBasedPricingStrategy();
                }
            }
        }
        return instance;
    }

    @Override
    public double calculatePrice(Trip trip) {
        if(trip.getSource().getLatitude() - trip.getDestination().getLatitude() >= 10){
            return 50.00;
        } else{
            return 200.00;
        }
    }
}
