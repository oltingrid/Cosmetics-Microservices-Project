package com.oltingrid.magazineservice.service;

import com.oltingrid.magazineservice.domain.Magazin;
import com.oltingrid.magazineservice.domain.AlocareAngajat;
import com.oltingrid.magazineservice.domain.MagazinDTO;
import com.oltingrid.magazineservice.domain.contracts.IMagazinDAO;
import com.oltingrid.magazineservice.domain.contracts.IAlocareAngajatDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MagazinService {

    private final IMagazinDAO magazinDAO;
    private final IAlocareAngajatDAO alocareAngajatDAO;

    @Autowired
    public MagazinService(IMagazinDAO magazinDAO, IAlocareAngajatDAO alocareAngajatDAO) {
        this.magazinDAO = magazinDAO;
        this.alocareAngajatDAO = alocareAngajatDAO;
    }

    private MagazinDTO toDTO(Magazin magazin) {
        return new MagazinDTO(magazin.getNume(), magazin.getAdresa(), magazin.getOras());
    }

    // Magazin CRUD
    public void createMagazin(Magazin magazin) {
        magazinDAO.create(magazin);
    }

    public List<MagazinDTO> getAllMagazin() {
        return magazinDAO.getAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public MagazinDTO getMagazinById(int id) {
        Magazin magazin = magazinDAO.getById(id);
        return toDTO(magazin);
    }

    public void updateMagazin(Magazin magazin) {
        magazinDAO.update(magazin);
    }

    public void deleteMagazin(int id) {
        magazinDAO.delete(id);
    }

    // Alocare operations
    public void assignUserToMagazin(int id_utilizator, int id_magazin) {
        alocareAngajatDAO.assignUserToMagazin(id_utilizator, id_magazin);
    }

    public void removeUserFromMagazin(int id_utilizator, int id_magazin) {
        alocareAngajatDAO.removeUserFromMagazin(id_utilizator, id_magazin);
    }

    public List<MagazinDTO> getMagazinesForUser(int id_utilizator) {
        return alocareAngajatDAO.getMagazinesForUser(id_utilizator)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<AlocareAngajat> getAssignmentsForUser(int id_utilizator) {
        return alocareAngajatDAO.getAssignmentsForUser(id_utilizator);
    }

    public List<AlocareAngajat> getAssignmentsForMagazin(int id_magazin) {
        return alocareAngajatDAO.getAssignmentsForMagazin(id_magazin);
    }
}
