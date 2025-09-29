package com.oltingrid.orchestratorservice.controller;

import com.oltingrid.orchestratorservice.dto.StocDTO;
import com.oltingrid.orchestratorservice.dto.StockResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@RestController
@RequestMapping("/stoc")
public class StocController {

    private final RestTemplate restTemplate;
    private final String STOC_SERVICE_URL = "http://localhost:8084/stoc";

    @Autowired
    public StocController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public ResponseEntity<String> getAllStock() {
        return restTemplate.exchange(STOC_SERVICE_URL, HttpMethod.GET, null, String.class);
    }

    @GetMapping("/magazine/{id}") //sau magazine??
    public ResponseEntity<String> getStockForMagazin(@PathVariable int id) {
        String url = STOC_SERVICE_URL + "/magazin/" + id;
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }

    @GetMapping("/produs/{id}")
    public ResponseEntity<String> getStockForProdus(@PathVariable int id) {
        String url = STOC_SERVICE_URL + "/produs/" + id;
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }

    @PostMapping
    public ResponseEntity<String> addStock(@RequestBody String requestBody) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        return restTemplate.exchange(STOC_SERVICE_URL, HttpMethod.POST, entity, String.class);
    }

    @PutMapping
    public ResponseEntity<String> updateStock(@RequestBody String requestBody) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        return restTemplate.exchange(STOC_SERVICE_URL, HttpMethod.PUT, entity, String.class);
    }

    @PostMapping("/sell")
    public ResponseEntity<String> sellProduct(@RequestParam int idProdus,
                                              @RequestParam int idMagazin,
                                              @RequestParam int qty) {
        String url = STOC_SERVICE_URL + "/sell?idProdus=" + idProdus + "&idMagazin=" + idMagazin + "&qty=" + qty;
        return restTemplate.exchange(url, HttpMethod.POST, null, String.class);
    }

    @GetMapping("/export")
    public ResponseEntity<String> exportStock(@RequestParam String format) {
        String url = STOC_SERVICE_URL + "/export?format=" + format;
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }
}