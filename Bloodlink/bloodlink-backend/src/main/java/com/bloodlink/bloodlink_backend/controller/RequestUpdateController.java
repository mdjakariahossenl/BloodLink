package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.service.RequestUpdateService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/request")
@CrossOrigin("*")
public class RequestUpdateController {

    private final RequestUpdateService service = new RequestUpdateService();

    @PostMapping("/update")
    public Map<String,Object> update(

            @RequestParam int requestId,
            @RequestParam String status

    ){

        return service.update(requestId,status);

    }

}