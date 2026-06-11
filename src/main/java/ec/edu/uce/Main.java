package ec.edu.uce;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Ciudadano;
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
            /*
             * Estudiante estudiante = new Estudiante();
             * estudiante.setCedula("174895236");
             * estudiante.setNombre("Noemy");
             * estudiante.setApellido("Velasco");
             * estudiante.setGenero("Femenino");
             * estudiante.setFechaNacimiento(java.time.LocalDate.of(2010, 7, 13));
             * 
             * Estudiante estudiante1 = new Estudiante();
             * estudiante.setCedula("123456978");
             * estudiante1.setNombre("Jacqueline");
             * estudiante1.setApellido("Pulupa");
             * estudiante1.setGenero("Femenino");
             * estudiante1.setFechaNacimiento(java.time.LocalDate.of(1990, 10, 8));
             * 
             * // GUARDAR
             * estudianteService.guardar(estudiante1);
             * System.out.println("Estudiante guardado correctamente" + estudiante1);
             * 
             * // Integer idGenerado = estudiante.getId();
             * // System.out.println("ID generado: " + idGenerado);
             * 
             * // SELECCIONAR POR ID
             * Estudiante estBuscado = estudianteService.seleccionarPorId(1);
             * System.out.println("Estudiante seleccionado correctamente" + estBuscado);
             * 
             * // ACTUALIZAR
             * estudianteService.actualizar(estudiante);
             * System.out.println("Estudiante actualizado correctamente");
             * 
             * // ELIMINAR
             * 
             * estudianteService.eliminar(1);
             * 
             * System.out.println("Estudiante eliminado correctamente");
             * 
             * // EstudianteService estudianteService2 = new EstudianteService();
             * // SELECCIONAR TODOS
             * 
             * System.out.println("Lista de estudiantes:");
             * 
             * for (Estudiante e : estudianteService.seleccionarTodos()) {
             * System.out.println(e.getId() + " - " + e.getNombre());
             * }
             * 
             * // BUSCAR POR NOMBRE
             * 
             * System.out.println("Buscar por nombre:");
             * 
             * for (Estudiante e : estudianteService.seleccionarNombre("Jacqueline")) {
             * System.out.println(e.getId() + " - " + e.getNombre());
             * }
             * 
             * // BUSCAR POR CEDULA
             * /*
             * Estudiante est = estudianteService.seleccionarPorCedula("174895236");
             * 
             * if (est != null) {
             * System.out.println(est.getNombre());
             * } else {
             * System.out.println("No se encontró estudiante");
             * }
             * 
             * // BUSCAR POR GENERO
             * System.out.println("Buscar por genero:");
             * 
             * for (Estudiante e : estudianteService.seleccionarPorGenero("Femenino")) {
             * System.out.println(e.getId() + " - " + e.getNombre());
             * }
             * 
             * // BUSCAR POR GENERO TYPED
             * System.out.println("Buscar por genero Typed:");
             * 
             * for (Estudiante e : estudianteService.seleccionarPorGenero("Femenino")) {
             * System.out.println(e.getId() + " - " + e.getNombre());
             * }
             * // BUSCAR POR APELLIDO
             * System.out.println("Buscar por apellido:");
             * 
             * for (Estudiante e : estudianteService.seleccionarPorApellido("Pulupa")) {
             * System.out.println(e.getId() + " - " + e.getNombre());
             * 
             * // BUSCAR POR RANGO FECHAS
             * System.out.println("Buscar por rango fecha:");
             * LocalDate fechaInicio = LocalDate.parse("2000-01-01");
             * LocalDate fechaFin = LocalDate.parse("2001-01-01");
             * for (Estudiante es : estudianteService.seleccionarPorRangoFechas(fechaInicio,
             * fechaFin)) {
             * 
             * System.out.println(es);
             * }
             * // CONTAR ESTUDIANTES
             * System.out.println("\nContar estudiantes:");
             * 
             * Long total = estudianteService.contarEstudiantes();
             * System.out.println("El total de estudiantes registrados es: " + total);
             * }
             * // SELECCIONAR TODOS NATIVE
             * System.out.println("Selecionar Todos Native:");
             * 
             * for (Estudiante e : estudianteService.seleccionarTodosNative()) {
             * System.out.println(e.getId() + " - " + e.getNombre());
             * }
             * System.out.println("------------ CRITERIA API QUERY---------------");
             * // SELECCIONAR TODOS CRITERIA
             * System.out.println("Selecionar Todos Criteria:");
             * 
             * for (Estudiante e : estudianteService.seleccionarTodosCriteria()) {
             * System.out.println(e);
             * }
             * 
             * System.out.println("Seleccionar Nombre Criteria");
             * for (Estudiante e : estudianteService.seleccionarNombreCriteria("Noemi")) {
             * System.out.println(e);
             * }
             * 
             * System.out.println("Selecionar Dinamico Criteria:");
             * System.out.println("CASO 1.dos condiciones validas");
             * for (Estudiante e : estudianteService.seleccionarDinamicoCriteria("Noemy",
             * "Velasco")) {
             * 
             * System.out.println(e);
             * }
             * System.out.println("CASO 2.nombre valida,apellido null");
             * for (Estudiante e :
             * estudianteService.seleccionarDinamicoCriteria("Jacqueline", null)) {
             * 
             * System.out.println(e);
             * }
             * System.out.println("CASO 3.nombre null,apellido valido");
             * for (Estudiante e : estudianteService.seleccionarDinamicoCriteria(null,
             * "Pulupa")) {
             * 
             * System.out.println(e);
             * }
             * System.out.println("CASO 4.nombre null,apellido null");
             * for (Estudiante e : estudianteService.seleccionarDinamicoCriteria(null,
             * null)) {
             * 
             * System.out.println(e);
             * }
             * 
             */

            System.out.println("Conexion a base de datos de entidad ciudadano");
            Ciudadano ciudadano = new Ciudadano();
            ciudadano.setNombre("Juan Perez");
            ciudadano.setFechaNacimiento(java.time.LocalDateTime.of(2026, 6, 10, 0, 0));

            return 0;
        }
    }

}
