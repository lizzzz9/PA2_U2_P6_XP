package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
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
        ProfesorService profesorService;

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
           
            System.out.println("--- Inicio de operaciones para Profesor ---");
            
            //  PROFESORES
            Profesor profe1 = new Profesor();
            profe1.setNombre("Carlos");
            profe1.setApellido("Mena");
            profe1.setGenero("Masculino");
            profe1.setFechaNacimiento(LocalDate.of(1980, 5, 20));

            Profesor profe2 = new Profesor();
            profe2.setNombre("Elena");
            profe2.setApellido("Cárdenas");
            profe2.setGenero("Femenino");
            profe2.setFechaNacimiento(LocalDate.of(1985, 11, 14));

            // 2 GUARDAR
            profesorService.guardar(profe1);
            profesorService.guardar(profe2);
            System.out.println("Profesores guardados correctamente.");

            // 3 SELECCIONAR POR ID 
            Profesor profeBuscado = profesorService.seleccionarPorId(profe1.getId());
            System.out.println("Profesor seleccionado: " + profeBuscado);

            // 4 ACTUALIZAR
            if (profeBuscado != null) {
                profeBuscado.setNombre("Carlos Alberto");
                profesorService.actualizar(profeBuscado);
                System.out.println("Profesor actualizado correctamente.");
            }

            // 5 ELIMINAR 
            if (profe2.getId() != null) {
                profesorService.eliminar(profe2.getId());
                System.out.println("Profesor con ID " + profe2.getId() + " eliminado correctamente.");
            }

            return 0;

        }
    }

}
