package br.com.lanche;

public class QuadradoParaCirculo implements br.com.lanche.FormaGeometrica {

    private final br.com.lanche.Quadrado quadrado;

    public QuadradoParaCirculo(br.com.lanche.Quadrado quadrado) {
        this.quadrado = quadrado;
    }

    @Override
    public double calcularArea() {
        double lado = quadrado.getLado();
        double raio = lado / 2;

        return Math.PI * raio * raio;
    }
}
