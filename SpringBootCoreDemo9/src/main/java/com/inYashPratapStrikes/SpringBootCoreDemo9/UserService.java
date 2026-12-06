package com.inYashPratapStrikes.SpringBootCoreDemo9;

import org.springframework.stereotype.Component;

@Component
public class UserService {
    public UserService(){
        System.out.println("UserService Bean Created");
    }
}
