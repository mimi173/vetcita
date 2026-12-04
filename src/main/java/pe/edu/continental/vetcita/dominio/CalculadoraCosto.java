package pe.edu.continental.vetcita.dominio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CalculadoraCosto {

    private static final int HORA_APERTURA = 8;
    private static final int HORA_CIERRE = 17;
    private static final BigDecimal PORCENTAJE_RECARGO_URGENCIA = new BigDecimal("0.40");
    private static final int MINIMO_VISITAS_CLIENTE_FRECUENTE = 5;
    private static final BigDecimal DESCUENTO_CLIENTE_FRECUENTE = new BigDecimal("10.00");

    public BigDecimal calcularCosto(Especie especie, int horaCita, boolean esUrgencia, int visitasPrevias)
            throws HorarioNoAtendidoException, EspecieNoAtendidaException {
        validarParametros(especie, horaCita, visitasPrevias);

        BigDecimal costoTotal = especie.getTarifaBase();
        costoTotal = aplicarRecargoUrgencia(costoTotal, esUrgencia);
        costoTotal = aplicarDescuentoClienteFrecuente(costoTotal, visitasPrevias);

        return costoTotal.setScale(2, RoundingMode.HALF_UP);
    }

    public String procesarLote(List<SolicitudCita> solicitudes) {
        List<String> aceptadas = new ArrayList<>();
        List<String> rechazadas = new ArrayList<>();
        BigDecimal montoTotal = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

        for (SolicitudCita solicitud : solicitudes) {
            try {
                Especie especieValida = Especie.desdeTexto(solicitud.especie());
                BigDecimal costo = calcularCosto(
                        especieValida,
                        solicitud.hora(),
                        solicitud.urgencia(),
                        solicitud.visitasPrevias()
                );
                montoTotal = montoTotal.add(costo);
                aceptadas.add(String.format("- %s (%s, %02d:00) -> S/ %.2f",
                        solicitud.mascota(), especieValida, solicitud.hora(), costo));
            } catch (CitaException e) {
                rechazadas.add(String.format("- %s -> Motivo: %s",
                        solicitud.mascota(), e.getMessage()));
            }
        }

        String resumen = construirResumen(aceptadas, rechazadas, montoTotal);
        guardarResumenEnArchivo(resumen, "resumen-citas.txt");
        return resumen;
    }

    private void validarParametros(Especie especie, int horaCita, int visitasPrevias)
            throws HorarioNoAtendidoException, EspecieNoAtendidaException {
        if (especie == null) {
            throw new EspecieNoAtendidaException("null");
        }
        if (horaCita < HORA_APERTURA || horaCita > HORA_CIERRE) {
            throw new HorarioNoAtendidoException(horaCita);
        }
        if (visitasPrevias < 0) {
            throw new IllegalArgumentException("Las visitas previas no pueden ser negativas.");
        }
    }

    private BigDecimal aplicarRecargoUrgencia(BigDecimal tarifaBase, boolean esUrgencia) {
        if (!esUrgencia) {
            return tarifaBase;
        }
        BigDecimal recargo = tarifaBase.multiply(PORCENTAJE_RECARGO_URGENCIA);
        return tarifaBase.add(recargo);
    }

    private BigDecimal aplicarDescuentoClienteFrecuente(BigDecimal montoConRecargo, int visitasPrevias) {
        if (visitasPrevias < MINIMO_VISITAS_CLIENTE_FRECUENTE) {
            return montoConRecargo;
        }
        return montoConRecargo.subtract(DESCUENTO_CLIENTE_FRECUENTE);
    }

    private String construirResumen(List<String> aceptadas, List<String> rechazadas, BigDecimal montoTotal) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RESUMEN DE PROCESAMIENTO DE CITAS ===\n\n");
        sb.append("CITAS ACEPTADAS (").append(aceptadas.size()).append("):\n");
        if (aceptadas.isEmpty()) {
            sb.append("Ninguna\n");
        } else {
            aceptadas.forEach(linea -> sb.append(linea).append("\n"));
        }

        sb.append("\nCITAS RECHAZADAS (").append(rechazadas.size()).append("):\n");
        if (rechazadas.isEmpty()) {
            sb.append("Ninguna\n");
        } else {
            rechazadas.forEach(linea -> sb.append(linea).append("\n"));
        }

        sb.append(String.format("\nMONTO TOTAL RECAUDADO: S/ %.2f\n", montoTotal));
        return sb.toString();
    }

    private void guardarResumenEnArchivo(String contenido, String nombreArchivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, StandardCharsets.UTF_8))) {
            writer.write(contenido);
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo " + nombreArchivo + ": " + e.getMessage());
        }
    }
}