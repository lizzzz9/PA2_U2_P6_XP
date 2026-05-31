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

    public List<Profesor> seleccionarSalario(double salario);

    public List<Profesor> seleccionarPorApellido(String apellido);

    public List<Profesor> seleccionarPorRangoExperiencia(int aniosExperienciaInicio, int aniosExperienciaFin);

    public Long contarProfesores();

    public List<Profesor> seleccionarTodosNative();

    public List<Profesor> seleccionarTituloNative(String titulo);

    public List<Profesor> seleccionarEspecialidadNative(String especialidad);

    public List<Profesor> seleccionarAñosExperienciaNative(int aniosExperiencia);

    public List<Profesor> seleccionarSalarioNative(double salario);

    public List<Profesor> seleccionarPorApellidoNative(String apellido);

    public List<Profesor> seleccionarPorRangoExperienciaNative(int aniosExperienciaInicio, int aniosExperienciaFin);

    public Long contarProfesoresNative();

}
