package com.trabajo.modelo;

import java.util.*;

/**
 * Clase Grafo
 * Representa el grafo de aldeas y caminos usando listas de adyacencia.
 */
public class Grafo {
    /**
     * Clase interna Arista
     * Representa un camino entre dos nodos del grafo.
     * destino: nodo al que lleva la arista.
     * distancia: peso o longitud del camino.
     * victimas: cantidad de víctimas en el nodo destino.
     */
    public static class Arista {
        public int destino;    // Nodo destino de la arista
        public int distancia;  // Distancia o peso del camino
        public int victimas;   // Víctimas en el nodo destino
        public Arista(int destino, int distancia, int victimas) {
            this.destino = destino;
            this.distancia = distancia;
            this.victimas = victimas;
        }
    }

    private int n; // Número total de nodos en el grafo
    private List<List<Arista>> adj; // Lista de adyacencia: cada nodo tiene una lista de aristas salientes

    /**
     * Constructor del grafo
     * @param n Número de nodos
     */
    public Grafo(int n) {
        this.n = n;
        adj = new ArrayList<>(); // Inicializa la lista de adyacencia
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>()); // Crea una lista vacía de aristas para cada nodo
        }
    }

    /**
     * Agrega una arista al grafo
     * @param u Nodo de origen
     * @param v Nodo de destino
     * @param distancia Peso del camino
     * @param victimas Víctimas en el nodo destino
     */
    public void agregarArista(int u, int v, int distancia, int victimas) {
        adj.get(u).add(new Arista(v, distancia, victimas));
    }

    public List<Arista> getAdyacentes(int u) {
        return adj.get(u);
    }

    public int getNumNodos() {
        return n;
    }
}
