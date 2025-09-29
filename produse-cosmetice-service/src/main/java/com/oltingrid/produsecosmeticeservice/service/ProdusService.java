package com.oltingrid.produsecosmeticeservice.service;

import com.oltingrid.produsecosmeticeservice.domain.Produs;
import com.oltingrid.produsecosmeticeservice.domain.ProdusDTO;
import com.oltingrid.produsecosmeticeservice.domain.ProdusStatsDTO;
import com.oltingrid.produsecosmeticeservice.domain.contracts.IProdusDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.apache.poi.xwpf.usermodel.*;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ProdusService {

    private final IProdusDAO produsDAO;

    @Autowired
    public ProdusService(IProdusDAO produsDAO) {
        this.produsDAO = produsDAO;
    }

    public List<ProdusDTO> getAll() {
        return produsDAO.getAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProdusDTO> searchByDenumire(String denumire) {
        return produsDAO.getByDenumire(denumire).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public void addProdus(Produs produs) {
        produsDAO.addOrUpdate(produs);
    }

    public void updateProdus(int id, Produs produs) {
        produsDAO.update(id, produs);
    }

    public void deleteProdus(int id) {
        produsDAO.delete(id);
    }

    public List<Produs> getAllRaw() {
        return produsDAO.getAll();
    }

    private ProdusDTO toDTO(Produs p) {
        List<String> safeImagini = (p.getImagini() != null) ? p.getImagini() : new ArrayList<>();
        return new ProdusDTO(
                p.getId_produs(),
                p.getDenumire(),
                p.getDescriere(),
                p.getPretAchizitie(),
                p.getPretVanzare(),
                safeImagini,
                p.getProducatorNume(),
                p.getTaraOrigine()
        );
    }

    public ProdusDTO getById(int id) {
        Optional<Produs> optionalProdus = produsDAO.getById(id);
        return optionalProdus.map(this::toDTO).orElse(null);
    }

    public byte[] exportToCSV() {
        List<Produs> produse = produsDAO.getAll();
        StringBuilder csv = new StringBuilder("ID,Denumire,Descriere,Pret Achizitie,Pret Vanzare,Producator,Tara Origine\n");

        for (Produs p : produse) {
            csv.append(p.getId_produs()).append(",")
                    .append(p.getDenumire()).append(",")
                    .append(p.getDescriere()).append(",")
                    .append(p.getPretAchizitie()).append(",")
                    .append(p.getPretVanzare()).append(",")
                    .append(p.getProducatorNume()).append(",")
                    .append(p.getTaraOrigine()).append("\n");
        }

        return csv.toString().getBytes();
    }

    public byte[] exportToJSON() {
        try {
            List<Produs> produse = produsDAO.getAll();
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsBytes(produse);
        } catch (Exception e) {
            throw new RuntimeException("Eroare la export JSON", e);
        }
    }

    public byte[] exportToXML() {
        try {
            List<Produs> produse = produsDAO.getAll();
            XmlMapper mapper = new XmlMapper();
            return mapper.writeValueAsBytes(produse);
        } catch (Exception e) {
            throw new RuntimeException("Eroare la export XML", e);
        }
    }

    public byte[] exportToDOC() {
        try {
            List<Produs> produse = produsDAO.getAll();
            XWPFDocument doc = new XWPFDocument();
            XWPFTable table = doc.createTable();

            XWPFTableRow header = table.getRow(0);
            header.getCell(0).setText("Denumire");
            header.addNewTableCell().setText("Descriere");
            header.addNewTableCell().setText("Pret Achizitie");
            header.addNewTableCell().setText("Pret Vanzare");
            header.addNewTableCell().setText("Producator");
            header.addNewTableCell().setText("Tara Origine");

            for (Produs p : produse) {
                XWPFTableRow row = table.createRow();
                row.getCell(0).setText(p.getDenumire());
                row.getCell(1).setText(p.getDescriere());
                row.getCell(2).setText(String.valueOf(p.getPretAchizitie()));
                row.getCell(3).setText(String.valueOf(p.getPretVanzare()));
                row.getCell(4).setText(p.getProducatorNume());
                row.getCell(5).setText(p.getTaraOrigine());
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            doc.write(out);
            doc.close();
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Eroare la export DOC", e);
        }
    }

    public List<ProdusDTO> filterProduse(String producator, Double minPret, Double maxPret) {
        return produsDAO.getAll().stream()
                .filter(p -> producator == null || p.getProducatorNume().equalsIgnoreCase(producator))
                .filter(p -> minPret == null || p.getPretVanzare() >= minPret)
                .filter(p -> maxPret == null || p.getPretVanzare() <= maxPret)
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProdusStatsDTO getStatistics() {
        List<Produs> produse = produsDAO.getAll();

        int total = produse.size();
        double average = produse.stream().mapToDouble(Produs::getPretVanzare).average().orElse(0);
        double min = produse.stream().mapToDouble(Produs::getPretVanzare).min().orElse(0);
        double max = produse.stream().mapToDouble(Produs::getPretVanzare).max().orElse(0);
        Map<String, Long> byProducator = produse.stream()
                .collect(Collectors.groupingBy(Produs::getProducatorNume, Collectors.counting()));

        return new ProdusStatsDTO(total, average, min, max, byProducator);
    }
}
