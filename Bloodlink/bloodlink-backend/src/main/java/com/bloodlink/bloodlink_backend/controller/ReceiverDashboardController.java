package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.service.ReceiverDashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/receiver")
@CrossOrigin("*")
public class ReceiverDashboardController {

    private final ReceiverDashboardService service =
            new ReceiverDashboardService();

    @GetMapping("/dashboard/{userId}")
    public Map<String,Object> dashboard(
            @PathVariable int userId){

        return service.dashboard(userId);

    }

}