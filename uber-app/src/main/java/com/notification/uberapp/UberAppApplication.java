package com.notification.uberapp;

import com.notification.uberapp.exceptions.DriverNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Timestamp;

import static java.lang.System.exit;

@Slf4j
@SpringBootApplication
public class UberAppApplication {

    public static void main(String[] args) {
        // SpringApplication.run(UberAppApplication.class, args);
        log.info("Starting UberAppApplication");

        // Mangers Init...
        UserManager userManager = UserManager.getInstance();
        DriverManager driverManager = DriverManager.getInstance();
        TripManager tripManager = TripManager.getInstance();
        TripMetaDataManager tripMetaDataManager = TripMetaDataManager.getInstance();

        // Driver creation ...
        Driver driver = new Driver("Satish", "9823904422", new Location(12.0909, 324.43433), new Vehicle());
        driver.setRating("A");
        driver.setStatus(DriverStatus.AVAILABLE);
        driverManager.addDriver(driver);

        // User and Tip Init...
        User hitesh = new User("Hitesh", "8989430000", new Location(12.0909, 324.43433));
        userManager.addUser(hitesh);

        Trip trip1 = new Trip(hitesh, hitesh.getCurrentLocation(), new Location(12.0909, 324.43433), new Timestamp(System.currentTimeMillis()));
        TripMetaData tripMetaData1 = new TripMetaData(FarePreference.LOCATION_BASED, DriverePreference.RATING_BASED);
        tripManager.addTrip(trip1);
        tripMetaDataManager.addTripMetaData(trip1.getTripId(), tripMetaData1);
        log.info("Trip created for user: " + hitesh.getName() + " from source - " + trip1.getSource() + " to desintation - " + trip1.getDestination());

        IDriverMatchingStrategy drivingStrategy = DriverMatchingFactory.getDriverMatchingStrategy(tripMetaData1.getDriverPreference());
        IPricingStrategy pricingStrategy = PricingStrategyFactory.getPricingStrategy(tripMetaData1.getFarePreference());

        // Find Driver + Calculate Fare ...
        Driver driver1 = null;
        try{
            driver1 = drivingStrategy.findDriver(trip1);
        } catch (DriverNotFoundException e) {
            log.error("Driver not found", e);
            exit(1);
        }
        double tripFare = pricingStrategy.calculatePrice(trip1);
        log.info("Driver Assigned "+driver1.getDriverName()+ " with fare: " + tripFare);

        // trip started ...
        tripManager.assignDriverAndStartTrip(trip1, driver1, tripFare);
        log.info("Trip Status now: " + tripManager.getTripStatus(trip1).toString());

        // after some-time, trip completed ...
        tripManager.completeTrip(trip1);
        log.info("Trip Status after completion: " + tripManager.getTripStatus(trip1).toString());


    }

}
