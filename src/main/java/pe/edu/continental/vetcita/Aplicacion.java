package pe.edu.continental.vetcita;

import pe.edu.continental.vetcita.dominio.CalculadoraCosto;
import pe.edu.continental.vetcita.dominio.SolicitudCita;
import java.util.List;

public class Aplicacion {
    public static void main(String[] args) {
        CalculadoraCosto calculadora = new CalculadoraCosto();

        List<SolicitudCita> lote = List.of(
                new SolicitudCita("Max", "PERRO", 9, false, 2),       // Aceptada: S/ 60.00
                new SolicitudCita("Michi", "GATO", 11, true, 6),      // Aceptada (urgencia + desc): S/ 60.00
                new SolicitudCita("Piolín", "AVE", 17, false, 0),     // Aceptada: S/ 45.00
                new SolicitudCita("Bugs", "CONEJO", 10, false, 1),    // Rechazada: EspecieNoAtendidaException
                new SolicitudCita("Rocky", "PERRO", 19, true, 3),     // Rechazada: HorarioNoAtendidoException
                new SolicitudCita("Luna", "GATO", 8, false, 5)        // Aceptada (desc): S/ 40.00
        );

        String resumen = calculadora.procesarLote(lote);
        System.out.println(resumen);
    }
}