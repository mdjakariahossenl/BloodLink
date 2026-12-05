package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.dto.RequestResponse;
import com.bloodlink.bloodlink_backend.service.RequestService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/request")
@CrossOrigin("*")
public class RequestController {

    private final RequestService service = new RequestService();

    @PostMapping("/send")
    public Map<String,Object> send(

            @RequestParam int receiverId,
            @RequestParam int donorId){

        return service.send(receiverId, donorId);

    }

    @GetMapping("/donor/{donorId}")
    public List<RequestResponse> getRequests(

            @PathVariable int donorId){

        return service.getDonorRequests(donorId);

    }

    @PostMapping("/accept/{requestId}")
    public Map<String,Object> accept(

            @PathVariable int requestId){

        return service.accept(requestId);

    }

    @PostMapping("/reject/{requestId}")
    public Map<String,Object> reject(

            @PathVariable int requestId){

        return service.reject(requestId);

    }
    @GetMapping("/receiver/{receiverId}")
    public List<RequestResponse> getReceiverRequests(

        @PathVariable int receiverId){

    return service.getReceiverRequests(receiverId);

}

}