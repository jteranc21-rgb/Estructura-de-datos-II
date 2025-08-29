
package newpackage;

import java.util.*;

public class GrafoLista {
    private final HashMap<String, List<String>> grafo;

    public GrafoLista() {
        grafo = new HashMap<>();
    }

    // Método para agregar un vértice al grafo
    public void agregarVertice(String vertice) {
        grafo.putIfAbsent(vertice, new ArrayList<>());
    }

    // Método para agregar una arista (bidireccional)
    public void agregarArista(String origen, String destino) {
        agregarVertice(origen);
        agregarVertice(destino);

        grafo.get(origen).add(destino);
        grafo.get(destino).add(origen);
    }

    // Método para mostrar el grafo
    public void mostrarGrafo() {
        for (String vertice : grafo.keySet()) {
            System.out.println(vertice + " -> " + grafo.get(vertice));
        }
    }

    // Método main para probar el grafo
    public static void main(String[] args) {
        GrafoLista grafo = new GrafoLista();

        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");

        grafo.mostrarGrafo();
    }
}