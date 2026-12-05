package com.bloodlink.bloodlink_backend.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/status")
    public Map<String, String> status() {

        Map<String, String> map = new HashMap<>();

        map.put("status", "Online");
        map.put("application", "Blood Link");
        map.put("backend", "Spring Boot");
        map.put("version", "1.0");

        return map;
    }

    @GetMapping("/about")
    public Map<String, String> about() {

        Map<String, String> map = new HashMap<>();

        map.put("project", "Blood Link");
        map.put("developer", "BloodLink");
        map.put("university", "Daffodil International University");
        map.put("framework", "Spring Boot");
        map.put("database", "PostgreSQL");
        map.put("version", "1.0");

        return map;
    }

}