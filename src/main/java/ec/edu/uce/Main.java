package ec.edu.uce;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;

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

        @Override
        public int run(String... args) {
            System.out.println("Conexion a base de datos");
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Noemy");
            estudiante.setApellido("Velasco");
            estudiante.setGenero("Femenino");
            estudiante.setFechaNacimiento(java.time.LocalDate.of(2010, 7, 13));

            Estudiante estudiante1 = new Estudiante();
            estudiante1.setNombre("Jacqueline");
            estudiante1.setApellido("Pulupa");
            estudiante1.setGenero("Femenino");
            estudiante1.setFechaNacimiento(java.time.LocalDate.of(1990, 10, 8));

            // GUARDAR
            estudianteService.guardar(estudiante1);
            System.out.println("Estudiante guardado correctamente" + estudiante1);

           // Integer idGenerado = estudiante.getId();
            //System.out.println("ID generado: " + idGenerado);

            // SELECCIONAR POR ID
            Estudiante estBuscado = estudianteService.seleccionarPorId(1);
            System.out.println("Estudiante seleccionado correctamente" + estBuscado);

            // ACTUALIZAR
            estudianteService.actualizar(estudiante);
            System.out.println("Estudiante actualizado correctamente");

            // ELIMINAR

            estudianteService.eliminar(1);

            System.out.println("Estudiante eliminado correctamente");
            return 0;

        }
    }

}
