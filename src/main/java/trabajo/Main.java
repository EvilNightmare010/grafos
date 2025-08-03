package com.trabajo;

import com.trabajo.modelo.Grafo;
import com.trabajo.algoritmos.Algoritmos;
import com.trabajo.vista.Visualizador;
import java.util.*;

/**
 * Clase principal Main
 * Orquesta la ejecución del programa: lectura de datos, ejecución de algoritmos y visualización.
 */
public class Main {
    public static void main(String[] args) {
        // Scanner para leer datos desde consola
        Scanner sc = new Scanner(System.in);
        // Mensajes explicativos y ejemplo de entrada para el usuario
        System.out.println("\nEjemplo de entrada:");
        System.out.println("7 8");
        System.out.println("0 1 4 3");
        System.out.println("0 2 2 0");
        System.out.println("1 3 5 5");
        System.out.println("2 3 8 5");
        System.out.println("2 4 10 1");
        System.out.println("3 5 2 4");
        System.out.println("5 6 3 0");
        System.out.println("4 5 2 4");
        System.out.println("\nFormato: n m");
        System.out.println("Luego m líneas: u v d c");
        System.out.println("Donde: u=nodo origen, v=nodo destino, d=distancia, c=victimas en v");
        System.out.println("\n¡Comencemos la aventura! Ingrese el número de nodos y caminos:");
        // Lectura del número de nodos y caminos
        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine();

        Grafo grafo = new Grafo(n);
        System.out.println("Ingrese los caminos en formato: u v d c");
        // Lectura de los caminos y creación del grafo
        for (int i = 0; i < m; i++) {
            System.out.print("Camino " + (i+1) + ": ");
            int u = sc.nextInt();
            int v = sc.nextInt();
            int d = sc.nextInt();
            int c = sc.nextInt();
            sc.nextLine();
            grafo.agregarArista(u, v, d, c);
        }

        System.out.println("\nIngrese el nodo de origen y el nodo de destino (guarida):");
        int origen = sc.nextInt();
        int destino = sc.nextInt();
        System.out.println("\nCalculando caminos mágicos y oscuros...\n");

        // Ejecutar Dijkstra
        Algoritmos.CaminoResultado dijkstraRes = Algoritmos.dijkstra(grafo, origen, destino);
        // Ejecutar Bellman-Ford adaptado
        Algoritmos.CaminoResultado bellmanRes = Algoritmos.bellmanFordMaxVictimas(grafo, origen, destino);

        // Colores ANSI para consola
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String RED = "\u001B[31m";
        final String CYAN = "\u001B[36m";
        final String YELLOW = "\u001B[33m";
        final String BOLD = "\u001B[1m";

        // Presentación en tabla con colores y bordes
        System.out.println("\n" + BOLD + CYAN + "╔════════════════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.printf(BOLD + CYAN + "║%-30s%-30s║\n" + RESET, "Dijkstra (Camino más corto)", "Bellman-Ford (Más víctimas)");
        System.out.println(BOLD + CYAN + "╠════════════════════════════════════════════════════════════════════════════╣" + RESET);
        System.out.printf(BLUE + "║%-30s" + RESET + RED + "%-30s" + RESET + CYAN + "║\n" + RESET, "Recorrido: " + dijkstraRes.camino, "Recorrido: " + bellmanRes.camino);
        System.out.printf(BLUE + "║%-30s" + RESET + RED + "%-30s" + RESET + CYAN + "║\n" + RESET, "Distancia: " + dijkstraRes.distancia, "Distancia: " + bellmanRes.distancia);
        System.out.printf(BLUE + "║%-30s" + RESET + RED + "%-30s" + RESET + CYAN + "║\n" + RESET, "Víctimas: " + dijkstraRes.victimas, "Víctimas: " + bellmanRes.victimas);
        System.out.println(BOLD + CYAN + "╚════════════════════════════════════════════════════════════════════════════╝" + RESET + "\n");

        System.out.println("¡Visualizando el mapa de aldeas y caminos! Se abrirá una ventana gráfica...");
        Visualizador.visualizar(grafo, dijkstraRes.camino, bellmanRes.camino);
    }
}
