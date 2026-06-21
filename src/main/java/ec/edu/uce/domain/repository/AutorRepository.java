package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Autor;

public interface AutorRepository {
    public void crear(Autor autor);

    public Autor buscarAutorporId(Integer id);

}
