package com.excursion.detallereserva.repository;

import com.excursion.detallereserva.model.DetalleReserva;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DetalleReservaRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public List<DetalleReserva> findAll() {
        return jdbc.query("SELECT * FROM TBL_DETALLE_RESERVA", (rs, rowNum) -> {
            DetalleReserva d = new DetalleReserva();
            d.setIdDetalle(rs.getLong("ID_DETALLE"));
            d.setIdReserva(rs.getLong("ID_RESERVA"));
            d.setIdAsiento(rs.getLong("ID_ASIENTO"));
            d.setPrecioUnitario(rs.getDouble("PRECIO_UNITARIO"));
            return d;
        });
    }

    public DetalleReserva findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM TBL_DETALLE_RESERVA WHERE ID_DETALLE = ?",
            new Object[]{id},
            (rs, rowNum) -> {
                DetalleReserva d = new DetalleReserva();
                d.setIdDetalle(rs.getLong("ID_DETALLE"));
                d.setIdReserva(rs.getLong("ID_RESERVA"));
                d.setIdAsiento(rs.getLong("ID_ASIENTO"));
                d.setPrecioUnitario(rs.getDouble("PRECIO_UNITARIO"));
                return d;
            });
    }

    public void save(DetalleReserva d) {
        jdbc.update("INSERT INTO TBL_DETALLE_RESERVA (ID_RESERVA, ID_ASIENTO, PRECIO_UNITARIO) VALUES (?, ?, ?)",
            d.getIdReserva(), d.getIdAsiento(), d.getPrecioUnitario());
    }

    public void update(DetalleReserva d) {
        jdbc.update("UPDATE TBL_DETALLE_RESERVA SET ID_RESERVA = ?, ID_ASIENTO = ?, PRECIO_UNITARIO = ? WHERE ID_DETALLE = ?",
            d.getIdReserva(), d.getIdAsiento(), d.getPrecioUnitario(), d.getIdDetalle());
    }

    public void delete(Long id) {
        jdbc.update("DELETE FROM TBL_DETALLE_RESERVA WHERE ID_DETALLE = ?", id);
    }
}