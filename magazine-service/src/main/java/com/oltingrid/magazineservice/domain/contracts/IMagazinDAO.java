package com.oltingrid.magazineservice.domain.contracts;

import com.oltingrid.magazineservice.domain.Magazin;
import java.util.List;

public interface IMagazinDAO {

    // Create a new magazin
    void create(Magazin magazin);

    // Get all magazin records
    List<Magazin> getAll();

    // Get magazin by id
    Magazin getById(int id);

    // Update magazin details
    void update(Magazin magazin);

    // Delete magazin by id
    void delete(int id);
}
