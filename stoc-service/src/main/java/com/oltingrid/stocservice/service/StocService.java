package com.oltingrid.stocservice.service;

import com.oltingrid.stocservice.domain.Stoc;
import com.oltingrid.stocservice.domain.StocDTO;
import com.oltingrid.stocservice.domain.contracts.IStocDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StocService {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    private final IStocDAO stocDAO;

    @Autowired
    public StocService(IStocDAO stocDAO) {
        this.stocDAO = stocDAO;
    }

    private StocDTO toDTO(Stoc s) {
        return new StocDTO(
                s.getIdProdus(),
                null,
                0.0,
                null,
                null,
                s.getIdMagazin(),
                null,
                s.getCantitate()
        );
    }

    public List<StocDTO> getAllStock() {
        return stocDAO.getAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<StocDTO> getStockForMagazin(int idMagazin) {
        return stocDAO.getByMagazin(idMagazin)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<StocDTO> getStockForProdus(int idProdus) {
        return stocDAO.getByProdus(idProdus)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public void addStock(Stoc s) {
        stocDAO.add(s);
    }

    public void updateStock(Stoc s) {
        stocDAO.update(s);
    }

    public void decrementStock(int idProdus, int idMagazin, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Quantity to decrement must be positive.");
        }
        stocDAO.decrement(idProdus, idMagazin, qty);
    }

    public String exportStockAsCSV() {
        List<Stoc> stockList = stocDAO.getAll();
        StringBuilder csv = new StringBuilder();
        csv.append("id_stoc,id_produs,id_magazin,cantitate\n");
        for (Stoc s : stockList) {
            csv.append(s.getId_stoc()).append(",")
                    .append(s.getIdProdus()).append(",")
                    .append(s.getIdMagazin()).append(",")
                    .append(s.getCantitate()).append("\n");
        }
        return csv.toString();
    }

    public String exportStockAsJSON() {
        try {
            List<Stoc> stockList = stocDAO.getAll();
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(stockList);
        } catch (Exception e) {
            throw new RuntimeException("Error exporting stock as JSON", e);
        }
    }

    public String exportStockAsXML() {
        try {
            List<Stoc> stockList = stocDAO.getAll();
            XmlMapper xmlMapper = new XmlMapper();
            return xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(stockList);
        } catch (Exception e) {
            throw new RuntimeException("Error exporting stock as XML", e);
        }
    }

    public String exportStockAsDoc() {
        StringBuilder doc = new StringBuilder();
        doc.append("STOCK REPORT\n\n");
        doc.append(String.format("%-10s %-10s %-10s %-10s\n", "ID_STOC", "ID_PRODUS", "ID_MAGAZIN", "CANTITATE"));
        doc.append("---------------------------------------------------\n");
        for (Stoc s : stocDAO.getAll()) {
            doc.append(String.format("%-10d %-10d %-10d %-10d\n",
                    s.getId_stoc(), s.getIdProdus(), s.getIdMagazin(), s.getCantitate()));
        }
        return doc.toString();
    }

    public String exportStock(String format) {
        switch (format.toLowerCase()) {
            case "csv":
                return exportStockAsCSV();
            case "json":
                return exportStockAsJSON();
            case "xml":
                return exportStockAsXML();
            case "doc":
                return exportStockAsDoc();
            default:
                throw new IllegalArgumentException("Unsupported export format: " + format);
        }
    }

    public void deleteByProduct(int idProdus) {
        jdbcTemplate.update("DELETE FROM stoc WHERE id_produs = ?", idProdus);
    }

}
