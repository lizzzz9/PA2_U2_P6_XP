package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EmpleadoService {
    @Inject
    EmpleadoRepository empleadoRepository;

    public void insertar(Empleado empleado) {
        this.empleadoRepository.insertar(empleado);
    }
}
