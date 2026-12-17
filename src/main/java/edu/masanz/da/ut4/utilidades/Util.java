package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

import java.util.Scanner;

public class Util {

    public static Nivel generarNivel(int n) {
            //busco donde empiez la n
            int inicio = 0;
            for (int i = 0; i < n; i++) {
                inicio = Const.NIVELES.indexOf("---\n", inicio) + 4;
                // desde el inicio hasta ---\n +4 es lo char q ocupa
                // te dice el total de char del nivel (desde inicio)
            }

            //busco dónde termina ese nivel
            int fin = Const.NIVELES.indexOf("---\n", inicio); //dice el numero donde para
            if (fin == -1) { // si no esta (significa q es el tres y esta por fuera osea = -1)
                fin = Const.NIVELES.length(); // el fin es el final del mesnaje
            }

            String bloque = Const.NIVELES.substring(inicio, fin); //saco el mensaje desde el incio al fin

        //para sacar solo el titulo
            int salto = bloque.indexOf("\n"); // te guarda el lugar del saltos de linea (del bloque ya cortad0)
            String titulo = bloque.substring(0, salto); // guarda el titulo hasta el salto
            String nivelEscrito = bloque.substring(salto + 1); // guarda desde la n del primer salto al final

        return new Nivel(titulo,nivelEscrito,n);
        }


    public static int getTotalNiveles() {
        int numeroNivel = 1;
        int posicion = Const.NIVELES.indexOf("---\n");

        while (posicion != -1) {
            numeroNivel++;
            posicion = Const.NIVELES.indexOf("---\n", posicion + 1);
        }

        return numeroNivel;
    }
}