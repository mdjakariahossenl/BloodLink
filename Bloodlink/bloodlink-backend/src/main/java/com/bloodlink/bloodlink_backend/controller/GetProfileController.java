package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.service.GetProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin("*")
public class GetProfileController {

    private final GetProfileService service = new GetProfileService();

    @GetMapping("/{userId}")
    public Map<String,Object> getProfile(

            @PathVariable int userId

    ){

        return service.getProfile(userId);

    }

}