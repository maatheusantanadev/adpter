package br.com.lanche;

public class Main {
    public static void main(String[] args) {

        Quadrado quadrado = new Quadrado(10);

        FormaGeometrica quadradoAdaptadoParaCirculo = new QuadradoParaCirculo(quadrado);

        System.out.println("=== Teste do Adapter Quadrado -> Círculo ===");
        System.out.println("Lado do quadrado: " + quadrado.getLado());
        System.out.println("Área do quadrado: " + quadrado.calcularArea());

        System.out.println("Raio considerado (metade do lado): " + (quadrado.getLado() / 2));
        System.out.println("Área do círculo (via Adapter): " + quadradoAdaptadoParaCirculo.calcularArea());
    }
}
