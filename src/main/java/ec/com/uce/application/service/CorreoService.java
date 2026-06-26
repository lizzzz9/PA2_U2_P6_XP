package ec.com.uce.application.service;

import ec.com.uce.domain.model.Correo;
import ec.com.uce.infrastructure.repository.CorreoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class CorreoService {

    @Inject
    private CorreoRepositoryImpl correoRepositoryImpl;

    public void guardar(Correo correo) {
        correo.persist();
    }

    public Correo buscarPorId(Integer id) {
        return this.correoRepositoryImpl.findById(id);
    }

}
