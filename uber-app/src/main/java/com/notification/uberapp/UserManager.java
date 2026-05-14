package com.notification.uberapp;

import com.notification.uberapp.exceptions.UserNotFoundException;

import java.util.HashMap;
import java.util.Map;

public class UserManager {

    private static UserManager instance;

    private UserManager() {
    }

    public static UserManager getInstance() {
        if(instance == null) {
            synchronized(UserManager.class) {       // TO MAKE IT THREAD-SAFE
                if(instance == null) {  // double check locking
                    instance = new UserManager();
                }
            }
        }
        return instance;
    }

    private Map<String, User> userMap; // userId -> User

    public Map<String, User> addUser(User user) {
        if(userMap == null) {
            userMap = new HashMap<>();
        }
        userMap.put(user.getUserId(), user);
        return userMap;
    }

    public User getUser(String userId) throws UserNotFoundException {
        if(userMap == null) {
            throw new UserNotFoundException("User Not Found - "+userId);
        }
        return userMap.get(userId);
    }


}


