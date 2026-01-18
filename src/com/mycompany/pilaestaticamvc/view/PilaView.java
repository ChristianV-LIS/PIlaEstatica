package com.mycompany.pilaestaticamvc.view;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jgomez
 */
import java.util.Scanner;

public class PilaView {
    private final Scanner scanner;

    public PilaView() {
        this.scanner = new Scanner(System.in);
    }

    public int tamañoMenu() {
        System.out.println("\n--- TAMAÑO DE LA PILA (MVC) ---");
        System.out.println("1. Insertar tamaño de la pila");
        System.out.println("2. Salir");
        System.out.print("Seleccione una opción: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int pedirTamaño() {
        System.out.print("Ingrese el tamaño de la pila: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("! Error: Ingrese un número válido.");
            return 0;
        }
    }

    public int mostrarMenu() {
        System.out.println("\n--- GESTIÓN DE PILA (MVC) ---");
        System.out.println("1. Insertar (Push)");
        System.out.println("2. Eliminar (Pop)");
        System.out.println("3. Ver tope (Peek)");
        System.out.println("4. Mostrar Pila Completa");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
        
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Pedir un número al usuario
    public int pedirNumero() {
        System.out.print("Ingrese el número a insertar: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("! Error: Ingrese un número válido.");
            return 0; 
        }
    }

    // Métodos para mostrar mensajes de estado
    public void mostrarMensaje(String mensaje) {
        System.out.println(">> " + mensaje);
    }

    public void mostrarError(String error) {
        System.out.println("!! ERROR: " + error);
    }

    public void mostrarElemento(String accion, int elemento) {
        System.out.println(">> Elemento " + accion + ": [" + elemento + "]");
    }

    // Visualizar la pila gráficamente
    public void mostrarPila(int[] elementos) {
        if (elementos.length == 0) {
            System.out.println(">> La pila está vacía [ ].");
            return;
        }
        System.out.print(">> Estado de la Pila (Base -> Tope): [ ");
        for (int num : elementos) {
            System.out.print(num + " ");
        }
        System.out.println("]");
    }
}