package pe.edu.continental.vetcita.legado;

/**
 * Código heredado que se refactoriza en la Pregunta 1.
 * No lo modifique: sirve como referencia para comparar resultados.
 */
public final class CalculadoraLegada {

    private CalculadoraLegada() {
    }

    public static double proc(String e, int h, boolean u, int n) {
        if (h < 8 || h > 17) {
            return -1;
        }
        double c = 0;
        if (e.equals("PERRO")) {
            c = 60;
        } else if (e.equals("GATO")) {
            c = 50;
        } else if (e.equals("AVE")) {
            c = 45;
        } else {
            return -2;
        }
        if (u) {
            c = c + c * 0.40;
        }
        if (n >= 5) {
            c = c - 10;
        }
        return c;
    }
    // e = especie   h = hora (0 a 23)   u = urgencia   n = visitas previas
}
