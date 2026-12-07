package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {
        if (n <= 3 && n >= 0) {
            Nivel nivel = new Nivel("", "", n);
            return nivel;
        }

        return null;
    }

    public static int getTotalNiveles() {
        return 0;
    }
}
