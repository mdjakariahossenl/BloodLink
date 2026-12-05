package com.bloodlink.bloodlink_backend.controller;

import com.bloodlink.bloodlink_backend.service.SearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class SearchController {

    private final SearchService service = new SearchService();

    @GetMapping("/api/search")
    public List<Map<String, Object>> searchDonor(

            @RequestParam String bloodGroup,
            @RequestParam String district

    ) {

        return service.searchDonor(
                bloodGroup,
                district
        );

    }

}