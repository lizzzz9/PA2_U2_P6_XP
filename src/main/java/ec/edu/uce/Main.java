package ec.edu.uce;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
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
        EmpleadoService empleadoService;

        @Override
        public int run(String... args) {
            System.out.println("Conexion a base de datos");

            Ciudadano c = new Ciudadano();
            c.setNombre("Juan");
            c.setFechaNacimiento(java.time.LocalDateTime.of(2004, 9, 8, 0, 0, 0));
            
            System.out.println("Conexion a base de datos de entidad empleado");
            Empleado empleado = new Empleado();
            // empleado.setCiudadano(ciudadano);
            empleado.setSalario(null);
            empleado.setFechaIngreso(java.time.LocalDateTime.of(2026, 5, 12, 0, 0));
            empleadoService.insertar(empleado);
            System.out.println("Empleado guardado correctamente" + empleado);

            return 0;
        }
    }

}
