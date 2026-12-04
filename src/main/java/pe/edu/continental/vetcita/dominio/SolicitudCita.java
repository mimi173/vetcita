package pe.edu.continental.vetcita.dominio;

/**
 * Datos de una cita tal como los anota la recepcionista, todavía sin validar.
 * Es la entrada del método procesarLote de la Pregunta 1-B.
 *
 * @param mascota        nombre de la mascota
 * @param especie        especie en texto, por ejemplo "PERRO"; puede no ser una especie atendida
 * @param hora           hora de la cita, de 0 a 23
 * @param urgencia       verdadero si la cita es de urgencia
 * @param visitasPrevias visitas registradas antes de esta cita
 */
public record SolicitudCita(String mascota, String especie, int hora, boolean urgencia, int visitasPrevias) {
}
