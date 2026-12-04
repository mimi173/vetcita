package pe.edu.continental.vetcita;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import pe.edu.continental.vetcita.dominio.CalculadoraCosto;
import pe.edu.continental.vetcita.dominio.Especie;
import pe.edu.continental.vetcita.persistencia.Cita;
import pe.edu.continental.vetcita.persistencia.CitaRepositorio;
import pe.edu.continental.vetcita.persistencia.ConfiguracionBd;
import pe.edu.continental.vetcita.persistencia.FabricaPersistencia;
import pe.edu.continental.vetcita.persistencia.Mascota;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Aplicacion {

    public static void main(String[] args) throws Exception {
        ConfiguracionBd bd = ConfiguracionBd.desdeEntorno();
        EntityManagerFactory emf = FabricaPersistencia.crear(bd);
        EntityManager em = emf.createEntityManager();

        try {
            LocalDate hoy = LocalDate.now();
            CalculadoraCosto calculadora = new CalculadoraCosto();
            CitaRepositorio repositorio = new CitaRepositorio(em);

            // Dos mascotas distintas
            Mascota perro = new Mascota("Firulais", "PERRO", 5);
            Mascota ave = new Mascota("Piolin", "AVE", 10);

            // Cita 1: Firulais 14:00 (urgente -> 60 + 24 - 10 = 74.00)
            BigDecimal costo1 = calculadora.calcularCosto(Especie.PERRO, 14, true, perro.getVisitasPrevias());
            repositorio.guardar(new Cita(hoy.atTime(14, 0), true, costo1, perro));

            // Cita 2: Piolin 09:00 (normal, 10 visitas -> 45 - 20 = 25 -> piso mínimo 30.00)
            BigDecimal costo2 = calculadora.calcularCosto(Especie.AVE, 9, false, ave.getVisitasPrevias());
            repositorio.guardar(new Cita(hoy.atTime(9, 0), false, costo2, ave));

            // Cita 3: Firulais 11:30 (normal -> 60 - 10 = 50.00)
            BigDecimal costo3 = calculadora.calcularCosto(Especie.PERRO, 11, false, perro.getVisitasPrevias());
            repositorio.guardar(new Cita(hoy.atTime(11, 30), false, costo3, perro));

            // Consultar y mostrar listado ordenado por hora
            List<Cita> citasHoy = repositorio.citasDelDia(hoy);
            System.out.println("=== CITAS DEL DIA (" + hoy + ") ===");
            for (Cita c : citasHoy) {
                System.out.printf("%s | %-10s | %-6s | S/ %s%n",
                        c.getFechaHora().toLocalTime(),
                        c.getMascota().getNombre(),
                        c.getMascota().getEspecie(),
                        c.getCosto());
            }
        } finally {
            em.close();
            emf.close();
        }
    }
}