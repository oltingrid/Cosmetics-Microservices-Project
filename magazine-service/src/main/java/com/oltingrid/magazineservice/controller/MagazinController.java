package com.oltingrid.magazineservice.controller;

import com.oltingrid.magazineservice.domain.AlocareAngajat;
import com.oltingrid.magazineservice.domain.Magazin;
import com.oltingrid.magazineservice.domain.MagazinDTO;
import com.oltingrid.magazineservice.service.MagazinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/magazine")
public class MagazinController {

    private final MagazinService magazinService;

    @Autowired
    public MagazinController(MagazinService magazinService) {
        this.magazinService = magazinService;
    }

    // Magazin CRUD

    @PostMapping
    public void createMagazin(@RequestBody Magazin magazin) {
        magazinService.createMagazin(magazin);
    }

    @GetMapping
    public List<MagazinDTO> getAllMagazin() {
        return magazinService.getAllMagazin();
    }

    @GetMapping("/{id}")
    public MagazinDTO getMagazinById(@PathVariable int id) {
        return magazinService.getMagazinById(id);
    }

    @PutMapping("/{id}")
    public void updateMagazin(@PathVariable int id, @RequestBody Magazin magazin) {
        magazin.setId_magazin(id);
        magazinService.updateMagazin(magazin);
    }

    @DeleteMapping("/{id}")
    public void deleteMagazin(@PathVariable int id) {
        magazinService.deleteMagazin(id);
    }

    // Alocare endpoints

    @PostMapping("/assign")
    public void assignUserToMagazin(@RequestParam int id_utilizator, @RequestParam int id_magazin) {
        magazinService.assignUserToMagazin(id_utilizator, id_magazin);
    }

    @DeleteMapping("/assign")
    public void removeUserFromMagazin(@RequestParam int id_utilizator, @RequestParam int id_magazin) {
        magazinService.removeUserFromMagazin(id_utilizator, id_magazin);
    }

    @GetMapping("/assigned/{id_utilizator}")
    public List<MagazinDTO> getMagazinesForUser(@PathVariable int id_utilizator) {
        return magazinService.getMagazinesForUser(id_utilizator);
    }

    @GetMapping("/assignments/user/{id_utilizator}")
    public List<AlocareAngajat> getAssignmentsForUser(@PathVariable int id_utilizator) {
        return magazinService.getAssignmentsForUser(id_utilizator);
    }

    @GetMapping("/assignments/magazin/{id_magazin}")
    public List<AlocareAngajat> getAssignmentsForMagazin(@PathVariable int id_magazin) {
        return magazinService.getAssignmentsForMagazin(id_magazin);
    }
}
