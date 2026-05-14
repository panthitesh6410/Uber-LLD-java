package com.notification.uberapp;

public class DefaultPricingStrategy implements IPricingStrategy {

    private DefaultPricingStrategy() {}

    private static DefaultPricingStrategy instance = null;

    public static DefaultPricingStrategy getInstance() {
        if (instance == null) {
            synchronized (DefaultPricingStrategy.class) {
                if (instance == null) {
                    instance = new DefaultPricingStrategy();
                }
            }
        }
        return instance;
    }

    @Override
    public double calculatePrice(Trip trip) {
        return 100.00;
    }
}
