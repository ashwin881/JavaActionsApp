package com.actions.JavaApplication.service;

import com.actions.JavaApplication.configuration.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeService {
    @Autowired
    User userConfiguration;

    public String getWelcomeMessage() {
        return "Welcome " + userConfiguration.getName() + "! Your email is " + userConfiguration.getEmail();
    }

    public String getAddress() {
        return userConfiguration.getAddress().getCity()+" "+userConfiguration.getAddress().getStreet();
    }

}
