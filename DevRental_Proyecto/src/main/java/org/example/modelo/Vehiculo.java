package org.example.modelo;

public abstract class Vehiculo implements Facturable {

    protected String placa;
    protected String marca;
    protected double precioPorDia;
    protected boolean disponible;

    public Vehiculo(String placa, String marca, double precioPorDia) {
        if (placa == null || placa.isBlank())
            throw new IllegalArgumentException("Placa inválida");
        if (precioPorDia <= 0)
            throw new IllegalArgumentException("Precio inválido");

        this.placa = placa;
        this.marca = marca;
        this.precioPorDia = precioPorDia;
        this.disponible = true;
    }

    public abstract String getInfoDetallada();

    @Override
    public double calcularCostoTotal(int dias) {
        if (dias <= 0)
            throw new IllegalArgumentException("Los días deben ser mayores a cero");
        return dias * precioPorDia;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void alquilar() {
        if (!disponible)
            throw new IllegalStateException("Vehículo no disponible");
        disponible = false;
    }

    @Override
    public String toString() {
        return marca + " | " + placa + (disponible ? "" : " (NO DISP.)");
    }
}