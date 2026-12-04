package pe.edu.continental.vetcita.dominio;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraCostoTest {

    private final CalculadoraCosto calculadora = new CalculadoraCosto();

    @Test
    void calcularTarifaBasePorEspecie() throws Exception {
        assertEquals(new BigDecimal("60.00"), calculadora.calcularCosto(Especie.PERRO, 10, false, 0));
        assertEquals(new BigDecimal("50.00"), calculadora.calcularCosto(Especie.GATO, 10, false, 0));
        assertEquals(new BigDecimal("45.00"), calculadora.calcularCosto(Especie.AVE, 10, false, 0));
    }

    @Test
    void aplicarRecargoPorUrgencia() throws Exception {
        // Gato base 50 + 40% urgencia (20) = 70.00
        assertEquals(new BigDecimal("70.00"), calculadora.calcularCosto(Especie.GATO, 10, true, 0));
    }

    @Test
    void aplicarDescuentoFronteraCuatroYCincoVisitas() throws Exception {
        // 4 visitas: sin descuento -> 60.00
        assertEquals(new BigDecimal("60.00"), calculadora.calcularCosto(Especie.PERRO, 10, false, 4));
        // 5 visitas: descuento S/ 10.00 -> 50.00
        assertEquals(new BigDecimal("50.00"), calculadora.calcularCosto(Especie.PERRO, 10, false, 5));
    }

    @Test
    void combinarUrgenciaYDescuento() throws Exception {
        // Perro base 60 + 40% urgencia (24) - 10 descuento = 74.00
        assertEquals(new BigDecimal("74.00"), calculadora.calcularCosto(Especie.PERRO, 10, true, 5));
    }

    @Test
    void validarLimitesDeHorario() throws Exception {
        // 07:00 -> fuera de horario
        assertThrows(HorarioNoAtendidoException.class, () ->
                calculadora.calcularCosto(Especie.PERRO, 7, false, 0));

        // 08:00 y 17:00 -> dentro de horario
        assertEquals(new BigDecimal("60.00"), calculadora.calcularCosto(Especie.PERRO, 8, false, 0));
        assertEquals(new BigDecimal("60.00"), calculadora.calcularCosto(Especie.PERRO, 17, false, 0));

        // 18:00 -> fuera de horario
        assertThrows(HorarioNoAtendidoException.class, () ->
                calculadora.calcularCosto(Especie.PERRO, 18, false, 0));
    }

    @Test
    void rechazarEspecieNoAtendida() {
        assertThrows(EspecieNoAtendidaException.class, () ->
                Especie.desdeTexto("CONEJO"));
    }

}