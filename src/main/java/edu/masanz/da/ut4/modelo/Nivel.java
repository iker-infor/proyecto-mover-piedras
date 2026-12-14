package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.numNivel = numNivel;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;
        this.personaje = buscarPersonaje();
        if (personaje == null){
            throw new RuntimeException();
        }

    }

    public Personaje buscarPersonaje() {
        int filas = getFilas();
        int columnas = getColumnas();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (Const.JUGADOR.equals(obtenerCasilla(i, j))) {
                    return new Personaje(i, j);
                }
            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        if (!contiene(fila, columna)) {
            return null;
        } //si no lo contiene null

        int inicioFila = 0;
        for (int i = 0; i < fila; i++) {
            inicioFila = nivelActual.indexOf("\n", inicioFila) + 1; //calcula desde el inico hasta el \n y suma uno para entrar en la siguiente linea
        }

        int posicion = inicioFila + columna; // inicio fila es el primer punto de cada fila
        return nivelActual.substring(posicion, posicion + 1);
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
        if (!contiene(fila, columna) || casilla == null || casilla.length() != 1) { //si no contine,null, o mas de un char return
            return;
        }
        int indice = fila * (getColumnas() + 1) + columna; // la fila por toda las colum+1 (osea inicio) + la posi de la columna
        nivelActual = nivelActual.substring(0, indice) + casilla + nivelActual.substring(indice + 1);
        // Corta tod0 desde antes de la casilla, cambia la casilla, y pega el resto del mapa

    }

    public boolean contiene(int fila, int columna) {
        return fila >= 0 && fila < getFilas() && columna >= 0 && columna < getColumnas();
    }

    public int getFilas() {
        int filas = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n') {
                filas++;
            }
        }
        return filas;
    }

    public int getColumnas() {
        int salto = nivelActual.indexOf('\n'); // te calcula los puntos hasta el \n y asi cuenta las colums
        if (salto == -1) {
            return nivelActual.length();
        }
        return salto;
    }

    public boolean estaTerminada() {
        return !nivelActual.contains(Const.PIEDRA);
    }

    public boolean mover(String accion) {
        if (accion == null || estaTerminada()) {
            return false;
        }

        int siguienteFila = 0;
        int siguienteCol = 0;

        switch (accion) {
            case "W" -> siguienteFila = -1;
            case "S" -> siguienteFila = 1;
            case "A" -> siguienteCol = -1;
            case "D" -> siguienteCol = 1;
            default -> {
                return false;
            }
        }

        int filaActual = personaje.getFila();
        int colActual = personaje.getColumna();
        int nuevaFila = filaActual + siguienteFila;
        int nuevaCol = colActual + siguienteCol;

        if (!contiene(nuevaFila, nuevaCol)) { // si no esta out
            return false;
        }

        String casillaNueva = obtenerCasilla(nuevaFila, nuevaCol);

        // Casilla nueva libre
        if (Const.LIBRE.equals(casillaNueva)) {
            modificarCasilla(filaActual, colActual, Const.LIBRE);
            modificarCasilla(nuevaFila, nuevaCol, Const.JUGADOR);
            personaje.setFila(nuevaFila);
            personaje.setColumna(nuevaCol);
            return true;
        }

        // Casilla nueva con piedra sin colocar
        if (Const.PIEDRA.equals(casillaNueva)) {
            int filaPiedra = nuevaFila + siguienteFila;
            int colPiedra = nuevaCol + siguienteCol;

            if (!contiene(filaPiedra, colPiedra)) {
                return false;
            }

            String casillaPiedra = obtenerCasilla(filaPiedra, colPiedra);

            if (Const.LIBRE.equals(casillaPiedra) || Const.DESTINO.equals(casillaPiedra)) {
                String simboloPiedra = Const.DESTINO.equals(casillaPiedra) ? Const.COLOCADA : Const.PIEDRA;

                modificarCasilla(filaPiedra, colPiedra, simboloPiedra);
                modificarCasilla(nuevaFila, nuevaCol, Const.JUGADOR);
                modificarCasilla(filaActual, colActual, Const.LIBRE);

                personaje.setFila(nuevaFila);
                personaje.setColumna(nuevaCol);
                return true;
            }
        }

        // Cualquier otro caso (destino vacío, piedra colocada o bloqueo) se rechaza
        return false;
    }



    public void mostrarMapa() {
        GUI.nuevaLinea();
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                GUI.mostrarCasilla(obtenerCasilla(i, j));
            }
            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {
        if (accion == null || accion.equals("0")) {
            return;
        }

        if (accion.equals("W") || accion.equals("A") || accion.equals("S") || accion.equals("D")) {
            if (mover(accion)) {
                GUI.mostrarMensaje("Te has desplazado a la fila " + personaje.getFila() + ", columna " + personaje.getColumna() + ".");
            }
        } else {
            GUI.mostrarMensaje("Acción no disponible.");
        }
    }

    public void reiniciar() {
        this.nivelActual = this.nivelInicial;
        this.personaje = buscarPersonaje();
    }

    public void siguienteNivel() {
        Nivel siguiente = Util.generarNivel(this.numNivel + 1);
        this.titulo = siguiente.titulo;
        this.numNivel = siguiente.numNivel;
        this.nivelInicial = siguiente.nivelInicial;
        this.nivelActual = siguiente.nivelActual;
        this.personaje = siguiente.personaje;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
