package org.example;

public class Circulo implements Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public Double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public Double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}