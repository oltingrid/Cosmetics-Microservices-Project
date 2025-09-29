package com.oltingrid.orchestratorservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/utilizatori")
public class UtilizatorController {

    private final RestTemplate restTemplate;

    @Autowired
    public UtilizatorController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public ResponseEntity<String> getAllUtilizatori() {
        String targetUrl = "http://localhost:8080/utilizatori";
        return restTemplate.exchange(targetUrl, HttpMethod.GET, null, String.class);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUtilizator(@PathVariable int id, @RequestBody String body) {
        String targetUrl = "http://localhost:8080/utilizatori/" + id;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        return restTemplate.exchange(targetUrl, HttpMethod.PUT, entity, String.class);
    }

    @PostMapping
    public ResponseEntity<String> addOrUpdateUtilizator(@RequestBody String body) {
        String targetUrl = "http://localhost:8080/utilizatori";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        return restTemplate.exchange(targetUrl, HttpMethod.POST, entity, String.class);
    }


//    @PutMapping("/{id}")
//    public ResponseEntity<String> updateUtilizator(@PathVariable int id, @RequestBody String body) {
//        String targetUrl = "http://localhost:8080/utilizatori/" + id;
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        HttpEntity<String> entity = new HttpEntity<>(body, headers);
//        return restTemplate.exchange(targetUrl, HttpMethod.PUT, entity, String.class);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUtilizator(@PathVariable int id) {
        String targetUrl = "http://localhost:8080/utilizatori/" + id;
        return restTemplate.exchange(targetUrl, HttpMethod.DELETE, null, String.class);
    }

    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportUtilizatoriCSV() {
        String targetUrl = "http://localhost:8080/utilizatori/export/csv";
        ResponseEntity<byte[]> response = restTemplate.exchange(targetUrl, HttpMethod.GET, null, byte[].class);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentDisposition(ContentDisposition.attachment().filename("utilizatori.csv").build());
        headers.setContentType(MediaType.parseMediaType("text/csv"));

        return new ResponseEntity<>(response.getBody(), headers, response.getStatusCode());
    }


}
