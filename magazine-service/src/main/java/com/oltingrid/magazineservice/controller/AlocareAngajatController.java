package com.oltingrid.magazineservice.controller;

import com.oltingrid.magazineservice.service.AlocareAngajatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alocari")
public class AlocareAngajatController {

    private final AlocareAngajatService alocareAngajatService;

    @Autowired
    public AlocareAngajatController(AlocareAngajatService alocareAngajatService) {
        this.alocareAngajatService = alocareAngajatService;
    }

    @DeleteMapping("/by-user/{id_utilizator}")
    public ResponseEntity<Void> deleteAllocationsByUser(@PathVariable int id_utilizator) {
        alocareAngajatService.deleteByUserId(id_utilizator);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/magazin-id/{id_utilizator}")
    public ResponseEntity<Integer> getMagazinIdForUser(@PathVariable int id_utilizator) {
        Integer magazinId = alocareAngajatService.getMagazinIdForUser(id_utilizator);
        if (magazinId != null) {
            return ResponseEntity.ok(magazinId);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
