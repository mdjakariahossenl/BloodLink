package com.bloodlink.bloodlink_backend.controller;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@Profile("local")
public class DemoController {

    @GetMapping("/search-demo")
    public List<Map<String, String>> searchDemo(
            @RequestParam String blood,
            @RequestParam String district) {
        Map<String, String> donor = new HashMap<>();
        donor.put("name", "Demo Donor");
        donor.put("bloodGroup", blood);
        donor.put("phone", "01700000000");
        donor.put("district", district);
        donor.put("address", "Mirpur, Dhaka");
        return List.of(donor);
    }
}
