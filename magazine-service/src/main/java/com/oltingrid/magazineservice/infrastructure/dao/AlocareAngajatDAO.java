package com.oltingrid.magazineservice.infrastructure.dao;

import com.oltingrid.magazineservice.domain.AlocareAngajat;
import com.oltingrid.magazineservice.domain.Magazin;
import com.oltingrid.magazineservice.domain.contracts.IAlocareAngajatDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AlocareAngajatDAO implements IAlocareAngajatDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AlocareAngajatDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private RowMapper<AlocareAngajat> alocareRowMapper = new RowMapper<AlocareAngajat>() {
        @Override
        public AlocareAngajat mapRow(ResultSet rs, int rowNum) throws SQLException {
            AlocareAngajat alocare = new AlocareAngajat();
            alocare.setId_alocare(rs.getInt("id_alocare"));
            alocare.setId_utilizator(rs.getInt("id_utilizator"));
            alocare.setId_magazin(rs.getInt("id_magazin"));
            return alocare;
        }
    };

    private RowMapper<Magazin> magazinRowMapper = new RowMapper<Magazin>() {
        @Override
        public Magazin mapRow(ResultSet rs, int rowNum) throws SQLException {
            Magazin magazin = new Magazin();
            magazin.setId_magazin(rs.getInt("id_magazin"));
            magazin.setNume(rs.getString("nume"));
            magazin.setAdresa(rs.getString("adresa"));
            magazin.setOras(rs.getString("oras"));
            return magazin;
        }
    };

    @Override
    public void assignUserToMagazin(int id_utilizator, int id_magazin) {
        String sql = "INSERT INTO alocare_angajat (id_utilizator, id_magazin) VALUES (?, ?)";
        jdbcTemplate.update(sql, id_utilizator, id_magazin);
    }

    @Override
    public void removeUserFromMagazin(int id_utilizator, int id_magazin) {
        String sql = "DELETE FROM alocare_angajat WHERE id_utilizator = ? AND id_magazin = ?";
        jdbcTemplate.update(sql, id_utilizator, id_magazin);
    }

    @Override
    public List<Magazin> getMagazinesForUser(int id_utilizator) {
        String sql = """
            SELECT m.* FROM magazin m
            JOIN alocare_angajat a ON m.id_magazin = a.id_magazin
            WHERE a.id_utilizator = ?
        """;
        return jdbcTemplate.query(sql, magazinRowMapper, id_utilizator);
    }

    @Override
    public List<AlocareAngajat> getAssignmentsForMagazin(int id_magazin) {
        String sql = "SELECT * FROM alocare_angajat WHERE id_magazin = ?";
        return jdbcTemplate.query(sql, alocareRowMapper, id_magazin);
    }

    @Override
    public List<AlocareAngajat> getAssignmentsForUser(int id_utilizator) {
        String sql = "SELECT * FROM alocare_angajat WHERE id_utilizator = ?";
        return jdbcTemplate.query(sql, alocareRowMapper, id_utilizator);
    }

    @Override
    public void deleteByUserId(int id_utilizator) {
        jdbcTemplate.update("DELETE FROM alocare_angajat WHERE id_utilizator = ?", id_utilizator);
    }

    @Override
    public Integer getMagazinIdForUser(int id_utilizator) {
        String sql = "SELECT id_magazin FROM alocare_angajat WHERE id_utilizator = ?";
        List<Integer> result = jdbcTemplate.queryForList(sql, Integer.class, id_utilizator);
        return result.isEmpty() ? null : result.get(0);
    }


}
