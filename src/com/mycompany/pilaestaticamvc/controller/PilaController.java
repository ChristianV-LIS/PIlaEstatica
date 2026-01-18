package com.mycompany.pilaestaticamvc.controller;

import com.mycompany.pilaestaticamvc.model.PilaModel;
import com.mycompany.pilaestaticamvc.view.PilaView;

public class PilaController {

    private PilaModel modelo;
    private final PilaView vista;

    public PilaController(PilaView vista) {
        this.vista = vista;
    }

    public void iniciar() {
        boolean salir = false;

        while (!salir) {
            int opcionInicial = vista.tamañoMenu();

            switch (opcionInicial) {
                case 1:
                    int tamaño = vista.pedirTamaño();
                    modelo = new PilaModel(tamaño);
                    vista.mostrarMensaje("Capacidad: " + tamaño);
                    menuPila();
                    break;

                case 2:
                    vista.mostrarMensaje("Saliendo");
                    salir = true;
                    break;

                default:
                    vista.mostrarError("Opción no válida.");
            }
        }
    }

    private void menuPila() {
        boolean volver = false;

        while (!volver) {
            int opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1: // PUSH
                    if (modelo.isFull()) {
                        vista.mostrarError("Desbordamiento (Stack Overflow). La pila está llena.");
                    } else {
                        int valor = vista.pedirNumero();
                        modelo.push(valor);
                        vista.mostrarMensaje("Elemento insertado correctamente.");
                        vista.mostrarPila(modelo.getArregloActual());
                    }
                    break;

                case 2: // POP
                    if (modelo.isEmpty()) {
                        vista.mostrarError("Subdesbordamiento (Stack Underflow). La pila está vacía.");
                    } else {
                        int eliminado = modelo.pop();
                        vista.mostrarElemento("eliminado", eliminado);
                        vista.mostrarPila(modelo.getArregloActual());
                    }
                    break;

                case 3: // PEEK
                    if (modelo.isEmpty()) {
                        vista.mostrarMensaje("La pila está vacía.");
                    } else {
                        int tope = modelo.peek();
                        vista.mostrarElemento("en el tope", tope);
                    }
                    break;

                case 4: // MOSTRAR
                    vista.mostrarPila(modelo.getArregloActual());
                    break;

                case 5: // VOLVER AL MENÚ PRINCIPAL
                    volver = true;
                    break;

                default:
                    vista.mostrarError("Opción no válida.");
            }
        }
    }
}
