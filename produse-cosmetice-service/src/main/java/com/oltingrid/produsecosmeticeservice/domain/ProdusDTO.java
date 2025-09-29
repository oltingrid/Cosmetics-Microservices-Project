package com.oltingrid.produsecosmeticeservice.domain;

import java.util.List;

public class ProdusDTO {

    private int id_produs;
    private String denumire;
    private String descriere;
    private double pretAchizitie;
    private double pretVanzare;
    private List<String> imagini;
    private String producatorNume;
    private String taraOrigine;

    // Constructors
    public ProdusDTO() {}

    public ProdusDTO(int id_produs, String denumire, String descriere, double pretAchizitie, double pretVanzare,
                     List<String> imagini, String producatorNume, String taraOrigine) {
        this.id_produs = id_produs;
        this.denumire = denumire;
        this.descriere = descriere;
        this.pretAchizitie = pretAchizitie;
        this.pretVanzare = pretVanzare;
        this.imagini = imagini;
        this.producatorNume = producatorNume;
        this.taraOrigine = taraOrigine;
    }

    // Getters and setters


    public double getPretAchizitie() {
        return pretAchizitie;
    }

    public void setPretAchizitie(double pretAchizitie) {
        this.pretAchizitie = pretAchizitie;
    }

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
