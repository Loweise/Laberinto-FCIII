/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.laberinto;
import java.util.Scanner;
/**
 *
 * @author Angel
 */
public class Laberinto {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int opcion=0;
            String texto = cargaArchivo("laberinto.txt");
            LaberintoListas lab = new LaberintoListas(texto);
            
            
            if (texto == null) { 
                System.out.println("El archivo esta vacio");
                return;
            }
            System.out.println("Contenido del archivo:\n" + texto);
        
            
            do {
                
                System.out.println("Que desea hacer?");
                System.out.println("1.-Cargar laberinto");
                System.out.println("2.-Resolver laberinto con DFS");
                System.out.println("3.-Resolver laberinto con BFS");
                System.out.println("4.-Resolver laberinto con Dijkstra (camino más corto)");
                System.out.println("5.-Mostrar las tres soluciones");
                System.out.println("6.-Salir");
                try { 
                    opcion = sc.nextInt();
                    switch(opcion) {
                        case 1:
                            System.out.println("Que laberinto desea cargar?");
                            break;
                        case 2:
                            lab.DFS("E", "S");
                            break;
                        case 3:
                            lab.BFS("E", "S");
                            break;
                        case 4:
                            System.out.println(lab.caminoMasCorto("E", "S"));
                            break;
                        case 5:
                            System.out.println("DFS/////// ");
                            lab.DFS("E", "S");
                            System.out.println(" ");
                            System.out.println("BFS/////// ");
                            lab.BFS("E", "S");
                            System.out.println(" ");
                            System.out.println("Dijkstra//// ");
                            System.out.println(lab.caminoMasCorto("E", "S"));
                            System.out.println(" ");
                            break;
                        case 6:
                            System.out.println("Gracias por usar la app de laberinto!");
                            break;
                    }
                } catch (java.util.InputMismatchException e){
                    System.out.println("Ingrese una opcion valida");
                    sc.nextLine(); 
                } 
                
                
            } while (opcion!=6);
            
    }
    public static String cargaArchivo(String ruta) {
        String contenido = "";
        try {
            java.io.File archivo = new java.io.File(ruta);
            java.util.Scanner scanner = new java.util.Scanner(archivo);
            while (scanner.hasNextLine()) {
                contenido += scanner.nextLine() + "\n";
            }
            scanner.close();
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + ruta);
        }
        return contenido;
    }
}
