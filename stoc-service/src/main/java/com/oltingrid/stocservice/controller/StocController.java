package com.oltingrid.stocservice.controller;

import com.oltingrid.stocservice.domain.Stoc;
import com.oltingrid.stocservice.domain.StocDTO;
import com.oltingrid.stocservice.service.StocService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stoc")
public class StocController {

    private final StocService stocService;

    @Autowired
    public StocController(StocService stocService) {
        this.stocService = stocService;
    }

    @GetMapping
    public List<StocDTO> getAllStock() {
        return stocService.getAllStock();
    }

    @GetMapping("/magazine/{id}") //sau magazine??
    public List<StocDTO> getStockForMagazin(@PathVariable int id) {
        return stocService.getStockForMagazin(id);
    }

    @GetMapping("/produs/{id}")
    public List<StocDTO> getStockForProdus(@PathVariable int id) {
        return stocService.getStockForProdus(id);
    }

    @PostMapping
    public ResponseEntity<Void> addStock(@RequestBody Stoc s) {
        stocService.addStock(s);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> updateStock(@RequestBody Stoc s) {
        stocService.updateStock(s);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/sell")
    public ResponseEntity<Void> sellProduct(@RequestParam int idProdus,
                                            @RequestParam int idMagazin,
                                            @RequestParam int qty) {
        stocService.decrementStock(idProdus, idMagazin, qty);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/export")
    public ResponseEntity<String> exportStock(@RequestParam String format) {
        String exported = stocService.exportStock(format);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "text/plain")
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"stock." + format + "\"")
                .body(exported);
    }

    @DeleteMapping("/by-product/{idProdus}")
    public ResponseEntity<Void> deleteStocByProduct(@PathVariable int idProdus) {
        stocService.deleteByProduct(idProdus);
        return ResponseEntity.noContent().build();
    }

}
