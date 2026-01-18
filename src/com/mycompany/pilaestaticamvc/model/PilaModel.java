package com.mycompany.pilaestaticamvc.model;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class PilaModel {
    private final int[] arreglo;
    private int tope;
    private final int capacidad;

    // Constructor: Inicializa el arreglo estático
    public PilaModel(int capacidad) {
        this.capacidad = capacidad;
        this.arreglo = new int[capacidad];
        this.tope = -1; // -1 indica que la pila está vacía
    }

    // Insertar elemento (Push)
    public boolean push(int valor) {
        if (isFull()) {
            return false; // No se pudo insertar
        }
        arreglo[++tope] = valor;
        return true;
    }

    // Eliminar elemento (Pop)
    public int pop() {
        if (isEmpty()) {
            return -1; // Indicador de error o pila vacía
        }
        return arreglo[tope--];
    }

    // Ver el último elemento sin eliminarlo (Peek)
    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return arreglo[tope];
    }

    // Métodos auxiliares
    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean isFull() {
        return tope == capacidad - 1;
    }

    // Método para obtener el estado actual (para mostrarlo en la vista)
    public int[] getArregloActual() {
        // Retornamos una copia solo hasta el tope para visualizar
        int[] copia = new int[tope + 1];
        System.arraycopy(arreglo, 0, copia, 0, tope + 1);
        return copia;
    }
}