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

    public List<Profesor> seleccionarTodosCriteria() {
        return this.profesorRepository.seleccionarTodosCriteria();
    }

    public List<Profesor> seleccionarTituloCriteria(String titulo) {
        return this.profesorRepository.seleccionarTituloCriteria(titulo);
    }

    public List<Profesor> seleccionarEspecialidadCriteria(String especialidad) {
        return this.profesorRepository.seleccionarEspecialidadCriteria(especialidad);
    }

    public List<Profesor> seleccionarAñosExperienciaCriteria(int aniosExperiencia) {
        return this.profesorRepository.seleccionarAñosExperienciaCriteria(aniosExperiencia);
    }

    public List<Profesor> seleccionarSalarioCriteria(double salario) {
        return this.profesorRepository.seleccionarSalarioCriteria(salario);
    }

    public List<Profesor> seleccionarPorApellidoCriteria(String apellido) {
        return this.profesorRepository.seleccionarPorApellidoCriteria(apellido);
    }

    public List<Profesor> seleccionarPorRangoExperienciaCriteria(int expInicio, int expFin) {
        return this.profesorRepository.seleccionarPorRangoExperienciaCriteria(expInicio, expFin);
    }

    public Long contarProfesoresCriteria() {
        return this.profesorRepository.contarProfesoresCriteria();
    }

}
