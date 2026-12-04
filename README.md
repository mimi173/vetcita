# VetCita: proyecto base de la evaluación final

Construcción de Software (ASUC00947) · Periodo 2026-20 · Docente: MSc. Ing. Abel Nehemias Rosales Caururu

Este proyecto se completa a lo largo de los cuatro casos prácticos del Bloque 1 del examen (preguntas 1 a 4). Las preguntas teóricas del Bloque 2 (5 y 6) se responden en `respuestas.md`. Contiene solo lo necesario para empezar; el diseño de las clases es parte de lo que se evalúa.

## Qué contiene

| Archivo o carpeta | Contenido | ¿Se modifica? |
|---|---|---|
| `pom.xml` | Java 26, UTF-8, Hibernate 7.4 y el controlador de PostgreSQL. Empaqueta `target/vetcita.jar` y copia sus dependencias a `target/lib`. | Sí, en la Pregunta 2-B |
| `legado/CalculadoraLegada.java` | El método `proc` que se refactoriza en la Pregunta 1. | No; sirve para comparar resultados |
| `dominio/SolicitudCita.java` | Datos de una cita sin validar, entrada de `procesarLote`. | Puede adaptarlo |
| `persistencia/ConfiguracionBd.java` | Lee `BD_URL`, `BD_USUARIO` y `BD_CLAVE` del entorno. | No es necesario |
| `persistencia/FabricaPersistencia.java` | Crea la `EntityManagerFactory`. | Sí: registre sus entidades (Pregunta 3-B) |
| `Aplicacion.java` | Punto de entrada; también lo ejecuta el contenedor. | Sí |
| `src/test/java` | Carpeta vacía para las pruebas. | Sí, en la Pregunta 3-A |
| `docs/interfaz/analisis.md` | Plantilla para el análisis de la Pregunta 4-A. | Sí |
| `bitacora.txt`, `respuestas.md` | Registro de comandos y respuestas teóricas. | Sí |
| `evidencias/` | Capturas solicitadas en el examen. | Sí |
| `.env.ejemplo` | Variables para Docker Compose (Pregunta 4-B). | Cópielo como `.env` |

El proyecto todavía no es un repositorio Git ni tiene `.gitignore`, `Dockerfile` o `compose.yaml`: crearlos forma parte del examen.

## Primeros pasos

1. Descomprima la carpeta en una ruta corta y sin espacios, por ejemplo `C:\examen\vetcita` o `~/examen/vetcita`.
2. En IntelliJ IDEA: **File > Open**, seleccione la carpeta `vetcita` y acepte abrirla como proyecto Maven. En **File > Project Structure > Project**, elija el SDK 26.
3. Compruebe que compila:

   ```
   mvn -q compile
   ```

## Variables de entorno para la base de datos

La aplicación lee la clave de la variable `BD_CLAVE`. La URL por defecto es `jdbc:postgresql://localhost:5433/vetcita` y el usuario por defecto es `estudiante`.

| Dónde | Cómo definirla |
|---|---|
| PowerShell (Windows 11) | `$env:BD_CLAVE = "su-clave"` |
| Terminal (Fedora) | `export BD_CLAVE=su-clave` |
| IntelliJ IDEA | **Run > Edit Configurations > Aplicacion > Environment variables**: `BD_CLAVE=su-clave` |

## Ejecutar y empaquetar

```
mvn compile exec:java        # ejecuta Aplicacion desde la consola
mvn package                  # genera target/vetcita.jar y target/lib/
java -jar target/vetcita.jar # ejecuta el JAR empaquetado
```

## Antes de entregar

- [ ] El proyecto compila y `mvn verify` termina con BUILD SUCCESS.
- [ ] `bitacora.txt` registra los comandos con su salida real.
- [ ] `respuestas.md` contiene las respuestas de las preguntas 5 y 6.
- [ ] `docs/interfaz` contiene el análisis y el wireframe.
- [ ] El `.zip` incluye la carpeta `.git` y no incluye `target` ni `.env`.
