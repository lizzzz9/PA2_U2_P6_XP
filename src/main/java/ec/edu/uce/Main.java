package ec.edu.uce;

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
            estudiante.setCedula("174895236");
            estudiante.setNombre("Noemy");
            estudiante.setApellido("Velasco");
            estudiante.setGenero("Femenino");
            estudiante.setFechaNacimiento(java.time.LocalDate.of(2010, 7, 13));

            Estudiante estudiante1 = new Estudiante();
            estudiante.setCedula("123456978");
            estudiante1.setNombre("Jacqueline");
            estudiante1.setApellido("Pulupa");
            estudiante1.setGenero("Femenino");
            estudiante1.setFechaNacimiento(java.time.LocalDate.of(1990, 10, 8));

            // GUARDAR
            estudianteService.guardar(estudiante1);
            System.out.println("Estudiante guardado correctamente" + estudiante1);

            // Integer idGenerado = estudiante.getId();
            // System.out.println("ID generado: " + idGenerado);

            // SELECCIONAR POR ID
            Estudiante estBuscado = estudianteService.seleccionarPorId(1);
            System.out.println("Estudiante seleccionado correctamente" + estBuscado);

            // ACTUALIZAR
            estudianteService.actualizar(estudiante);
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

            System.out.println("------------ CRITERIA API QUERY---------------");
            // SELECCIONAR TODOS CRITERIA
            System.out.println("Selecionar Todos Criteria:");

            for (Estudiante e : estudianteService.seleccionarTodosCriteria()) {
                System.out.println(e);
            }

            System.out.println("Seleccionar Nombre Criteria");
            for (Estudiante e : estudianteService.seleccionarNombreCriteria("Noemi")) {
                System.out.println(e);
            }

            System.out.println("Selecionar Dinamico Criteria:");
            System.out.println("CASO 1.dos condiciones validas");
            for (Estudiante e : estudianteService.seleccionarDinamicoCriteria("Noemy", "Velasco")) {

                System.out.println(e);
            }
            System.out.println("CASO 2.nombre valida,apellido null");
            for (Estudiante e : estudianteService.seleccionarDinamicoCriteria("Jacqueline", null)) {

                System.out.println(e);
            }
            System.out.println("CASO 3.nombre null,apellido valido");
            for (Estudiante e : estudianteService.seleccionarDinamicoCriteria(null, "Pulupa")) {

                System.out.println(e);
            }
            System.out.println("CASO 4.nombre null,apellido null");
            for (Estudiante e : estudianteService.seleccionarDinamicoCriteria(null, null)) {

                System.out.println(e);
            }

            System.out.println("-----PROFESORES (CRITERIA API)-------");

            // Profesor 1
            Profesor prof1 = new Profesor();
            prof1.setNombre("Luis");
            prof1.setApellido("Sanchez");
            prof1.setTitulo("Maestria");
            prof1.setEspecialidad("Matematicas");
            prof1.setAniosExperiencia(10);
            prof1.setSalario(1200.50);

            // Profesor 2
            Profesor prof2 = new Profesor();
            prof2.setNombre("Juan");
            prof2.setApellido("Perez");
            prof2.setTitulo("Ingenieria");
            prof2.setEspecialidad("Informatica");
            prof2.setAniosExperiencia(5);
            prof2.setSalario(950.00);

            // Profesor 3
            Profesor prof3 = new Profesor();
            prof3.setNombre("Maria");
            prof3.setApellido("Gomez");
            prof3.setTitulo("Doctorado");
            prof3.setEspecialidad("Fisica");
            prof3.setAniosExperiencia(8);
            prof3.setSalario(1500.00);

            profesorService.guardar(prof1);
            profesorService.guardar(prof2);
            profesorService.guardar(prof3);

            System.out.println("Listar todos los profesores :");
            for (Profesor p : profesorService.seleccionarTodosCriteria()) {
                System.out.println(p);
            }

            String tituloBuscar = "Maestria";
            System.out.println("Buscando profesores con título '" + tituloBuscar + ":");
            for (Profesor p : profesorService.seleccionarTituloCriteria(tituloBuscar)) {
                System.out.println(p);
            }

            String espBuscar = "Matematicas";
            System.out.println("Buscando especialidad '" + espBuscar + ":");
            for (Profesor p : profesorService.seleccionarEspecialidadCriteria(espBuscar)) {
                System.out.println(p);
            }

            int aniosFijos = 10;
            System.out.println(" Buscando profesores con exactamente " + aniosFijos + " años de experiencia :");
            for (Profesor p : profesorService.seleccionarAñosExperienciaCriteria(aniosFijos)) {
                System.out.println(p);
            }

            String apellidoProf = "Sanchez";
            System.out.println("Buscando apellido '" + apellidoProf + ":");
            for (Profesor p : profesorService.seleccionarPorApellidoCriteria(apellidoProf)) {
                System.out.println(p);
            }

            int expMin = 5;
            int expMax = 9;
            System.out.println(" Buscando rango de experiencia de " + expMin + " a " + expMax + " años :");
            for (Profesor p : profesorService.seleccionarPorRangoExperienciaCriteria(expMin, expMax)) {
                System.out.println(p);
            }

            System.out.println("total de profesores (Criteria count):");
            Long totalProfessors = profesorService.contarProfesoresCriteria();
            System.out.println("Total registrado de profesores: " + totalProfessors);
            return 0;

        }
    }
}
