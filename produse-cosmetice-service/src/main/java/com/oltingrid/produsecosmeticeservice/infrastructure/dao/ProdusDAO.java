package com.oltingrid.produsecosmeticeservice.infrastructure.dao;

import com.oltingrid.produsecosmeticeservice.domain.Produs;
import com.oltingrid.produsecosmeticeservice.domain.contracts.IProdusDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class ProdusDAO implements IProdusDAO {

    private final JdbcTemplate jdbcTemplate;
    private final RestTemplate restTemplate;


    @Autowired
    public ProdusDAO(JdbcTemplate jdbcTemplate, RestTemplate restTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.restTemplate = restTemplate;
    }

    private RowMapper<Produs> getProdusRowMapper() {
        return (rs, rowNum) -> {
            Produs produs = new Produs();
            produs.setId_produs(rs.getInt("id_produs"));
            produs.setDenumire(rs.getString("denumire"));
            produs.setDescriere(rs.getString("descriere"));
            produs.setPretAchizitie(rs.getDouble("pret_achizitie"));
            produs.setPretVanzare(rs.getDouble("pret_vanzare"));
            produs.setProducatorNume(rs.getString("producator_nume"));
            produs.setTaraOrigine(rs.getString("tara_origine"));

            // Safely load images here using jdbcTemplate
            List<String> imagini = jdbcTemplate.queryForList(
                    "SELECT imagine_url FROM produs_imagini WHERE id_produs = ?",
                    String.class,
                    produs.getId_produs()
            );
            produs.setImagini(imagini);

            return produs;
        };
    }


    @Override
    public List<Produs> getAll() {
        String sql = "SELECT * FROM produse";
        return jdbcTemplate.query(sql, getProdusRowMapper());
    }

    @Override
    public List<Produs> getByDenumire(String denumire) {
        String sql = "SELECT * FROM produse WHERE denumire LIKE ?";
        return jdbcTemplate.query(sql, getProdusRowMapper(), "%" + denumire + "%");
    }

    @Override
    public void addOrUpdate(Produs produs) {
        Optional<Produs> existing = findByNameAndProducer(produs.getDenumire(), produs.getProducatorNume());
        if (existing.isPresent()) {
            // UPDATE instead of INSERT
            update(existing.get().getId_produs(), produs);
        } else {
            // INSERT new
            String sql = "INSERT INTO produse (denumire, descriere, pret_achizitie, pret_vanzare, producator_nume, tara_origine) VALUES (?, ?, ?, ?, ?, ?)";
            jdbcTemplate.update(sql,
                    produs.getDenumire(),
                    produs.getDescriere(),
                    produs.getPretAchizitie(),
                    produs.getPretVanzare(),
                    produs.getProducatorNume(),
                    produs.getTaraOrigine()
            );

            // Get new ID
            Integer id = jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);

            // Insert images
            if (id != null && produs.getImagini() != null) {
                for (String img : produs.getImagini()) {
                    jdbcTemplate.update("INSERT INTO produs_imagini (id_produs, imagine_url) VALUES (?, ?)", id, img);
                }
            }
        }
    }

    public Optional<Produs> findByNameAndProducer(String denumire, String producatorNume) {
        String sql = "SELECT * FROM produse WHERE denumire = ? AND producator_nume = ?";
        List<Produs> results = jdbcTemplate.query(sql, getProdusRowMapper(), denumire, producatorNume);
        return results.stream().findFirst();
    }

    @Override
    public void update(int id, Produs produs) {
        String sql = "UPDATE produse SET denumire = ?, descriere = ?, pret_achizitie = ?, pret_vanzare = ?, producator_nume = ?, tara_origine = ? WHERE id_produs = ?";
        jdbcTemplate.update(sql,
                produs.getDenumire(),
                produs.getDescriere(),
                produs.getPretAchizitie(),
                produs.getPretVanzare(),
                produs.getProducatorNume(),
                produs.getTaraOrigine(),
                id
        );

        // Replace images
        jdbcTemplate.update("DELETE FROM produs_imagini WHERE id_produs = ?", id);
        if (produs.getImagini() != null) {
            for (String img : produs.getImagini()) {
                jdbcTemplate.update("INSERT INTO produs_imagini (id_produs, imagine_url) VALUES (?, ?)", id, img);
            }
        }
    }

//    @Override
//    public void delete(int id) {
//        restTemplate.delete("http://localhost:8084/stoc/by-product/" + id);
//        jdbcTemplate.update("DELETE FROM produse WHERE id_produs = ?", id);
//    }

    @Override
    public void delete(int id) {
        try {
            restTemplate.delete("http://localhost:8084/stoc/by-product/" + id);
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() != HttpStatus.NOT_FOUND) {
                throw e;  // rethrow unexpected errors
            }
            // else ignore 404: no stoc entry to delete
        }

        jdbcTemplate.update("DELETE FROM produse WHERE id_produs = ?", id);
    }

    @Override
    public Optional<Produs> getById(int id) {
        String sql = "SELECT * FROM produse WHERE id_produs = ?";
        List<Produs> results = jdbcTemplate.query(sql, new Object[]{id}, getProdusRowMapper());
        if (results.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(results.get(0));
    }

}
