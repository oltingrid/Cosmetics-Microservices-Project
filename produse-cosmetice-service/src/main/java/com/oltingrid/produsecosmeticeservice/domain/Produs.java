package com.oltingrid.produsecosmeticeservice.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "produse")
public class Produs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_produs;

    private String denumire;

    @Column(length = 1000)
    private String descriere;

    @Column(name = "pret_achizitie")
    private double pretAchizitie;

    @Column(name = "pret_vanzare")
    private double pretVanzare;

    // Store up to 3 image URLs as a JSON string
    @ElementCollection
    @CollectionTable(name = "produs_imagini", joinColumns = @JoinColumn(name = "id_produs"))
    @Column(name = "imagine_url")
    private List<String> imagini;

    @Column(name = "producator_nume")
    private String producatorNume;

    @Column(name = "tara_origine")
    private String taraOrigine;

    // Constructors
    public Produs() {}

    public Produs(String denumire, String descriere, double pretAchizitie, double pretVanzare,
                  List<String> imagini, String producatorNume, String taraOrigine) {
        this.denumire = denumire;
        this.descriere = descriere;
        this.pretAchizitie = pretAchizitie;
        this.pretVanzare = pretVanzare;
        this.imagini = imagini;
        this.producatorNume = producatorNume;
        this.taraOrigine = taraOrigine;
    }

    // Getters and setters
    public int getId_produs() {
        return id_produs;
    }

    public void setId_produs(int id_produs) {
        this.id_produs = id_produs;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public double getPretAchizitie() {
        return pretAchizitie;
    }

    public void setPretAchizitie(double pretAchizitie) {
        this.pretAchizitie = pretAchizitie;
    }

    public double getPretVanzare() {
        return pretVanzare;
    }

    public void setPretVanzare(double pretVanzare) {
        this.pretVanzare = pretVanzare;
    }

    public List<String> getImagini() {
        return imagini;
    }

    public void setImagini(List<String> imagini) {
        this.imagini = imagini;
    }

    public String getProducatorNume() {
        return producatorNume;
    }

    public void setProducatorNume(String producatorNume) {
        this.producatorNume = producatorNume;
    }

    public String getTaraOrigine() {
        return taraOrigine;
    }

    public void setTaraOrigine(String taraOrigine) {
        this.taraOrigine = taraOrigine;
    }
}
