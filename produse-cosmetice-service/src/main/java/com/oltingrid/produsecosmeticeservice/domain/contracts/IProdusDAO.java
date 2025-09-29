package com.oltingrid.produsecosmeticeservice.domain.contracts;

import com.oltingrid.produsecosmeticeservice.domain.Produs;

import java.util.List;
import java.util.Optional;

public interface IProdusDAO {

    List<Produs> getAll();

    List<Produs> getByDenumire(String denumire);

    void addOrUpdate(Produs produs);

    void update(int id, Produs produs);

    void delete(int id);
    Optional<Produs> getById(int id);

}
