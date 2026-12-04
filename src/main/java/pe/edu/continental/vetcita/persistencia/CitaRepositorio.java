package pe.edu.continental.vetcita.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class CitaRepositorio {

    private final EntityManager em;

    public CitaRepositorio(EntityManager em) {
        this.em = em;
    }

    public Cita guardar(Cita cita) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (cita.getMascota() != null && cita.getMascota().getId() == null) {
                em.persist(cita.getMascota());
            }
            if (cita.getId() == null) {
                em.persist(cita);
            } else {
                cita = em.merge(cita);
            }
            tx.commit();
            return cita;
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    public List<Cita> citasDelDia(LocalDate fecha) {
        LocalDateTime inicioDia = fecha.atStartOfDay();
        LocalDateTime finDia = fecha.plusDays(1).atStartOfDay();

        return em.createQuery(
                        "SELECT c FROM Cita c JOIN FETCH c.mascota " +
                                "WHERE c.fechaHora >= :inicio AND c.fechaHora < :fin " +
                                "ORDER BY c.fechaHora ASC",
                        Cita.class
                )
                .setParameter("inicio", inicioDia)
                .setParameter("fin", finDia)
                .getResultList();
    }
}