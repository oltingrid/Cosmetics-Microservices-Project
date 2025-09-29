package com.oltingrid.orchestratorservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/magazine")
public class MagazineController {

    private final RestTemplate restTemplate;
    private final String MAGAZINE_SERVICE_URL = "http://localhost:8083/magazine";

    @Autowired
    public MagazineController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // ⭐ Magazin CRUD

    @PostMapping
    public ResponseEntity<String> createMagazin(@RequestBody String requestBody) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        return restTemplate.exchange(MAGAZINE_SERVICE_URL, HttpMethod.POST, entity, String.class);
    }

    @GetMapping
    public ResponseEntity<String> getAllMagazin() {
        return restTemplate.exchange(MAGAZINE_SERVICE_URL, HttpMethod.GET, null, String.class);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getMagazinById(@PathVariable int id) {
        String url = MAGAZINE_SERVICE_URL + "/" + id;
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateMagazin(@PathVariable int id, @RequestBody String requestBody) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        String url = MAGAZINE_SERVICE_URL + "/" + id;
        return restTemplate.exchange(url, HttpMethod.PUT, entity, String.class);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMagazin(@PathVariable int id) {
        String url = MAGAZINE_SERVICE_URL + "/" + id;
        return restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);
    }

    // ⭐ Assignment Endpoints

    @PostMapping("/assign")
    public ResponseEntity<String> assignUserToMagazin(@RequestParam int id_utilizator, @RequestParam int id_magazin) {
        String url = MAGAZINE_SERVICE_URL + "/assign?id_utilizator=" + id_utilizator + "&id_magazin=" + id_magazin;
        return restTemplate.exchange(url, HttpMethod.POST, null, String.class);
    }

    @DeleteMapping("/assign")
    public ResponseEntity<String> removeUserFromMagazin(@RequestParam int id_utilizator, @RequestParam int id_magazin) {
        String url = MAGAZINE_SERVICE_URL + "/assign?id_utilizator=" + id_utilizator + "&id_magazin=" + id_magazin;
        return restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);
    }

    @GetMapping("/assigned/{id_utilizator}")
    public ResponseEntity<String> getMagazinesForUser(@PathVariable int id_utilizator) {
        String url = MAGAZINE_SERVICE_URL + "/assigned/" + id_utilizator;
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }

    @GetMapping("/assignments/user/{id_utilizator}")
    public ResponseEntity<String> getAssignmentsForUser(@PathVariable int id_utilizator) {
        String url = MAGAZINE_SERVICE_URL + "/assignments/user/" + id_utilizator;
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }

    @GetMapping("/assignments/magazin/{id_magazin}")
    public ResponseEntity<String> getAssignmentsForMagazin(@PathVariable int id_magazin) {
        String url = MAGAZINE_SERVICE_URL + "/assignments/magazin/" + id_magazin;
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }
}
