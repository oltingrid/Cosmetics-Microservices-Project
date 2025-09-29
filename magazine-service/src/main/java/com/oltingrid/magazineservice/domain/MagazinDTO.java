package com.oltingrid.magazineservice.domain;

public class MagazinDTO {

    private String nume;
    private String adresa;
    private String oras;

    // Constructors
    public MagazinDTO() {}

    public MagazinDTO(String nume, String adresa, String oras) {
        this.nume = nume;
        this.adresa = adresa;
        this.oras = oras;
    }

    // Getters and Setters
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
