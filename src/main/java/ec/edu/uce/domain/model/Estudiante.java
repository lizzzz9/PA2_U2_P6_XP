package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "estudiante")
@Entity
public class Estudiante {
    @Id
    @SequenceGenerator(name = "seq_estudiante_generator", sequenceName = "seq_estudiante", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_estudiante_generator")
    @Column(name = "estu_id")
    private Integer id;

    @Column(name = "estu_nombre_completo")
    private String nombreCompleto;

    @Column(name = "estu_tema_tesis")
    private String temaTesis;

    @Column(name = "estu_porcentaje_avance")
    private Integer porcentajeAvance;

    @Column(name = "estu_ppa")
    private Double promedioPonderadoAcumulado;

    @ManyToOne
    @JoinColumn(name = "estu_prof_id")
    private Profesor profesor;

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getTemaTesis() {
        return temaTesis;
    }

    public void setTemaTesis(String temaTesis) {
        this.temaTesis = temaTesis;
    }

    public Integer getPorcentajeAvance() {
        return porcentajeAvance;
    }

    public void setPorcentajeAvance(Integer porcentajeAvance) {
        this.porcentajeAvance = porcentajeAvance;
    }

    public Double getPromedioPonderadoAcumulado() {
        return promedioPonderadoAcumulado;
    }

    public void setPromedioPonderadoAcumulado(Double promedioPonderadoAcumulado) {
        this.promedioPonderadoAcumulado = promedioPonderadoAcumulado;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString() {
        return "Estudiante [id=" + id + ", temaTesis=" + temaTesis + ", avance=" + porcentajeAvance + "%]";
    }
}