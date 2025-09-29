package com.oltingrid.stocservice.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "stoc")
public class Stoc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_stoc;

    @Column(name = "id_produs")
    private int idProdus;

    @Column(name = "id_magazin")
    private int idMagazin;

    @Column(name = "cantitate")
    private int cantitate;

    // Constructors
    public Stoc() {
    }

    public Stoc(int idProdus, int idMagazin, int cantitate) {
        this.idProdus = idProdus;
        this.idMagazin = idMagazin;
        this.cantitate = cantitate;
    }

    // Getters and Setters
    public int getId_stoc() {
        return id_stoc;
    }

    public void setId_stoc(int id_stoc) {
        this.id_stoc = id_stoc;
    }

    public int getIdProdus() {
        return idProdus;
    }

    public void setIdProdus(int idProdus) {
        this.idProdus = idProdus;
    }

    public int getIdMagazin() {
        return idMagazin;
    }

    public void setIdMagazin(int idMagazin) {
        this.idMagazin = idMagazin;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }
}
