package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.service.RequestCountService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/request")
@CrossOrigin("*")
public class RequestCountController {

    private final RequestCountService service = new RequestCountService();

    @GetMapping("/count/{donorId}")
    public Map<String,Object> count(

            @PathVariable int donorId

    ){

        return service.count(donorId);

    }

}