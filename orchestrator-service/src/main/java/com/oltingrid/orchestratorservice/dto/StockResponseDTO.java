package com.oltingrid.orchestratorservice.dto;

import java.util.List;

public class StockResponseDTO {
    private int idProdus;
    private String produsDenumire;
    private double produsPretAchizitie;

    private double produsPretVanzare;
    private String produsProducator;
    private String produsOrigine;

    private int idMagazin;
    private String magazinNume;

    private int cantitate;
    private List<String> imagini;


    // Constructors
    public StockResponseDTO() {}

    public StockResponseDTO(int idProdus, String produsDenumire, double produsPretAchizitie, double produsPretVanzare,
                            String produsProducator, String produsOrigine,
                            int idMagazin, String magazinNume, int cantitate, List<String> imagini) {
        this.idProdus = idProdus;
        this.produsDenumire = produsDenumire;
        this.produsPretAchizitie = produsPretAchizitie;
        this.produsPretVanzare = produsPretVanzare;
        this.produsProducator = produsProducator;
        this.produsOrigine = produsOrigine;
        this.idMagazin = idMagazin;
        this.magazinNume = magazinNume;
        this.cantitate = cantitate;
        this.imagini = imagini;
    }

    public double getProdusPretAchizitie() {
        return produsPretAchizitie;
    }

    public void setProdusPretAchizitie(double produsPretAchizitie) {
        this.produsPretAchizitie = produsPretAchizitie;
    }

    public List<String> getImagini() { return imagini; }
    public void setImagini(List<String> imagini) { this.imagini = imagini; }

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
