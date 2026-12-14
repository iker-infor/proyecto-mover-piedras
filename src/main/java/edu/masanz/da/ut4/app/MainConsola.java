package edu.masanz.da.ut4.app;

import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class MainConsola {

    public static void main(String[] args) {

        GUI.mostrarTitulo();
        GUI.mostrarMenu();

        Nivel nivel = Util.generarNivel(0);
        String accion = "";

        while (!accion.equals("0")) {
            GUI.mostrarMensaje("\nNivel " + (nivel.getNumNivel() + 1) + ": " + nivel.getTitulo());
            nivel.mostrarMapa();

            accion = GUI.pedirAccion();
            nivel.gestionarAccion(accion);

            if (nivel.estaTerminada()) {
                nivel.mostrarMapa();
                GUI.mostrarMensaje("Nivel completado!");

                if (nivel.getNumNivel() + 1 < Util.getTotalNiveles()) {
                    nivel.siguienteNivel();
                } else {
                    GUI.mostrarMensaje("Enhorabuena! Has completado todos los niveles");
                    accion = "0";
                }
            }
        }
    }
}
