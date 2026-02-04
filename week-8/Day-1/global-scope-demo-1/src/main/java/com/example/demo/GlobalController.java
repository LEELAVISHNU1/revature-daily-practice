package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
public class GlobalController {

    @Autowired
    private GlobalCounterBean counter;

    @GetMapping("/visit")
    public String visit() {

        int count = counter.increase();

        return "Total visits (all users) = " + count;
    }

    @GetMapping("/total")
    public String total() {

        return "Current total visits = " + counter.getTotalVisits();
    }
}
