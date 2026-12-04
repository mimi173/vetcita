package pe.edu.continental.vetcita.persistencia;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Column(nullable = false)
    private boolean urgencia;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal costo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mascota_id", nullable = false)
    private Mascota mascota;

    protected Cita() {
        // Constructor requerido por JPA
    }

    public Cita(LocalDateTime fechaHora, boolean urgencia, BigDecimal costo, Mascota mascota) {
        this.fechaHora = fechaHora;
        this.urgencia = urgencia;
        this.costo = costo;
        this.mascota = mascota;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public boolean isUrgencia() {
        return urgencia;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public Mascota getMascota() {
        return mascota;
    }
}