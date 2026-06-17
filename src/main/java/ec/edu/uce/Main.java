package ec.edu.uce;

import ec.edu.uce.application.service.ContratacionService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        ContratacionService contratacionService;

        @Inject
        EntityManager em;

        @Override
        public int run(String... args) {

            System.out.println(" -----------------Creando Registro -----------------");
            Ciudadano c = new Ciudadano();
            c.setNombre("Luna Pérez");

            Empleado emp = new Empleado();
            emp.setSalario(400.0);
            emp.setFechaIngreso(LocalDateTime.of(1990, 1, 1, 0, 0));
            emp.setCiudadano(c);
            c.setEmpleado(emp);

            contratacionService.guardarInicial(emp);
            Integer idEmpleado = emp.getId();

            System.out.println("1. Intento de Actualización Errónea (Nombre en NULL) ");
            try {
                // error de not null
                // contratacionService.actualizarIdentidadYSalario(idEmpleado, null, 900.0);
                contratacionService.actualizarIdentidadYSalario(idEmpleado, "Ana Garcia", 900.0);
            } catch (Exception e) {
                System.out.println(" Error detectado: " + e.getMessage());
            }

            /*
             * Empleado empTrasFallo = em.find(Empleado.class, idEmpleado);
             * System.out.println("Salario en BD tras el fallo: $" +
             * empTrasFallo.getSalario()
             * + " (Se mantuvo en $400 gracias al Rollback)");
             * System.out.println("Nombre en BD tras el fallo: '" +
             * empTrasFallo.getCiudadano().getNombre() + "'");
             * 
             * System.out.println("2.Actualización Exitosa (Datos correctos) ");
             * try {
             * 
             * contratacionService.actualizarIdentidadYSalario(idEmpleado,
             * "Juan Alberto Pérez", 650.0);
             * System.out.println("Transacción Exitosa");
             * } catch (Exception e) {
             * System.out.println("Error inesperado: " + e.getMessage());
             * }
             * 
             * Empleado empFinal = em.find(Empleado.class, idEmpleado);
             * System.out.println("Salario final en BD: $" + empFinal.getSalario());
             * System.out.println("Nombre final en BD: '" +
             * empFinal.getCiudadano().getNombre() + "'");
             */
            contratacionService.imprimirDatosFinales(idEmpleado);
            return 0;
        }
    }
}