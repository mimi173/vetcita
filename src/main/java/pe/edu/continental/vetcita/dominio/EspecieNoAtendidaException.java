package pe.edu.continental.vetcita.dominio;

public class EspecieNoAtendidaException extends CitaException {
    public EspecieNoAtendidaException(String especieRechazada) {
        super("Especie no atendida: '" + especieRechazada + "'. Solo se atienden PERRO, GATO y AVE.");
    }
}