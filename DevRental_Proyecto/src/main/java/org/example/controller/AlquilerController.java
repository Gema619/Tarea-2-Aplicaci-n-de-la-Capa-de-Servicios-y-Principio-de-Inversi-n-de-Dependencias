package org.example.controller;

import org.example.modelo.Alquiler;
import org.example.modelo.Vehiculo;
import org.example.service.VehiculoService;

public class AlquilerController {

    private final VehiculoService service;

    public AlquilerController(VehiculoService service) {
        this.service = service;
    }

    public Alquiler registrar(String cliente, Vehiculo vehiculo, int dias) {
        return service.registrarAlquiler(cliente, vehiculo, dias);
    }
}
