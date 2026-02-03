package org.example.service;

import org.example.modelo.Alquiler;
import org.example.modelo.Vehiculo;
import org.example.repository.mongo.MongoVehiculoRepository;
import org.example.repositoryI.IVehiculoRepository;

public class VehiculoService {

    private final IVehiculoRepository repository;

    // Inyección de dependencias (DIP)
    public VehiculoService(MongoVehiculoRepository repository) {
        this.repository = (IVehiculoRepository) repository;
    }

    public Alquiler registrarAlquiler(String cliente, Vehiculo vehiculo, int dias) {

        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("Cliente obligatorio");
        }

        if (vehiculo == null) {
            throw new IllegalArgumentException("Vehículo obligatorio");
        }

        if (dias <= 0) {
            throw new IllegalArgumentException("Los días deben ser mayores a cero");
        }

        Alquiler alquiler = new Alquiler(cliente, vehiculo, dias);

        repository.guardarAlquiler(alquiler);

        return alquiler;
    }
}

