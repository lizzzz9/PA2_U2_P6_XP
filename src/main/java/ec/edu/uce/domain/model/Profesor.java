package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")
@NamedQueries({
        @NamedQuery(name = "Profesor.buscarPorSalario", query = "SELECT e FROM Profesor e WHERE e.salario = :salario"),
        @NamedQuery(name = "Profesor.buscarPorApellido", query = "SELECT e FROM Profesor e WHERE e.apellido = :apellido"),
        @NamedQuery(name = "Profesor.buscarPorRangoExperiencia", query = "SELECT e FROM Profesor e WHERE e.aniosExperiencia BETWEEN :inicio AND :fin"),
        @NamedQuery(name = "Profesor.contar", query = "SELECT COUNT(e) FROM Profesor e")
})
public class Profesor {

    @Id
    @SequenceGenerator(name = "seq_profesor_generator", sequenceName = "seq_profesor", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_profesor_generator")
    @Column(name = "prof_id")
    private Integer id;

    @Column(name = "prof_nombre")
    private String nombre;

    @Column(name = "prof_apellido")
    private String apellido;

    @Column(name = "prof_titulo")
    private String titulo;

    @Column(name = "prof_especialidad")
    private String especialidad;

    @Column(name = "prof_salario")
    private double salario;

    @Column(name = "prof_anios_experiencia")
    private Integer aniosExperiencia;

    @Column(name = "prof_activo")
    private Boolean activo;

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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public Integer getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(Integer aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Profesor [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido +
                ", titulo=" + titulo + ", especialidad=" + especialidad +
                ", salario=" + salario + ", experiencia=" + aniosExperiencia + " años, activo=" + activo + "]";
    }
}