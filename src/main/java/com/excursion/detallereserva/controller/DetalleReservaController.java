package com.excursion.detallereserva.controller;

import com.excursion.detallereserva.model.DetalleReserva;
import com.excursion.detallereserva.service.DetalleReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles-reserva")
public class DetalleReservaController {

    @Autowired
    private DetalleReservaService service;

    @GetMapping
    public List<DetalleReserva> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public DetalleReserva obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public void guardar(@RequestBody DetalleReserva d) {
        service.guardar(d);
    }

    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id, @RequestBody DetalleReserva d) {
        d.setIdDetalle(id);
        service.actualizar(d);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}