package com.oltingrid.orchestratorservice.controller;

import com.oltingrid.orchestratorservice.dto.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final RestTemplate restTemplate;

    @Autowired
    public AuthController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        //System.out.println("Received loginRequest in orchestrator: " + loginRequest.getEmail() + ", " + loginRequest.getParola());
        String targetUrl = "http://localhost:8080/auth/login";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<LoginRequest> entity = new HttpEntity<>(loginRequest, headers);

        // Simply forward the request and relay the response
        return restTemplate.exchange(targetUrl, HttpMethod.POST, entity, String.class);
    }
}
