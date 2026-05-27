package ec.edu.uce;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.application.service.ProfesorService;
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
            System.out.println("--------------QUERY ESTUDIANTE-----------------");
            Estudiante estudiante = new Estudiante();
            estudiante.setCedula("174895236");
            estudiante.setNombre("Noemy");
            estudiante.setApellido("Velasco");
            estudiante.setGenero("Femenino");
            estudiante.setFechaNacimiento(java.time.LocalDate.of(2010, 7, 13));

            Estudiante estudiante1 = new Estudiante();
            estudiante1.setCedula("123456978");
            estudiante1.setNombre("Jacqueline");
            estudiante1.setApellido("Pulupa");
            estudiante1.setGenero("Femenino");
            estudiante1.setFechaNacimiento(java.time.LocalDate.of(1990, 10, 8));

            Estudiante estudiante2 = new Estudiante();
            estudiante2.setCedula("897643221");
            estudiante2.setNombre("Bruno");
            estudiante2.setApellido("Diaz");
            estudiante2.setGenero("Masculino");
            estudiante2.setFechaNacimiento(java.time.LocalDate.of(2000, 1, 12));

            // GUARDAR
            estudianteService.guardar(estudiante);
            estudianteService.guardar(estudiante1);
            estudianteService.guardar(estudiante2);
            System.out.println("Estudiante guardado correctamente" + estudiante1);

            // Integer idGenerado = estudiante.getId();
            // System.out.println("ID generado: " + idGenerado);

            // SELECCIONAR POR ID
            Estudiante estBuscado = estudianteService.seleccionarPorId(1);
            System.out.println("Estudiante seleccionado correctamente" + estBuscado);

            // ACTUALIZAR
            estudianteService.actualizar(estudiante);
            estudianteService.actualizar(estudiante1);
            estudianteService.actualizar(estudiante2);
            System.out.println("Estudiante actualizado correctamente");

            // ELIMINAR

            estudianteService.eliminar(1);

            System.out.println("Estudiante eliminado correctamente");

            // EstudianteService estudianteService2 = new EstudianteService();
            // SELECCIONAR TODOS

            System.out.println("Lista de estudiantes:");

            for (Estudiante e : estudianteService.seleccionarTodos()) {
                System.out.println(e.getId() + " - " + e.getNombre());
            }

            // BUSCAR POR NOMBRE

            System.out.println("Buscar por nombre:");

            for (Estudiante e : estudianteService.seleccionarNombre("Jacqueline")) {
                System.out.println(e.getId() + " - " + e.getNombre());
            }

            // BUSCAR POR CEDULA

            Estudiante est = estudianteService.seleccionarPorCedula("174895236");

            if (est != null) {
                System.out.println(est.getNombre());
            } else {
                System.out.println("No se encontró estudiante");
            }

            System.out.println("--------------QUERY PROFESOR-----------------");

            System.out.println("Conexion a base de datos");
            Profesor profesor = new Profesor();
            profesor.setNombre("Luis");
            profesor.setApellido("Sanchez");
            profesor.setTitulo("Licenciatura");
            profesor.setEspecialidad("Matematicas");
            profesor.setAniosExperiencia(5);

            Profesor profesor2 = new Profesor();
            profesor2.setNombre("Juan");
            profesor2.setApellido("Perez");
            profesor2.setTitulo("Ingenieria");
            profesor2.setEspecialidad("Informatica");
            profesor2.setAniosExperiencia(10);

            Profesor profesor1 = new Profesor();
            profesor1.setNombre("Maria");
            profesor1.setApellido("Gomez");
            profesor1.setTitulo("Maestria");
            profesor1.setEspecialidad("Fisica");
            profesor1.setAniosExperiencia(8);

            // GUARDAR
            profesorService.guardar(profesor);
            profesorService.guardar(profesor1);
            profesorService.guardar(profesor2);
            System.out.println("Profesor guardado correctamente" + profesor2 + ", " + profesor1 + ", " + profesor);

            // SELECCIONAR POR ID
            Profesor profBuscado = profesorService.seleccionarPorId(1);
            System.out.println("Profesor seleccionado correctamente" + profBuscado);

            // ACTUALIZAR
            profesorService.actualizar(profesor);
            profesorService.actualizar(profesor1);
            profesorService.actualizar(profesor2);
            System.out.println("Profesor actualizado correctamente");

            // ELIMINAR

            profesorService.eliminar(1);

            System.out.println("Profesor eliminado correctamente");

            // SELECCIONAR TODOS

            System.out.println("Lista de profesores:");

            for (Profesor p : profesorService.seleccionarTodos()) {
                System.out.println(p.getId() + " - " + p.getNombre());
            }

            // BUSCAR POR TITULO

            System.out.println("Buscar por titulo:");

            for (Profesor p : profesorService.seleccionarTitulo("Ingenieria")) {
                System.out.println(p.getId() + " - " + p.getNombre());
            }

            // BUSCAR POR ESPECIALIDAD

            System.out.println("Buscar por especialidad:");

            for (Profesor p : profesorService.seleccionarEspecialidad("Fisica")) {
                System.out.println(p.getId() + " - " + p.getNombre());
            }

            // BUSCAR POR AÑOS DE EXPERIENCIA

            System.out.println("Buscar por años de experiencia:");

            for (Profesor p : profesorService.seleccionarAñosExperiencia(8)) {
                System.out.println(p.getId() + " - " + p.getNombre());
            }
     
            return 0;

        }
    }

}
