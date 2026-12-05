package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    private final DashboardService service = new DashboardService();

    @GetMapping("/donor/{userId}")
    public Map<String,Object> dashboard(

            @PathVariable int userId

    ){

        return service.getDonorDashboard(userId);

    }

}