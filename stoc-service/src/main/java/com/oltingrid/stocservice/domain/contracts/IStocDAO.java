package com.oltingrid.stocservice.domain.contracts;

import com.oltingrid.stocservice.domain.Stoc;
import java.util.List;

public interface IStocDAO {

    // CRUD operations
    void add(Stoc s);
    void update(Stoc s);

    // Decrement stock when selling
    void decrement(int idProdus, int idMagazin, int qty);

    // Queries
    List<Stoc> getAll();
    List<Stoc> getByMagazin(int idMagazin);
    List<Stoc> getByProdus(int idProdus);
}
