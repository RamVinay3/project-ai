package com.example.aidemo.services;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class PracticeService {

   public PracticeService(){
        System.out.println("Constructor called");
    }

    @PostConstruct
    public void init() {
        System.out.println(getClass().getSimpleName()+" Bean initialized");
        // repository is already available here
    }

    public String foolShallReturn(){
        System.out.println("service reached");
        return "Fool shall be returned";
    }
}
