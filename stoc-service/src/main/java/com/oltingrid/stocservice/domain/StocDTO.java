package com.oltingrid.stocservice.domain;

public class StocDTO {

    private int idProdus;
    private String produsDenumire;
    private double produsPretVanzare;
    private String produsProducator;
    private String produsOrigine;

    private int idMagazin;
    private String magazinNume;

    private int cantitate;

    // Constructors
    public StocDTO() {
    }

    public StocDTO(int idProdus, String produsDenumire, double produsPretVanzare, String produsProducator,
                   String produsOrigine, int idMagazin, String magazinNume, int cantitate) {
        this.idProdus = idProdus;
        this.produsDenumire = produsDenumire;
        this.produsPretVanzare = produsPretVanzare;
        this.produsProducator = produsProducator;
        this.produsOrigine = produsOrigine;
        this.idMagazin = idMagazin;
        this.magazinNume = magazinNume;
        this.cantitate = cantitate;
    }

    // Getters and Setters
    public int getIdProdus() {
        return idProdus;
    }

    public void setIdProdus(int idProdus) {
        this.idProdus = idProdus;
    }

    public String getProdusDenumire() {
        return produsDenumire;
    }

    public void setProdusDenumire(String produsDenumire) {
        this.produsDenumire = produsDenumire;
    }

    public double getProdusPretVanzare() {
        return produsPretVanzare;
    }

    public void setProdusPretVanzare(double produsPretVanzare) {
        this.produsPretVanzare = produsPretVanzare;
    }

    public String getProdusProducator() {
        return produsProducator;
    }

    public void setProdusProducator(String produsProducator) {
        this.produsProducator = produsProducator;
    }

    public String getProdusOrigine() {
        return produsOrigine;
    }

    public void setProdusOrigine(String produsOrigine) {
        this.produsOrigine = produsOrigine;
    }

    public int getIdMagazin() {
        return idMagazin;
    }

    public void setIdMagazin(int idMagazin) {
        this.idMagazin = idMagazin;
    }

    public String getMagazinNume() {
        return magazinNume;
    }

    public void setMagazinNume(String magazinNume) {
        this.magazinNume = magazinNume;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }
}