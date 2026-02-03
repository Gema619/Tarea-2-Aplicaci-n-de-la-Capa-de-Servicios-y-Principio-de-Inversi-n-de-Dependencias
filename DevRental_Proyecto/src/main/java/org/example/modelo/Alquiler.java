package org.example.modelo;

import java.time.LocalDateTime;

public class Alquiler {

    private String cliente;
    private Vehiculo vehiculo;
    private int dias;
    private double total;
    private LocalDateTime fecha;

    public Alquiler(String cliente, Vehiculo vehiculo, int dias) {
        if (cliente == null || cliente.isBlank())
            throw new IllegalArgumentException("Cliente obligatorio");
        if (vehiculo == null)
            throw new IllegalArgumentException("Vehículo obligatorio");

        this.cliente = cliente.trim();
        this.vehiculo = vehiculo;
        this.dias = dias;
        this.total = vehiculo.calcularCostoTotal(dias);
        this.fecha = LocalDateTime.now();

        vehiculo.alquilar();
    }

    public String getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public int getDias() { return dias; }
    public double getTotal() { return total; }
    public LocalDateTime getFecha() { return fecha; }
}
