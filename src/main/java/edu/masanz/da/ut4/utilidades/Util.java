package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

import java.util.Scanner;

public class Util {

    public static Nivel generarNivel(int n) {
    int nivelActual= 0;
    String titulo  = "";
    String nivelEscrito = "";

        for (int i = 0; i < Const.NIVELES.length(); i++) {
            if (Const.NIVELES.substring(i, i + 1).equals("-")){
                nivelAct ual++;
            }

        }
        if (nivelActual == 1){
            titulo = "Primer empuje";
        }else if (nivelActual == 2){
            titulo= "Dos entregas";
        }else {
            titulo= "Tres caminos";
        }
        return new Nivel(titulo, nivelEscrito, nivelActual);
    }

    public static int getTotalNiveles() {
        int totalNiveles = 1; // Siempre empiezo con el nivel 1

        for (int i = 0; i < Const.NIVELES.length() -3 ; i++) { // -3 las tres ultimas lettras
            String nivelTroceado = Const.NIVELES.substring(i, i + 3);
            if (nivelTroceado.equals("---")) {
                totalNiveles++; // Cada vez que lee "---", sumamos 1 nivel
            }
        }


    return 0;
    }
}