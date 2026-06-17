package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ContratacionService {

    @Inject
    EntityManager em;

    @Transactional
    public void guardarInicial(Empleado emp) {
        em.persist(emp);
    }

    @Transactional
    public void actualizarIdentidadYSalario(Integer empleadoId, String nuevoNombre, Double nuevoSalario) {
        System.out.println(" Buscando Empleado");
        Empleado empleado = em.find(Empleado.class, empleadoId);
        Ciudadano ciudadano = empleado.getCiudadano();

        empleado.setSalario(nuevoSalario);
        System.out.println("Salario cambiado temporalmente a $" + nuevoSalario);

        System.out.println("Asignando nuevo nombre al ciudadano (" + nuevoNombre + ")");
        ciudadano.setNombre(nuevoNombre);

        em.flush();
        System.out.println("Cambios guardados");
    }

    @Transactional
    public void imprimirDatosFinales(Integer empleadoId) {
        Empleado empleadoFinal = em.find(Empleado.class, empleadoId);

        System.out.println("   VERIFICACIÓN FINAL DE DATOS EN LA BASE DE DATOS       ");
        System.out.println(" > ID DEL EMPLEADO         : " + empleadoFinal.getId());
        System.out.println(" > NUEVO NOMBRE (CIUDADANO): " + empleadoFinal.getCiudadano().getNombre());
        System.out.println(" > NUEVO SALARIO (EMPLEADO): $" + empleadoFinal.getSalario());
    }
}
