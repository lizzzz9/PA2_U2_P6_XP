package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.LicenciaConducir;
import ec.edu.uce.domain.repository.LicenciaConducirRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class LicenciaConducirRepositoryImpl implements LicenciaConducirRepository {
    @Inject
    EntityManager em;

    @Override
    public void insertar(LicenciaConducir licencia) {
        this.em.persist(licencia);
    }
}
