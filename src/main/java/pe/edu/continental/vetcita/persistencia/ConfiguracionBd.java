package pe.edu.continental.vetcita.persistencia;

/**
 * Datos de conexión a PostgreSQL, leídos de variables de entorno.
 * En el equipo se usa el puerto publicado 5433; dentro de Docker Compose,
 * la variable BD_URL apunta al servicio por su nombre y al puerto 5432.
 *
 * <pre>
 * BD_URL      (opcional) por defecto jdbc:postgresql://localhost:5433/vetcita
 * BD_USUARIO  (opcional) por defecto estudiante
 * BD_CLAVE    (obligatoria)
 * </pre>
 */
public record ConfiguracionBd(String url, String usuario, String clave) {

    private static final String URL_POR_DEFECTO = "jdbc:postgresql://localhost:5433/vetcita";
    private static final String USUARIO_POR_DEFECTO = "estudiante";

    public static ConfiguracionBd desdeEntorno() {
        String clave = System.getenv("BD_CLAVE");
        if (clave == null || clave.isBlank()) {
            throw new IllegalStateException("Defina la variable de entorno BD_CLAVE con la clave de PostgreSQL.");
        }
        return new ConfiguracionBd(leer("BD_URL", URL_POR_DEFECTO), leer("BD_USUARIO", USUARIO_POR_DEFECTO), clave);
    }

    private static String leer(String variable, String porDefecto) {
        String valor = System.getenv(variable);
        return valor == null || valor.isBlank() ? porDefecto : valor;
    }
}
