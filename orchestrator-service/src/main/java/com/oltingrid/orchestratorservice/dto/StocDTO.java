package com.oltingrid.orchestratorservice.dto;

public class StocDTO {
    private int idProdus;
    private int idMagazin;
    private int cantitate;

    public StocDTO() {}

    public StocDTO(int idProdus, int idMagazin, int cantitate) {
        this.idProdus = idProdus;
        this.idMagazin = idMagazin;
        this.cantitate = cantitate;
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
