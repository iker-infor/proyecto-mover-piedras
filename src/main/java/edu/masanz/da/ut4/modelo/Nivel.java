package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private String nivelEscri;
    private int numNivel= 0;


    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.nivelEscri = nivel;
        this.numNivel = numNivel;
    }

    public Personaje buscarPersonaje() {
        int filas = getFilas();
        int columnas = getColumnas();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if ()

            }

        }


        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
    }

    public boolean contiene(int fila, int columna) {
        return false;
    }

    public int getFilas() {
        return 0;
    }

    public int getColumnas() {
        return 0;
    }

    public boolean estaTerminada() {
        return false;
    }

    public boolean mover(String accion) {
        return false;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return null;
    }

    public void reiniciar() {
    }

    public void siguienteNivel() {
        numNivel++;
    }

    public int getNumNivel() {
        return 0;
    }

    public String getNivelInicial() {
        return null;
    }
}
