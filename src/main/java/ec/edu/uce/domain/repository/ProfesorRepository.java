package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {
    public void crear(Profesor profesor);

    public Profesor buscarProfesorporId(Integer id);
}
