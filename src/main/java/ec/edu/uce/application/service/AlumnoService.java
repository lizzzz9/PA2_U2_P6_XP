package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class AlumnoService {
    @Inject
    private AlumnoRepository alumnoRepository;

    @Transactional

    public void crear(Alumno alumno) {
        this.alumnoRepository.crear(alumno);
    }

    public Alumno buscarAlumnoporId(Integer id) {
        return this.alumnoRepository.buscarAlumnoporId(id);
    }

}
