package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Correo;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CorreoRepositoryImpl implements PanacheRepositoryBase<Correo, Integer> {
    public Correo buscarPorId(Integer id) {
        return null;
    }

}
