package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {
    void crear(Profesor profesor);

    Profesor seleccionarPorId(Integer id);

    void actualizar(Profesor profesor);

    void eliminar(Integer id);

    public List<Profesor> seleccionarTodosCriteria();

    public List<Profesor> seleccionarTituloCriteria(String titulo);

    public List<Profesor> seleccionarEspecialidadCriteria(String especialidad);

    public List<Profesor> seleccionarAñosExperienciaCriteria(int aniosExperiencia);

    public List<Profesor> seleccionarSalarioCriteria(double salario);

    public List<Profesor> seleccionarPorApellidoCriteria(String apellido);

    public List<Profesor> seleccionarPorRangoExperienciaCriteria(int aniosExperienciaInicio, int aniosExperienciaFin);

    public Long contarProfesoresCriteria();

}
