package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor) {
        this.profesorRepository.crear(profesor);
    }

    public Profesor seleccionarPorId(Integer id) {
        return this.profesorRepository.seleccionarPorId(id);
    }

    public void actualizar(Profesor profesor) {
        this.profesorRepository.actualizar(profesor);
    }

    public void eliminar(Integer id) {
        this.profesorRepository.eliminar(id);
    }

    public List<Profesor> seleccionarTodos() {
        return this.profesorRepository.seleccionarTodos();
    }

    public List<Profesor> seleccionarTitulo(String titulo) {
        return this.profesorRepository.seleccionarTitulo(titulo);
    }

    public List<Profesor> seleccionarEspecialidad(String especialidad) {
        return this.profesorRepository.seleccionarEspecialidad(especialidad);
    }

    public List<Profesor> seleccionarAñosExperiencia(int aniosExperiencia) {
        return this.profesorRepository.seleccionarAñosExperiencia(aniosExperiencia);
    }

    public List<Profesor> seleccionarSalario(double salario) {
        return this.profesorRepository.seleccionarSalario(salario);
    }

    public List<Profesor> seleccionarPorApellido(String apellido) {
        return this.profesorRepository.seleccionarPorApellido(apellido);
    }

    public List<Profesor> seleccionarPorRangoExperiencia(int expInicio, int expFin) {
        return this.profesorRepository.seleccionarPorRangoExperiencia(expInicio, expFin);

    }

    public Long contarProfesores() {
        return this.profesorRepository.contarProfesores();
    }

}
