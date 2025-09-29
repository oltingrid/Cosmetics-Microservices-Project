package com.oltingrid.magazineservice.service;

import com.oltingrid.magazineservice.infrastructure.dao.AlocareAngajatDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlocareAngajatService {

    private final AlocareAngajatDAO alocareAngajatDAO;

    @Autowired
    public AlocareAngajatService(AlocareAngajatDAO alocareAngajatDAO) {
        this.alocareAngajatDAO = alocareAngajatDAO;
    }

    public void deleteByUserId(int id_utilizator) {
        alocareAngajatDAO.deleteByUserId(id_utilizator);
    }
    public Integer getMagazinIdForUser(int id_utilizator) {
        return alocareAngajatDAO.getMagazinIdForUser(id_utilizator);
    }

}
