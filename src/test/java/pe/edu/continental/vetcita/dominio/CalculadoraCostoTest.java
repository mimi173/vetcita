package pe.edu.continental.vetcita.dominio;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraCostoTest {

    private final CalculadoraCosto calculadora = new CalculadoraCosto();

    @Test
    void calcularCostoPerroUrgenteClienteFrecuente() throws Exception {
        // Hora 10:00 -> Base 60 + 40% urgencia (24) - 10 descuento = 74.00
        BigDecimal resultado = calculadora.calcularCosto(Especie.PERRO, 10, true, 5);
        assertEquals(new BigDecimal("74.00"), resultado);
    }

    @Test
    void rechazarCitaFueraDeHorario() {
        assertThrows(HorarioNoAtendidoException.class, () ->
                calculadora.calcularCosto(Especie.GATO, 20, false, 0)
        );
    }

    @Test
    void rechazarEspecieNoAtendida() {
        assertThrows(EspecieNoAtendidaException.class, () ->
                Especie.desdeTexto("CONEJO")
        );
    }
}