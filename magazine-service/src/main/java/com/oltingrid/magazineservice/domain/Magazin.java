package com.oltingrid.magazineservice.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "magazin")
public class Magazin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_magazin;

    private String nume;

    private String adresa;

    private String oras;

    // Constructors
    public Magazin() {}

    public Magazin(String nume, String adresa, String oras) {
        this.nume = nume;
        this.adresa = adresa;
        this.oras = oras;
    }

    // Getters and Setters
    public int getId_magazin() {
        return id_magazin;
    }

    public void setId_magazin(int id_magazin) {
        this.id_magazin = id_magazin;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getOras() {
        return oras;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }
}
