package pe.edu.continental.vetcita.dominio;

public class HorarioNoAtendidoException extends CitaException {
    public HorarioNoAtendidoException(int horaRechazada) {
        super(String.format("Horario no atendido: %02d:00. El horario de atención es de 08:00 a 17:00 inclusive.", horaRechazada));
    }
}
