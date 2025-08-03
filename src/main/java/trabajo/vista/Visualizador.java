package com.trabajo.vista;

import com.trabajo.modelo.Grafo;
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Clase Visualizador
 * Se encarga de mostrar el grafo y resaltar los caminos calculados en una ventana gráfica.
 * Utiliza Swing para la interfaz y PanelGrafo para el dibujo personalizado.
 */
public class Visualizador {
    /**
     * Método para visualizar el grafo y los caminos en una ventana gráfica.
     * @param grafo El grafo de aldeas y caminos.
     * @param caminoDijkstra Camino más corto calculado por Dijkstra.
     * @param caminoBellman Camino de más víctimas calculado por Bellman-Ford.
     */
    public static void visualizar(Grafo grafo, List<Integer> caminoDijkstra, List<Integer> caminoBellman) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Visualización del Grafo"); // Ventana principal
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cierra la app al cerrar la ventana
            frame.setSize(800, 600); // Tamaño de la ventana
            frame.add(new PanelGrafo(grafo, caminoDijkstra, caminoBellman)); // Agrega el panel de dibujo
            frame.setVisible(true); // Muestra la ventana
        });
    }
}

/**
 * PanelGrafo
 * Panel personalizado para dibujar el grafo y resaltar los caminos.
 */
class PanelGrafo extends JPanel {
    private Grafo grafo; // Grafo a dibujar
    private List<Integer> caminoDijkstra; // Camino más corto
    private List<Integer> caminoBellman; // Camino de más víctimas

    /**
     * Constructor del panel de grafo.
     * @param grafo El grafo de aldeas y caminos.
     * @param caminoDijkstra Camino más corto.
     * @param caminoBellman Camino de más víctimas.
     */
    public PanelGrafo(Grafo grafo, List<Integer> caminoDijkstra, List<Integer> caminoBellman) {
        this.grafo = grafo;
        this.caminoDijkstra = caminoDijkstra;
        this.caminoBellman = caminoBellman;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int n = grafo.getNumNodos();
        int radio = 250;
        int centroX = getWidth() / 2;
        int centroY = getHeight() / 2;
        Point[] posiciones = new Point[n];
        for (int i = 0; i < n; i++) {
            double angulo = 2 * Math.PI * i / n;
            int x = (int) (centroX + radio * Math.cos(angulo));
            int y = (int) (centroY + radio * Math.sin(angulo));
            posiciones[i] = new Point(x, y);
        }
        // Dibujar aristas
        for (int u = 0; u < n; u++) {
            for (Grafo.Arista arista : grafo.getAdyacentes(u)) {
                int v = arista.destino;
                g.setColor(Color.LIGHT_GRAY);
                g.drawLine(posiciones[u].x, posiciones[u].y, posiciones[v].x, posiciones[v].y);
                // Etiqueta de distancia y víctimas
                int midX = (posiciones[u].x + posiciones[v].x) / 2;
                int midY = (posiciones[u].y + posiciones[v].y) / 2;
                g.setColor(Color.BLACK);
                g.drawString(arista.distancia + ", " + arista.victimas, midX, midY);
            }
        }
        // Resaltar camino Dijkstra
        if (caminoDijkstra != null) {
            g.setColor(Color.BLUE);
            for (int i = 1; i < caminoDijkstra.size(); i++) {
                int u = caminoDijkstra.get(i - 1);
                int v = caminoDijkstra.get(i);
                g.drawLine(posiciones[u].x, posiciones[u].y, posiciones[v].x, posiciones[v].y);
            }
        }
        // Resaltar camino Bellman-Ford
        if (caminoBellman != null) {
            g.setColor(Color.RED);
            for (int i = 1; i < caminoBellman.size(); i++) {
                int u = caminoBellman.get(i - 1);
                int v = caminoBellman.get(i);
                g.drawLine(posiciones[u].x, posiciones[u].y, posiciones[v].x, posiciones[v].y);
            }
        }
        // Dibujar nodos
        for (int i = 0; i < n; i++) {
            g.setColor(Color.WHITE);
            g.fillOval(posiciones[i].x - 20, posiciones[i].y - 20, 40, 40);
            g.setColor(Color.BLACK);
            g.drawOval(posiciones[i].x - 20, posiciones[i].y - 20, 40, 40);
            g.drawString(String.valueOf(i), posiciones[i].x - 5, posiciones[i].y + 5);
        }
    }
}
