package pe.edu.continental.vetcita.dominio;

import java.math.BigDecimal;

public enum Especie {
    PERRO(new BigDecimal("60.00")),
    GATO(new BigDecimal("50.00")),
    AVE(new BigDecimal("45.00"));

    private final BigDecimal tarifaBase;

    Especie(BigDecimal tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public BigDecimal getTarifaBase() {
        return tarifaBase;
    }

    public static Especie desdeTexto(String textoEspecie) throws EspecieNoAtendidaException {
        if (textoEspecie == null || textoEspecie.isBlank()) {
            throw new EspecieNoAtendidaException(String.valueOf(textoEspecie));
        }
        try {
            return Especie.valueOf(textoEspecie.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new EspecieNoAtendidaException(textoEspecie);
        }
    }
}