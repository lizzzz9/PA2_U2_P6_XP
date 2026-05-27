package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {
    void crear(Profesor profesor);

    Profesor seleccionarPorId(Integer id);

    void actualizar(Profesor profesor);

    void eliminar(Integer id);

    public List<Profesor> seleccionarTodos();

    public List<Profesor> seleccionarTitulo(String titulo);

    public List<Profesor> seleccionarEspecialidad(String especialidad);

    public List<Profesor> seleccionarAñosExperiencia(int aniosExperiencia);
}
