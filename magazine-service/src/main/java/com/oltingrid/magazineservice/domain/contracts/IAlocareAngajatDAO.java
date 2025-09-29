package com.oltingrid.magazineservice.domain.contracts;

import com.oltingrid.magazineservice.domain.AlocareAngajat;
import com.oltingrid.magazineservice.domain.Magazin;
import java.util.List;

public interface IAlocareAngajatDAO {

    // Assign user to magazin
    void assignUserToMagazin(int id_utilizator, int id_magazin);

    // Remove user-magazin assignment
    void removeUserFromMagazin(int id_utilizator, int id_magazin);

    Integer getMagazinIdForUser(int id_utilizator);

    // Get all magazines assigned to a user
    List<Magazin> getMagazinesForUser(int id_utilizator);

    // (Optional) Get all assignments for a magazin
    List<AlocareAngajat> getAssignmentsForMagazin(int id_magazin);

    // (Optional) Get all assignments for a user
    List<AlocareAngajat> getAssignmentsForUser(int id_utilizator);
    void deleteByUserId(int id_utilizator);
}
