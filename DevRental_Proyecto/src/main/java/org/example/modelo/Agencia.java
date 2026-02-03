package org.example.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Agencia {

    private List<Vehiculo> inventario = new ArrayList<>();

    public Agencia() {
        inventario.add(new Auto("ABC-123", "Toyota", 35, 4));
        inventario.add(new Auto("XYZ-456", "Kia", 30, 4));
        inventario.add(new Auto("LMN-789", "Hyundai", 28, 4));
    }

    public List<Vehiculo> obtenerDisponibles() {
        return inventario.stream()
                .filter(Vehiculo::isDisponible)
                .collect(Collectors.toList());
    }
}
