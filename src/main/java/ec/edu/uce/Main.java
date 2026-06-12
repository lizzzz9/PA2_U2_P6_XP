package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.LicenciaConducirService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.LicenciaConducir;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
        @Inject
        EstudianteService estudianteService;
        @Inject
        CiudadanoService ciudadanoService;
        @Inject
        LicenciaConducirService licenciaConducirService;
        @Inject
        EmpleadoService empleadoService;

        @Override
        public int run(String... args) {

            System.out.println("Conexion a base de datos de entidad ciudadano");
            Ciudadano ciudadano = new Ciudadano();
            ciudadano.setNombre("Juan Perez");
            ciudadano.setFechaNacimiento(java.time.LocalDateTime.of(2026, 6, 10, 0, 0));

            Empleado empleado = new Empleado();
            empleado.setSalario(1200.50);
            empleado.setFechaIngreso(LocalDateTime.of(2026, 1, 15, 0, 0));

            empleado.setCiudadano(ciudadano);
            ciudadano.setEmpleado(empleado);

            LicenciaConducir licencia = new LicenciaConducir();
            licencia.setNumeroLicencia("1755849302");
            licencia.setTipo("Tipo C");
            licencia.setFechaCaducidad(LocalDateTime.of(2031, 8, 12, 0, 0));
            
            licencia.setCiudadano(ciudadano);
            ciudadano.setLicenciaConducir(licencia);

            ciudadanoService.insertar(ciudadano);
            /*empleadoService.insertar(empleado);
            licenciaConducirService.insertar(licencia);
            */

            System.out.println("\n--------- ENTIDADES ---------");
            System.out.println(ciudadano);
            System.out.println(empleado);
            System.out.println(licencia);

            return 0;
        }
    }

}
