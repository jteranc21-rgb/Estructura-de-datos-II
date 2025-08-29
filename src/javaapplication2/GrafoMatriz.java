
package javaapplication2;
import java.util.*;

public class GrafoMatriz {
    private final List<String> vertices; // Lista de vértices
    private int[][] matrizAdyacencia; // Matriz de adyacencia
    private final int capacidadInicial = 10;

    public GrafoMatriz() {
        vertices = new ArrayList<>();
        matrizAdyacencia = new int[capacidadInicial][capacidadInicial];
    }

    // Agrega un vértice si no existe
    public void agregarVertice(String vertice) {
        if (!vertices.contains(vertice)) {
            vertices.add(vertice);
            if (vertices.size() > matrizAdyacencia.length) {
                expandirMatriz();
            }
        }
    }

    // Agrega una arista entre dos vértices
    public void agregarArista(String origen, String destino) {
        agregarVertice(origen);
        agregarVertice(destino);

        int i = vertices.indexOf(origen);
        int j = vertices.indexOf(destino);

        matrizAdyacencia[i][j] = 1;
        matrizAdyacencia[j][i] = 1; // Arista bidireccional
    }

    // Expande la matriz de adyacencia si se necesitan más vértices
    private void expandirMatriz() {
        int nuevoTam = matrizAdyacencia.length * 2;
        int[][] nuevaMatriz = new int[nuevoTam][nuevoTam];

        for (int i = 0; i < matrizAdyacencia.length; i++) {
            for (int j = 0; j < matrizAdyacencia.length; j++) {
                nuevaMatriz[i][j] = matrizAdyacencia[i][j];
            }
        }

        matrizAdyacencia = nuevaMatriz;
    }

    // Muestra la matriz de adyacencia en consola
    public void mostrarMatriz() {
        System.out.print("   ");
        for (String v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println();

        for (int i = 0; i < vertices.size(); i++) {
            System.out.print(vertices.get(i) + "  ");
            for (int j = 0; j < vertices.size(); j++) {
                System.out.print(matrizAdyacencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Método main para probar el grafo
    public static void main(String[] args) {
        GrafoMatriz grafo = new GrafoMatriz();

        grafo.agregarArista("A", "B");
        grafo.agregarArista("B", "C");
        grafo.agregarArista("C", "D");
        grafo.agregarArista("D", "A");

        grafo.mostrarMatriz();
    }
}