package com.notification.uberapp;

import com.notification.uberapp.exceptions.TripMetaDataNotFound;
import java.util.HashMap;
import java.util.Map;

public class TripMetaDataManager {

    private TripMetaDataManager(){}

    private static TripMetaDataManager instance;

    public static TripMetaDataManager getInstance(){
        if(instance == null){
            synchronized (TripMetaDataManager.class) {
                if (instance == null) {
                    instance = new TripMetaDataManager();
                }
            }
        }
        return instance;
    }

    private Map<String, TripMetaData> tripMetaDataMap = new HashMap<String, TripMetaData>();

    public void addTripMetaData(String tripId, TripMetaData tripMetaData){
        tripMetaDataMap.put(tripId, tripMetaData);
    }

    public TripMetaData getTripMetaData(String tripId) throws TripMetaDataNotFound {
        if(tripMetaDataMap.containsKey(tripId)){
            TripMetaData original = tripMetaDataMap.get(tripId);
            // Return a defensive copy to prevent external mutation
            return new TripMetaData(original.getFarePreference(), original.getDriverPreference());
        }
        throw new TripMetaDataNotFound("TripMetaData not found for tripId: " + tripId);
    }

}
