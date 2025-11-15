package br.com.lanche;
import br.com.lanche.FormaGeometrica;

public class Circulo implements FormaGeometrica {
    private final double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}

