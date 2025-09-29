package com.oltingrid.orchestratorservice.controller;

import com.oltingrid.orchestratorservice.dto.StocDTO;
import com.oltingrid.orchestratorservice.dto.StockResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import java.util.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/orchestrator/stoc")
public class StocOrchestrationController {

    private final RestTemplate restTemplate;
    private static final Logger logger = LoggerFactory.getLogger(StocOrchestrationController.class);


    @Autowired
    public StocOrchestrationController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public ResponseEntity<List<StockResponseDTO>> getEnrichedStock(@RequestParam(required = false) String denumire) {

        String stocServiceUrl = "http://localhost:8084/stoc";
        ResponseEntity<StocDTO[]> stocResponse = restTemplate.getForEntity(stocServiceUrl, StocDTO[].class);
        List<StocDTO> stockList = Arrays.asList(Objects.requireNonNull(stocResponse.getBody()));

        Set<Integer> uniqueProductIds = new HashSet<>();
        Set<Integer> uniqueMagazinIds = new HashSet<>();
        for (StocDTO s : stockList) {
            uniqueProductIds.add(s.getIdProdus());
            uniqueMagazinIds.add(s.getIdMagazin());
        }

        Map<Integer, Map<String, Object>> productDetails = new HashMap<>();
        for (Integer idProdus : uniqueProductIds) {
            String produsUrl = "http://localhost:8081/produse/" + idProdus;
            try {
                ResponseEntity<Map> response = restTemplate.getForEntity(produsUrl, Map.class);
                Map<String, Object> produsData = response.getBody();

                Map<String, Object> enriched = new HashMap<>();
                enriched.put("denumire", produsData.get("denumire"));
                enriched.put("pretAchizitie", produsData.get("pretAchizitie"));
                enriched.put("pretVanzare", produsData.get("pretVanzare"));
                enriched.put("producatorNume", produsData.get("producatorNume"));
                enriched.put("taraOrigine", produsData.get("taraOrigine"));
                enriched.put("imagini", produsData.get("imagini"));

                productDetails.put(idProdus, enriched);
            } catch (HttpClientErrorException.NotFound e) {
                logger.warn("Product with ID {} not found in product service", idProdus);
            }
        }

        Map<Integer, Map<String, Object>> magazinDetails = new HashMap<>();
        for (Integer idMagazin : uniqueMagazinIds) {
            String magazinUrl = "http://localhost:8083/magazine/" + idMagazin;
            try {
                ResponseEntity<Map> magazinResponse = restTemplate.getForEntity(magazinUrl, Map.class);
                magazinDetails.put(idMagazin, magazinResponse.getBody());
            } catch (HttpClientErrorException.NotFound e) {
                logger.warn("Magazin with ID {} not found in magazin service", idMagazin);
            }
        }

        List<StockResponseDTO> result = new ArrayList<>();
        for (StocDTO s : stockList) {
            Map<String, Object> p = productDetails.get(s.getIdProdus());
            Map<String, Object> m = magazinDetails.get(s.getIdMagazin());
            if (p != null && m != null) {
                result.add(new StockResponseDTO(
                        s.getIdProdus(),
                        (String) p.get("denumire"),
                        p.get("pretAchizitie") != null ? ((Number) p.get("pretAchizitie")).doubleValue() : 0.0,
                        p.get("pretVanzare") != null ? ((Number) p.get("pretVanzare")).doubleValue() : 0.0,
                        (String) p.get("producatorNume"),
                        (String) p.get("taraOrigine"),
                        s.getIdMagazin(),
                        (String) m.get("nume"),
                        s.getCantitate(),
                        (List<String>) p.get("imagini")
                ));
            }
        }
        if (denumire != null && !denumire.trim().isEmpty()) {
            result.removeIf(r -> !r.getProdusDenumire().toLowerCase().contains(denumire.toLowerCase()));
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/magazine/{idMagazin}")
    public ResponseEntity<List<StockResponseDTO>> getEnrichedStockForMagazin(@PathVariable int idMagazin) {
        logger.info("Received request for magazinId = {}", idMagazin);

        // Call only this magazin's stock
        String stocServiceUrl = "http://localhost:8084/stoc/magazine/" + idMagazin;
        logger.info("Calling STOK SERVICE at URL: {}", stocServiceUrl);

        ResponseEntity<StocDTO[]> stocResponse = restTemplate.getForEntity(stocServiceUrl, StocDTO[].class);
        List<StocDTO> stockList = Arrays.asList(Objects.requireNonNull(stocResponse.getBody()));

        // Enrichment logic
        Set<Integer> uniqueProductIds = new HashSet<>();
        Set<Integer> uniqueMagazinIds = new HashSet<>();
        for (StocDTO s : stockList) {
            uniqueProductIds.add(s.getIdProdus());
            uniqueMagazinIds.add(s.getIdMagazin());
        }

        Map<Integer, Map<String, Object>> productDetails = new HashMap<>();
        for (Integer idProdus : uniqueProductIds) {
            String produsUrl = "http://localhost:8081/produse/" + idProdus;
            try {
                ResponseEntity<Map> response = restTemplate.getForEntity(produsUrl, Map.class);
                Map<String, Object> produsData = response.getBody();

                Map<String, Object> enriched = new HashMap<>();
                enriched.put("denumire", produsData.get("denumire"));
                enriched.put("pretAchizitie", produsData.get("pretAchizitie"));
                enriched.put("pretVanzare", produsData.get("pretVanzare"));
                enriched.put("producatorNume", produsData.get("producatorNume"));
                enriched.put("taraOrigine", produsData.get("taraOrigine"));
                enriched.put("imagini", produsData.get("imagini"));

                productDetails.put(idProdus, enriched);
            } catch (HttpClientErrorException.NotFound e) {
                logger.warn("Product with ID {} not found in product service", idProdus);
            }
        }


        Map<Integer, Map<String, Object>> magazinDetails = new HashMap<>();
        for (Integer magazinId : uniqueMagazinIds) {
            String magazinUrl = "http://localhost:8083/magazine/" + magazinId;
            try {
                ResponseEntity<Map> magazinResponse = restTemplate.getForEntity(magazinUrl, Map.class);
                magazinDetails.put(magazinId, magazinResponse.getBody());
            } catch (HttpClientErrorException.NotFound e) {
                logger.warn("Magazin with ID {} not found in magazin service", magazinId);
            }
        }

        List<StockResponseDTO> result = new ArrayList<>();
        for (StocDTO s : stockList) {
            Map<String, Object> p = productDetails.get(s.getIdProdus());
            Map<String, Object> m = magazinDetails.get(s.getIdMagazin());
            if (p != null && m != null) {
                result.add(new StockResponseDTO(
                        s.getIdProdus(),
                        (String) p.get("denumire"),
                        p.get("pretAchizitie") != null ? ((Number) p.get("pretAchizitie")).doubleValue() : 0.0,
                        p.get("pretVanzare") != null ? ((Number) p.get("pretVanzare")).doubleValue() : 0.0,
                        (String) p.get("producatorNume"),
                        (String) p.get("taraOrigine"),
                        s.getIdMagazin(),
                        (String) m.get("nume"),
                        s.getCantitate(),
                        (List<String>) p.get("imagini")
                ));
            }
        }

        return ResponseEntity.ok(result);
    }
}
