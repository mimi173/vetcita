package pe.edu.continental.vetcita.persistencia;

import jakarta.persistence.*;

@Entity
@Table(name = "mascotas")
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombre;

    @Column(nullable = false, length = 30)
    private String especie;

    @Column(name = "visitas_previas", nullable = false)
    private int visitasPrevias;

    protected Mascota() {
    }

    public Mascota(String nombre, String especie, int visitasPrevias) {
        this.nombre = nombre;
        this.especie = especie;
        this.visitasPrevias = visitasPrevias;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public int getVisitasPrevias() {
        return visitasPrevias;
    }

    public void setVisitasPrevias(int visitasPrevias) {
        this.visitasPrevias = visitasPrevias;
    }
}