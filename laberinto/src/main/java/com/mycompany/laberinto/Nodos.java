/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laberinto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author Angel
 */
public class Nodos {
    private String nombre;
    private ArrayList<Nodos> adyacentes;
    private Map<Nodos, Integer> pesosAristas;
    private boolean visitado;

    public Nodos(String nombre) {
        this.nombre = nombre;
        this.visitado = false;
        this.adyacentes = new ArrayList<>();
        this.pesosAristas = new HashMap<>();
    }

    public void agregarAdyacente(Nodos nodo, int peso) {
        if (!pesosAristas.containsKey(nodo)) {
            adyacentes.add(nodo);
        }
        pesosAristas.put(nodo, peso);
    }

    public int getPesoArista(Nodos destino) {
        return pesosAristas.getOrDefault(destino, 0);
    }

    public void display() {
        System.out.print(nombre);
        System.out.print(" | Adyacentes: ");
        for (Nodos nodo : adyacentes) {
            System.out.print(nodo.nombre + ": " + pesosAristas.get(nodo) + " ");
        }
        System.out.println();
    }

    public void setVisitado(boolean visitado) {
        this.visitado = visitado;
    }

    public boolean isVisitado() {
        return visitado;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Nodos> getAdyacentes() {
        return adyacentes;
    }
}

