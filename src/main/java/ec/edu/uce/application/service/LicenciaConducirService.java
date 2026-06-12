package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.LicenciaConducir;
import ec.edu.uce.domain.repository.LicenciaConducirRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class LicenciaConducirService {
    @Inject
    LicenciaConducirRepository licenciaConducirRepository;

    public void insertar(LicenciaConducir licencia) {
        this.licenciaConducirRepository.insertar(licencia);
    }
}
