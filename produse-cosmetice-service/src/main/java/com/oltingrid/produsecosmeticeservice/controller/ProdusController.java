package com.oltingrid.produsecosmeticeservice.controller;

import com.oltingrid.produsecosmeticeservice.domain.Produs;
import com.oltingrid.produsecosmeticeservice.domain.ProdusDTO;
import com.oltingrid.produsecosmeticeservice.domain.ProdusStatsDTO;
import com.oltingrid.produsecosmeticeservice.service.ProdusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produse")
public class ProdusController {

    private final ProdusService produsService;

    @Autowired
    public ProdusController(ProdusService produsService) {
        this.produsService = produsService;
    }


    //@GetMapping - asa era inainte si returna html - nu e bine pt react
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ProdusDTO> getAllProduse() {
        return produsService.getAll();
    }


    @GetMapping("/search")
    public List<ProdusDTO> searchProduse(@RequestParam String denumire) {
        return produsService.searchByDenumire(denumire);
    }

    @PostMapping
    public ResponseEntity<String> addProdus(@RequestBody Produs produs) {
        produsService.addProdus(produs);
        return ResponseEntity.ok("Produs adăugat cu succes.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProdus(@PathVariable int id, @RequestBody Produs produs) {
        produsService.updateProdus(id, produs);
        return ResponseEntity.ok("Produs actualizat cu succes.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProdus(@PathVariable int id) {
        produsService.deleteProdus(id);
        return ResponseEntity.ok("Produs șters cu succes.");
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportProduse(@RequestParam String format) {
        byte[] data;
        String filename;
        String contentType;

        switch (format.toLowerCase()) {
            case "csv":
                data = produsService.exportToCSV();
                filename = "produse.csv";
                contentType = "text/csv";
                break;
            case "json":
                data = produsService.exportToJSON();
                filename = "produse.json";
                contentType = "application/json";
                break;
            case "xml":
                data = produsService.exportToXML();
                filename = "produse.xml";
                contentType = "application/xml";
                break;
            case "doc":
                data = produsService.exportToDOC();
                filename = "produse.docx";
                contentType = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
                break;
            default:
                return ResponseEntity.badRequest().body("Format invalid.".getBytes());
        }

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=" + filename)
                .header("Content-Type", contentType)
                .body(data);
    }

    @GetMapping("/filter")
    public List<ProdusDTO> filterProduse(
            @RequestParam(required = false) String producator,
            @RequestParam(required = false) Double minPret,
            @RequestParam(required = false) Double maxPret) {
        return produsService.filterProduse(producator, minPret, maxPret);
    }


    @GetMapping("/stats")
    public ProdusStatsDTO getStats() {
        return produsService.getStatistics();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdusDTO> getProdusById(@PathVariable int id) {
        ProdusDTO dto = produsService.getById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
