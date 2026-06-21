package ec.edu.uce.domain.model;

import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "profesor")
@Entity
public class Profesor {
    @Id
    @SequenceGenerator(name = "seq_profesor_generator", sequenceName = "seq_profesor", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_profesor_generator")
    @Column(name = "prof_id")
    private Integer id;

    @Column(name = "prof_nombre")
    private String nombre;

    @Column(name = "prof_escalafon")
    private String escalafon;

    @Column(name = "prof_linea_investigacion")
    private String lineaInvestigacion;

    @Column(name = "prof_presupuesto_investigacion")
    private Double presupuestoInvestigacion;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "profesor_estudiante", joinColumns = @JoinColumn(name = "prof_id"), inverseJoinColumns = @JoinColumn(name = "estu_id"))
    private List<Estudiante> estudiantes;

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEscalafon() {
        return escalafon;
    }

    public void setEscalafon(String escalafon) {
        this.escalafon = escalafon;
    }

    public String getLineaInvestigacion() {
        return lineaInvestigacion;
    }

    public void setLineaInvestigacion(String lineaInvestigacion) {
        this.lineaInvestigacion = lineaInvestigacion;
    }

    public Double getPresupuestoInvestigacion() {
        return presupuestoInvestigacion;
    }

    public void setPresupuestoInvestigacion(Double presupuestoInvestigacion) {
        this.presupuestoInvestigacion = presupuestoInvestigacion;
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(List<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    @Override
    public String toString() {
        return "Profesor [id=" + id + ", nombre=" + nombre + ", escalafon=" + escalafon + ", lineaInvestigacion="
                + lineaInvestigacion + ", presupuestoInvestigacion=" + presupuestoInvestigacion + "]";
    }

}