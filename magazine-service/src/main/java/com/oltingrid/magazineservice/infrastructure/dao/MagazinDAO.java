package com.oltingrid.magazineservice.infrastructure.dao;

import com.oltingrid.magazineservice.domain.Magazin;
import com.oltingrid.magazineservice.domain.contracts.IMagazinDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class MagazinDAO implements IMagazinDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public MagazinDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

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
    public void create(Magazin magazin) {
        String sql = "INSERT INTO magazin (nume, adresa, oras) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, magazin.getNume(), magazin.getAdresa(), magazin.getOras());
    }

    @Override
    public List<Magazin> getAll() {
        String sql = "SELECT * FROM magazin";
        return jdbcTemplate.query(sql, magazinRowMapper);
    }

    @Override
    public Magazin getById(int id) {
        String sql = "SELECT * FROM magazin WHERE id_magazin = ?";
        return jdbcTemplate.queryForObject(sql, magazinRowMapper, id);
    }

    @Override
    public void update(Magazin magazin) {
        String sql = "UPDATE magazin SET nume = ?, adresa = ?, oras = ? WHERE id_magazin = ?";
        jdbcTemplate.update(sql, magazin.getNume(), magazin.getAdresa(), magazin.getOras(), magazin.getId_magazin());
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM magazin WHERE id_magazin = ?";
        jdbcTemplate.update(sql, id);
    }
}
