package org.example.services;

import org.example.entities.User;

// import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class UserBookingService {
    private User user;

    // private ObjectMapper objectMapper = new ObjectMapper();

    private static final String USER_PATH = "../localDB/users.json";

    public UserBookingService(User user1){
        this.user = user1;
        File users = new File(USER_PATH);

    }
}