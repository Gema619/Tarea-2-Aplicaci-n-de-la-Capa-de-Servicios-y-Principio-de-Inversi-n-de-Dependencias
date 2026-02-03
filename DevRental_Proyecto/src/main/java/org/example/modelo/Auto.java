package org.example.modelo;

public class Auto extends Vehiculo {

    private int puertas;

    public Auto(String placa, String marca, double precioPorDia, int puertas) {
        super(placa, marca, precioPorDia);

        if (puertas <= 0)
            throw new IllegalArgumentException("Número de puertas inválido");

        this.puertas = puertas;
    }

    @Override
    public String getInfoDetallada() {
        return "Auto " + marca +
                " | Placa: " + placa +
                " | Puertas: " + puertas;
    }
}