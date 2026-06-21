package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {
    @Inject
    private ProfesorRepository profesorRepository;

    public void crear(Profesor profesor) {
        this.profesorRepository.crear(profesor);
    }

    public Profesor buscarIdProfesor(Integer id) {
        return this.profesorRepository.buscarProfesorporId(id);

    }

}
