package com.oltingrid.produsecosmeticeservice.domain;

import java.util.Map;

public class ProdusStatsDTO {
    private int total;
    private double averagePrice;
    private double minPrice;
    private double maxPrice;
    private Map<String, Long> countByProducator;

    public ProdusStatsDTO() {}

    public ProdusStatsDTO(int total, double averagePrice, double minPrice, double maxPrice, Map<String, Long> countByProducator) {
        this.total = total;
        this.averagePrice = averagePrice;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.countByProducator = countByProducator;
    }

    // Getters and setters
    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public double getAveragePrice() { return averagePrice; }
    public void setAveragePrice(double averagePrice) { this.averagePrice = averagePrice; }

    public double getMinPrice() { return minPrice; }
    public void setMinPrice(double minPrice) { this.minPrice = minPrice; }

    public double getMaxPrice() { return maxPrice; }
    public void setMaxPrice(double maxPrice) { this.maxPrice = maxPrice; }

    public Map<String, Long> getCountByProducator() { return countByProducator; }
    public void setCountByProducator(Map<String, Long> countByProducator) { this.countByProducator = countByProducator; }
}
