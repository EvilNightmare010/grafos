package com.trabajo.algoritmos;

import com.trabajo.modelo.Grafo;
import java.util.*;

/**
 * Clase Algoritmos
 * Contiene los métodos para encontrar caminos en el grafo usando Dijkstra y Bellman-Ford adaptado.
 */
public class Algoritmos {
    /**
     * Clase interna para almacenar el resultado de los algoritmos.
     * camino: lista de nodos recorridos.
     * distancia: suma de las distancias del camino.
     * victimas: suma de víctimas recolectadas en el camino.
     */
    public static class CaminoResultado {
        public List<Integer> camino;
        public int distancia;
        public int victimas;
        public CaminoResultado(List<Integer> camino, int distancia, int victimas) {
            this.camino = camino;
            this.distancia = distancia;
            this.victimas = victimas;
        }
    }

    /**
     * Algoritmo de Dijkstra para encontrar el camino más corto entre dos nodos.
     * @param grafo El grafo de aldeas y caminos.
     * @param origen Nodo de inicio.
     * @param destino Nodo de destino (guarida).
     * @return CaminoResultado con el camino más corto, distancia total y víctimas recolectadas.
     */
    public static CaminoResultado dijkstra(Grafo grafo, int origen, int destino) {
        int n = grafo.getNumNodos(); // Número de nodos
        int[] dist = new int[n]; // dist[i]: distancia mínima desde origen a i
        int[] prev = new int[n]; // prev[i]: nodo anterior en el camino más corto a i
        boolean[] visitado = new boolean[n]; // visitado[i]: si el nodo i ya fue procesado
        Arrays.fill(dist, Integer.MAX_VALUE); // Inicializa todas las distancias como infinito
        Arrays.fill(prev, -1); // Inicializa todos los previos como -1
        dist[origen] = 0; // La distancia al origen es 0
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1])); // Cola de prioridad por distancia
        pq.add(new int[]{origen, 0}); // Agrega el nodo de origen a la cola
        while (!pq.isEmpty()) {
            int[] actual = pq.poll();
            int u = actual[0];
            if (visitado[u]) continue;
            visitado[u] = true;
            for (Grafo.Arista arista : grafo.getAdyacentes(u)) {
                int v = arista.destino;
                int peso = arista.distancia;
                if (dist[u] + peso < dist[v]) {
                    dist[v] = dist[u] + peso;
                    prev[v] = u;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }
        // Reconstruir camino y contar víctimas
        List<Integer> camino = new ArrayList<>();
        int actual = destino;
        int totalVictimas = 0;
        Set<Integer> visitados = new HashSet<>();
        while (actual != -1) {
            camino.add(0, actual);
            visitados.add(actual);
            actual = prev[actual];
        }
        // Sumar víctimas solo la primera vez que se visita el nodo
        for (int i = 1; i < camino.size(); i++) {
            int u = camino.get(i-1);
            int v = camino.get(i);
            for (Grafo.Arista arista : grafo.getAdyacentes(u)) {
                if (arista.destino == v) {
                    totalVictimas += arista.victimas;
                    break;
                }
            }
        }
        return new CaminoResultado(camino, dist[destino], totalVictimas);
    }

    // Bellman-Ford adaptado para maximizar víctimas
    public static CaminoResultado bellmanFordMaxVictimas(Grafo grafo, int origen, int destino) {
        int n = grafo.getNumNodos();
        int[] dist = new int[n];
        int[] victimas = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(victimas, 0);
        Arrays.fill(prev, -1);
        dist[origen] = 0;
        victimas[origen] = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int u = 0; u < n; u++) {
                for (Grafo.Arista arista : grafo.getAdyacentes(u)) {
                    int v = arista.destino;
                    int peso = arista.distancia;
                    int vict = arista.victimas;
                    if (dist[u] != Integer.MAX_VALUE && dist[u] + peso < dist[v]) {
                        dist[v] = dist[u] + peso;
                        victimas[v] = victimas[u] + vict;
                        prev[v] = u;
                    } else if (dist[u] != Integer.MAX_VALUE && dist[u] + peso == dist[v] && victimas[u] + vict > victimas[v]) {
                        victimas[v] = victimas[u] + vict;
                        prev[v] = u;
                    }
                }
            }
        }
        // Reconstruir camino
        List<Integer> camino = new ArrayList<>();
        int actual = destino;
        while (actual != -1) {
            camino.add(0, actual);
            actual = prev[actual];
        }
        return new CaminoResultado(camino, dist[destino], victimas[destino]);
    }
}
