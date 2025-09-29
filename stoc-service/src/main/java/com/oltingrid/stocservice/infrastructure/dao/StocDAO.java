package com.oltingrid.stocservice.infrastructure.dao;

import com.oltingrid.stocservice.domain.Stoc;
import com.oltingrid.stocservice.domain.contracts.IStocDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class StocDAO implements IStocDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public StocDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Stoc> stocRowMapper = new RowMapper<Stoc>() {
        @Override
        public Stoc mapRow(ResultSet rs, int rowNum) throws SQLException {
            Stoc s = new Stoc();
            s.setId_stoc(rs.getInt("id_stoc"));
            s.setIdProdus(rs.getInt("id_produs"));
            s.setIdMagazin(rs.getInt("id_magazin"));
            s.setCantitate(rs.getInt("cantitate"));
            return s;
        }
    };

    public Optional<Stoc> findByProdusAndMagazin(int idProdus, int idMagazin) {
        String sql = "SELECT * FROM stoc WHERE id_produs = ? AND id_magazin = ?";
        List<Stoc> results = jdbcTemplate.query(sql, new Object[]{idProdus, idMagazin}, stocRowMapper);
        return results.stream().findFirst();
    }

    public void updateByProdusAndMagazin(int idProdus, int idMagazin, int newQuantity) {
        String sql = "UPDATE stoc SET cantitate = ? WHERE id_produs = ? AND id_magazin = ?";
        jdbcTemplate.update(sql, newQuantity, idProdus, idMagazin);
    }


    public void add(Stoc s) {
        Optional<Stoc> existing = findByProdusAndMagazin(s.getIdProdus(), s.getIdMagazin());
        if (existing.isPresent()) {
            int newQuantity = existing.get().getCantitate() + s.getCantitate();
            updateByProdusAndMagazin(s.getIdProdus(), s.getIdMagazin(), newQuantity);
        } else {
            String sql = "INSERT INTO stoc (id_produs, id_magazin, cantitate) VALUES (?, ?, ?)";
            jdbcTemplate.update(sql, s.getIdProdus(), s.getIdMagazin(), s.getCantitate());
        }
    }


    @Override
    public void update(Stoc s) {
        String sql = "UPDATE stoc SET cantitate = ? WHERE id_stoc = ?";
        jdbcTemplate.update(sql, s.getCantitate(), s.getId_stoc());
    }

    @Override
    public void decrement(int idProdus, int idMagazin, int qty) {
        String sql = "UPDATE stoc SET cantitate = cantitate - ? WHERE id_produs = ? AND id_magazin = ?";
        jdbcTemplate.update(sql, qty, idProdus, idMagazin);
    }

    @Override
    public List<Stoc> getAll() {
        String sql = "SELECT * FROM stoc";
        return jdbcTemplate.query(sql, stocRowMapper);
    }

    @Override
    public List<Stoc> getByMagazin(int idMagazin) {
        String sql = "SELECT * FROM stoc WHERE id_magazin = ?";
        return jdbcTemplate.query(sql, stocRowMapper, idMagazin);
    }

    @Override
    public List<Stoc> getByProdus(int idProdus) {
        String sql = "SELECT * FROM stoc WHERE id_produs = ?";
        return jdbcTemplate.query(sql, stocRowMapper, idProdus);
    }


}
