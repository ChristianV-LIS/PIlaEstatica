package com.mycompany.pilaestaticamvc;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import com.mycompany.pilaestaticamvc.controller.PilaController;
import com.mycompany.pilaestaticamvc.view.PilaView;

/**
 *
 * @author jgomez
 */
public class PilaEstaticaMVC {

    public static void main(String[] args) {

        PilaView vista = new PilaView();

        PilaController controlador = new PilaController(vista);

        controlador.iniciar();
    }
}
