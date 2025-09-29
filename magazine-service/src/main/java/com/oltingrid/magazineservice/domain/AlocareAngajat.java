package com.oltingrid.magazineservice.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "alocare_angajat")
public class AlocareAngajat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_alocare;

    private int id_utilizator;

    private int id_magazin;

    // Constructors
    public AlocareAngajat() {}

    public AlocareAngajat(int id_utilizator, int id_magazin) {
        this.id_utilizator = id_utilizator;
        this.id_magazin = id_magazin;
    }

    // Getters and Setters
    public int getId_alocare() {
        return id_alocare;
    }

    public void setId_alocare(int id_alocare) {
        this.id_alocare = id_alocare;
    }

    public int getId_utilizator() {
        return id_utilizator;
    }

    public void setId_utilizator(int id_utilizator) {
        this.id_utilizator = id_utilizator;
    }

    public int getId_magazin() {
        return id_magazin;
    }

    public void setId_magazin(int id_magazin) {
        this.id_magazin = id_magazin;
    }
}
