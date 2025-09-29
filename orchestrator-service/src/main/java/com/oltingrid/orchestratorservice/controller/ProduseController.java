package com.oltingrid.orchestratorservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/produse")
public class  ProduseController {

    private final RestTemplate restTemplate;
    private final String PRODUSE_SERVICE_URL = "http://localhost:8081/produse";

    @Autowired
    public ProduseController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // 🔎 GET /produse
    @GetMapping
    public ResponseEntity<String> getAllProduse() {
        return restTemplate.exchange(PRODUSE_SERVICE_URL, HttpMethod.GET, null, String.class);
    }

    // 🔎 GET /produse/search
    @GetMapping("/search")
    public ResponseEntity<String> searchProduse(@RequestParam String denumire) {
        String url = PRODUSE_SERVICE_URL + "/search?denumire=" + denumire;
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }

    // 🔎 GET /produse/filter
    @GetMapping("/filter")
    public ResponseEntity<String> filterProduse(@RequestParam(required = false) String producator,
                                                @RequestParam(required = false) Double minPret,
                                                @RequestParam(required = false) Double maxPret) {
        StringBuilder url = new StringBuilder(PRODUSE_SERVICE_URL + "/filter?");
        if (producator != null) url.append("producator=").append(producator).append("&");
        if (minPret != null) url.append("minPret=").append(minPret).append("&");
        if (maxPret != null) url.append("maxPret=").append(maxPret).append("&");

        return restTemplate.exchange(url.toString(), HttpMethod.GET, null, String.class);
    }

    // 📦 GET /produse/export
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportProduse(@RequestParam String format) {
        String url = PRODUSE_SERVICE_URL + "/export?format=" + format;
        return restTemplate.exchange(url, HttpMethod.GET, null, byte[].class);
    }

    // 📊 GET /produse/stats
    @GetMapping("/stats")
    public ResponseEntity<String> getStats() {
        String url = PRODUSE_SERVICE_URL + "/stats";
        return restTemplate.exchange(url, HttpMethod.GET, null, String.class);
    }

    // ➕ POST /produse
    @PostMapping
    public ResponseEntity<String> addProdus(@RequestBody String requestBody) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        return restTemplate.exchange(PRODUSE_SERVICE_URL, HttpMethod.POST, entity, String.class);
    }

    // ✏️ PUT /produse/{id}
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProdus(@PathVariable int id, @RequestBody String requestBody) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        String url = PRODUSE_SERVICE_URL + "/" + id;
        return restTemplate.exchange(url, HttpMethod.PUT, entity, String.class);
    }

    // ❌ DELETE /produse/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProdus(@PathVariable int id) {
        String url = PRODUSE_SERVICE_URL + "/" + id;
        return restTemplate.exchange(url, HttpMethod.DELETE, null, String.class);
    }
}
