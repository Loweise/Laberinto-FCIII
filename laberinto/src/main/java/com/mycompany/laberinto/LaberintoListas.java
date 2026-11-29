/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laberinto;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Angel
 */
public class LaberintoListas {
    




    private ArrayList<Nodos> nodos;
    public int cantVueltasBFS;
    public int cantVueltasDFS;

    public LaberintoListas(String texto) {
        creaListaVertices(texto);
        agregaAristas(texto);
    }
    
    private int obtenerIndiceNodo(Nodos objetivo) {
    if (objetivo == null) {
        return -1;
    }
    for (int i = 0; i < nodos.size(); i++) {
        if (nodos.get(i) == objetivo || nodos.get(i).getNombre().equals(objetivo.getNombre())) {
            return i;
        }
    }
    return -1;
}

    private String limpiarLineaArista(String linea) {
        String arista = linea.trim();
        if (arista.startsWith("{") || arista.startsWith("}") || arista.startsWith("//") || arista.isEmpty()) {
            return "";
        }
        if (arista.startsWith("graph ")) {
            return "";
        }
        int etiqueta = arista.indexOf('[');
        if (etiqueta >= 0) {
            arista = arista.substring(0, etiqueta);
        }
        return arista.replace(";", "").trim();
    }

    private void creaListaVertices(String texto) {
        String[] lineas = texto.split("\\R");
        nodos = new ArrayList<>();
        for (String linea : lineas) {
            String arista = limpiarLineaArista(linea);
            if (arista.isEmpty()) continue;

            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                agregarVertice(extremos[0].trim());
                agregarVertice(extremos[1].trim());
            } else {
                // Soporta nodos declarados solos, por ejemplo: S [label="S"]
                agregarVertice(arista);
            }
        }
    }

    private void agregarVertice(String nombre) {
        if (nombre.isEmpty() || obtenerNodoPorNombre(nombre) != null) {
            return;
        }
        nodos.add(new Nodos(nombre));
    }

    public void display() {
        for (Nodos nodo : nodos) {
            nodo.display();
        }
    }

    private int extraerPeso(String linea) {
        Matcher matcher = Pattern.compile("label\\s*=\\s*\"?(-?\\d+)\"?").matcher(linea);
        if (matcher.find()) {
            try {
                return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException e) {
                System.out.println("Error al convertir el peso a entero: " + matcher.group(1));
            }
        }
        return 0;
    }

    private void agregaAristas(String texto) {
        String[] lineas = texto.split("\\R");
        for (String linea : lineas) {
            int peso = extraerPeso(linea);
            String arista = limpiarLineaArista(linea);
            if (arista.isEmpty()) continue;

            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                Nodos nodo1 = obtenerNodoPorNombre(extremos[0].trim());
                Nodos nodo2 = obtenerNodoPorNombre(extremos[1].trim());
                if (nodo1 != null && nodo2 != null) {
                    nodo1.agregarAdyacente(nodo2, peso);
                    nodo2.agregarAdyacente(nodo1, peso); // Grafo no dirigido
                }
            }
        }
    }

    private void reiniciarVisitados() {
        for (Nodos nodo : nodos) {
            nodo.setVisitado(false);
        }
    }

    public Nodos obtenerNodoPorNombre(String nombre) {
        for (Nodos nodo : nodos) {
            if (nodo.getNombre().equals(nombre)) {
                return nodo;
            }
        }
        return null;
    }

    public void DFS(String verticeInicial, String verticeFinal) {
        reiniciarVisitados();
        Nodos nodoInicial = obtenerNodoPorNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoPorNombre(verticeFinal);

        if (nodoInicial == null || nodoFinal == null) {
            System.out.println("Uno o ambos vértices no existen en el grafo.");
            return;
        }

        System.out.println("Recorrido DFS desde " + verticeInicial + " hasta " + verticeFinal + ":");
        Stack<Nodos> stack = new Stack<>();
        stack.push(nodoInicial);
        int cantVueltas = 0;

        while (!stack.isEmpty()) {
            cantVueltas++;
            Nodos nodoActual = stack.pop();
            if (!nodoActual.isVisitado()) {
                nodoActual.setVisitado(true);
                System.out.print(nodoActual.getNombre() + " ");
                if (nodoActual.getNombre().equals(nodoFinal.getNombre())) {
                    System.out.println("\nSe ha alcanzado el vértice final.");
                    System.out.println("Cantidad de vueltas = " + cantVueltas);
                    cantVueltasDFS = cantVueltas;
                    return;
                }
                for (Nodos vecino : nodoActual.getAdyacentes()) {
                    if (!vecino.isVisitado()) {
                        stack.push(vecino);
                    }
                }
            }
        }
        cantVueltasDFS = cantVueltas;
    }

    public void BFS(String verticeInicial, String verticeFinal) {
        reiniciarVisitados();
        Nodos nodoInicial = obtenerNodoPorNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoPorNombre(verticeFinal);

        if (nodoInicial == null || nodoFinal == null) {
            System.out.println("Uno o ambos vértices no existen en el grafo.");
            return;
        }

        System.out.println("Recorrido BFS desde " + verticeInicial + " hasta " + verticeFinal + ":");
        Queue<Nodos> queue = new LinkedList<>();
        ArrayList<String> pathWay = new ArrayList<>();
        queue.add(nodoInicial);
        int cantVueltas = 0;
        Nodos nodoActual = null;
        while (!queue.isEmpty()) {
            cantVueltas++;
            Nodos nodoViejo = nodoActual;
            nodoActual = queue.poll();
            pathWay.add(" ("+obtenerIndiceNodo(nodoViejo)+ "), ("+obtenerIndiceNodo(nodoActual)+") -");
            
            if (!nodoActual.isVisitado()) {
                nodoActual.setVisitado(true);
                System.out.print(nodoActual.getNombre() + " ");
                if (nodoActual.getNombre().equals(nodoFinal.getNombre())) {
                    System.out.println("\nSe ha alcanzado el vértice final.");
                    System.out.println("Cantidad de vueltas = " + cantVueltas);
                    cantVueltasBFS = cantVueltas;
                    return;
                }
                for (Nodos vecino : nodoActual.getAdyacentes()) {
                    if (!vecino.isVisitado()) {
                        queue.add(vecino);
                    }
                }
            }
        }
        for (String paso : pathWay) {
            System.out.println(paso);
        }
        
        cantVueltasBFS = cantVueltas;
    }
    
       public String caminoMasCorto(String verticeInicial, String verticeFinal) {
            Nodos nodoInicial = obtenerNodoPorNombre(verticeInicial);
            Nodos nodoDestino = obtenerNodoPorNombre(verticeFinal);

            if (nodoInicial == null || nodoDestino == null) {
                return "Uno o ambos vértices no existen en el grafo.";
            }

            int numVertices = nodos.size();
            int indiceInicio = obtenerIndiceNodo(nodoInicial);
            int indiceDestino = obtenerIndiceNodo(nodoDestino);

            int[] distancia = new int[numVertices];
            int[] anterior = new int[numVertices];
            boolean[] definitivo = new boolean[numVertices];

            java.util.Arrays.fill(distancia, Integer.MAX_VALUE);
            java.util.Arrays.fill(anterior, -1);
            distancia[indiceInicio] = 0;

            for (int paso = 0; paso < numVertices; paso++) {
                int actual = -1;
                for (int i = 0; i < numVertices; i++) {
                    if (!definitivo[i] && distancia[i] != Integer.MAX_VALUE
                            && (actual == -1 || distancia[i] < distancia[actual])) {
                        actual = i;
                    }
                }

                if (actual == -1 || actual == indiceDestino) {
                    break;
                }

                definitivo[actual] = true;
                Nodos nodoActual = nodos.get(actual);

                for (Nodos vecino : nodoActual.getAdyacentes()) {
                    int indiceVecino = obtenerIndiceNodo(vecino);
                    if (indiceVecino == -1 || definitivo[indiceVecino]) {
                        continue;
                    }

                    int peso = nodoActual.getPesoArista(vecino);
                    if (peso >= 0 && distancia[actual] != Integer.MAX_VALUE
                            && distancia[actual] <= Integer.MAX_VALUE - peso) {
                        int nuevaDistancia = distancia[actual] + peso;
                        if (nuevaDistancia < distancia[indiceVecino]) {
                            distancia[indiceVecino] = nuevaDistancia;
                            anterior[indiceVecino] = actual;
                        }
                    }
                }
            }

            if (distancia[indiceDestino] == Integer.MAX_VALUE) {
                return "No existe un camino entre " + verticeInicial + " y " + verticeFinal + ".";
            }

            java.util.LinkedList<String> camino = new java.util.LinkedList<>();
            for (int actual = indiceDestino; actual != -1; actual = anterior[actual]) {
                camino.addFirst(nodos.get(actual).getNombre());
            }

            return "Camino más corto: " + String.join(" -> ", camino)
                    + " (costo total: " + distancia[indiceDestino] + ")";
     }
   }


