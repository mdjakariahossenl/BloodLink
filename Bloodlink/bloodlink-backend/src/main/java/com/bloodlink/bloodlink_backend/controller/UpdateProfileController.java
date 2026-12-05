package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.dto.ProfileRequest;
import com.bloodlink.bloodlink_backend.service.ProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin("*")
public class UpdateProfileController {

    private final ProfileService service = new ProfileService();

    @PostMapping("/update")
    public Map<String,Object> update(

            @RequestBody ProfileRequest request

    ){

        return service.update(request);

    }

}