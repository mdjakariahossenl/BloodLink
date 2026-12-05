package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.dto.BloodRequest;
import com.bloodlink.bloodlink_backend.service.BloodService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/blood")
@CrossOrigin("*")
public class BloodController {

    private final BloodService bloodService = new BloodService();

    @PostMapping("/save")
    public Map<String,Object> saveBlood(@RequestBody BloodRequest request){

        return bloodService.saveBlood(request);

    }

    @GetMapping("/{userId}")
    public Map<String,Object> getBlood(@PathVariable int userId){

        return bloodService.getBlood(userId);

    }
    
    @PostMapping("/availability")
    public Map<String,Object> updateAvailability(

            @RequestParam int userId,
            @RequestParam int available){

        return bloodService.updateAvailability(userId, available);

    }

}