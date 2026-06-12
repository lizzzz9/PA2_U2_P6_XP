package ec.edu.uce.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "licencia_conducir")
public class LicenciaConducir {
    @Id
    @SequenceGenerator(name = "seq_licencia_generator", sequenceName = "seq_licencia", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_licencia_generator")
    @Column(name = "lice_id")
    private Integer id;

    @Column(name = "lice_numero")
    private String numeroLicencia;

    @Column(name = "lice_tipo") // Tipo de licencia: Tipo B, Tipo C, etc.
    private String tipo;

    @Column(name = "lice_fecha_caducidad")
    private LocalDateTime fechaCaducidad;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "lice_ciudadano_id") // FK en la tabla licencia_conducir
    private Ciudadano ciudadano;

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumeroLicencia() {
        return numeroLicencia;
    }

    public void setNumeroLicencia(String numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDateTime fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public Ciudadano getCiudadano() {
        return ciudadano;
    }

    public void setCiudadano(Ciudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    @Override
    public String toString() {

        return "LicenciaConducir [id=" + id + ", numero=" + numeroLicencia + ", tipo=" + tipo + ", caduca="
                + fechaCaducidad + ", propietario=" + (ciudadano != null ? ciudadano.getNombre() : "null") + "]";
    }

}
