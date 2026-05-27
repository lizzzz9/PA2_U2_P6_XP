package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class EstudianteService {
    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante) {
        this.estudianteRepository.crear(estudiante);
    }

    public Estudiante seleccionarPorId(Integer id) {
        return this.estudianteRepository.seleccionarPorId(id);
    }

    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.actualizar(estudiante);
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }

    public List<Estudiante> seleccionarTodos() {
        return this.estudianteRepository.seleccionarTodos();

    }

    public List<Estudiante> seleccionarNombre(String nombre) {
        return this.estudianteRepository.seleccionarNombre(nombre);
    }

    public Estudiante seleccionarPorCedula(String cedula) {
        return this.estudianteRepository.seleccionarPorCedula(cedula);
    }

}
