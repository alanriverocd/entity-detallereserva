package com.excursion.detallereserva.service;

import com.excursion.detallereserva.model.DetalleReserva;
import com.excursion.detallereserva.repository.DetalleReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleReservaService {

    @Autowired
    private DetalleReservaRepository repo;

    public List<DetalleReserva> listar() {
        return repo.findAll();
    }

    public DetalleReserva obtener(Long id) {
        return repo.findById(id);
    }

    public void guardar(DetalleReserva d) {
        repo.save(d);
    }

    public void actualizar(DetalleReserva d) {
        repo.update(d);
    }

    public void eliminar(Long id) {
        repo.delete(id);
    }
}