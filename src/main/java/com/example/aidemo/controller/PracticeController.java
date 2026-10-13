package com.example.aidemo.controller;


import com.example.aidemo.services.PracticeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/practice")
@RequiredArgsConstructor
public class PracticeController {

    private final PracticeService practice;
    @GetMapping("/fetchFool")
    public String fetchFool(){
        System.out.println("controller reached");
        return practice.foolShallReturn();
    }


}
