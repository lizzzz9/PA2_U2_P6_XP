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
            estudiante2.setCedula("132456789");
            estudiante2.setNombre("Abraham");
            estudiante2.setApellido("Gavilanes");
            estudiante2.setGenero("Masculino");
            estudiante2.setFechaNacimiento(java.time.LocalDate.of(2005, 01, 13));

            // GUARDAR
            estudianteService.guardar(estudiante1);
            System.out.println("Estudiante guardado correctamente" + estudiante1);

            // SELECCIONAR POR ID
            Estudiante estBuscado = estudianteService.seleccionarPorId(1);
            System.out.println("Estudiante seleccionado correctamente" + estBuscado);

            // ACTUALIZAR
            estudianteService.actualizar(estudiante);
            System.out.println("Estudiante actualizado correctamente");

            // ELIMINAR

            // estudianteService.eliminar(1);

            // System.out.println("Estudiante eliminado correctamente");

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
            System.out.println("\nBuscar por cédula:");
            Estudiante est = estudianteService.seleccionarPorCedula("174895236");
            if (est != null) {
                System.out.println("Estudiante encontrado: " + est.getNombre() + " " + est.getApellido());
            } else {
                System.out.println("No se encontró estudiante con esa cédula.");
            }
            // BUSCAR POR GENERO
            System.out.println("Buscar por genero:");

            for (Estudiante e : estudianteService.seleccionarPorGenero("Femenino")) {
                System.out.println(e);
            }

            // BUSCAR POR GENERO TYPED
            System.out.println("Buscar por genero Typed:");

            for (Estudiante e : estudianteService.seleccionarPorGenero("Femenino")) {
                System.out.println(e);
            }
            // BUSCAR POR APELLIDO
            System.out.println("Buscar por apellido:");

            for (Estudiante e : estudianteService.seleccionarPorApellido("Pulupa")) {
                System.out.println(e);
            }
            // BUSCAR POR RANGO FECHAS
            System.out.println("Buscar por rango fecha:");
            LocalDate fechaInicio = LocalDate.parse("2000-01-01");
            LocalDate fechaFin = LocalDate.parse("2001-01-01");
            for (Estudiante e : estudianteService.seleccionarPorRangoFechas(fechaInicio, fechaFin)) {

                System.out.println(e);
            }
            // CONTAR ESTUDIANTES
            System.out.println("\nContar estudiantes:");

            Long total = estudianteService.contarEstudiantes();
            System.out.println("El total de estudiantes registrados es: " + total);

            System.out.println("--------------QUERY ESTUDIANTE NATIVE-----------------");
            // SELECCIONAR TODOS
            System.out.println("Selecionar Todos Native:");
            for (Estudiante e : estudianteService.seleccionarTodosNative()) {
                System.out.println(e);
            }

            // BUSCAR POR NOMBRE

            System.out.println("Buscar por nombre Native:");

            for (Estudiante e : estudianteService.seleccionarNombreNative("Jacqueline")) {
                System.out.println(e);
            }

            // BUSCAR POR CEDULA
            System.out.println("\nBuscar por cédula Native:");
            Estudiante est1 = estudianteService.seleccionarPorCedulaNative("174895236");
            if (est1 != null) {
                System.out.println("Estudiante encontrado: " + est1);
            } else {
                System.out.println("No se encontró estudiante con esa cédula.");
            }
            // BUSCAR POR GENERO
            System.out.println("Buscar por genero Native:");

            for (Estudiante e : estudianteService.seleccionarPorGeneroNative("Femenino")) {
                System.out.println(e);
            }

            // BUSCAR POR GENERO TYPED
            System.out.println("Buscar por genero Typed Native:");

            for (Estudiante e : estudianteService.seleccionarPorGeneroTypedNative("Femenino")) {
                System.out.println(e);
            }
            // BUSCAR POR APELLIDO
            System.out.println("Buscar por apellido Native:");

            for (Estudiante e : estudianteService.seleccionarPorApellidoNative("Pulupa")) {
                System.out.println(e);
            }
            // BUSCAR POR RANGO FECHAS
            System.out.println("Buscar por rango fecha Native:");
            LocalDate fechaI = LocalDate.parse("2000-01-01");
            LocalDate fechaF = LocalDate.parse("2001-01-01");
            for (Estudiante e : estudianteService.seleccionarPorRangoFechasNative(fechaI, fechaF)) {

                System.out.println(e);
            }
            // CONTAR ESTUDIANTES
            System.out.println("\nContar estudiantes Native:");
            Long totalEst = estudianteService.contarEstudiantes();
            System.out.println("El total de estudiantes registrados es: " + totalEst);

            System.out.println("--------------QUERY PROFESOR-----------------");

            System.out.println("Conexion a base de datos");
            Profesor profesor = new Profesor();
            profesor.setNombre("Luis");
            profesor.setApellido("Sanchez");
            profesor.setTitulo("Licenciatura");
            profesor.setEspecialidad("Matematicas");
            profesor.setSalario(750.50);
            profesor.setAniosExperiencia(5);

            Profesor profesor1 = new Profesor();
            profesor1.setNombre("Maria");
            profesor1.setApellido("Gomez");
            profesor1.setTitulo("Maestria");
            profesor1.setEspecialidad("Fisica");
            profesor1.setSalario(1000.00);
            profesor1.setAniosExperiencia(8);

            Profesor profesor2 = new Profesor();
            profesor2.setNombre("Juan");
            profesor2.setApellido("Perez");
            profesor2.setTitulo("Ingenieria");
            profesor2.setEspecialidad("Informatica");
            profesor2.setSalario(1200.50);
            profesor2.setAniosExperiencia(10);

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

            // profesorService.eliminar(1);

            // System.out.println("Profesor eliminado correctamente");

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

            // BUSCAR POR SALARIO
            System.out.println("Profesores con salario de 1200.50:");
            double salarioBuscar = 1200.50;
            for (Profesor p : profesorService.seleccionarSalario(salarioBuscar)) {
                System.out.println(p);
            }

            // BUSCAR POR APELLIDO
            System.out.println("\nProfesores con apellido 'Perez':");
            for (Profesor p : profesorService.seleccionarPorApellido("Perez")) {
                System.out.println(p);
            }

            // BUSCAR POR RANGO DE EXPERIENCIA
            System.out.println("\nProfesores con experiencia entre 5 y 10 años:");
            int expInicio = 5;
            int expFin = 10;
            for (Profesor p : profesorService.seleccionarPorRangoExperiencia(expInicio, expFin)) {
                System.out.println(p);
            }

            // CONTAR PROFESORES
            System.out.println("\nTotal de profesores registrados:");
            Long totalProfesores = profesorService.contarProfesores();
            System.out.println("Cantidad: " + totalProfesores);

            System.out.println("--------------QUERY PROFESOR NATIVE-----------------");

            System.out.println("Lista de profesores:");

            for (Profesor p : profesorService.seleccionarTodosNative()) {
                System.out.println(p);
            }

            // BUSCAR POR TITULO

            System.out.println("Buscar por titulo:");

            for (Profesor p : profesorService.seleccionarTituloNative("Licenciatura")) {
                System.out.println(p);
            }

            // BUSCAR POR ESPECIALIDAD

            System.out.println("Buscar por especialidad:");

            for (Profesor p : profesorService.seleccionarEspecialidadNative("Matematicas")) {
                System.out.println(p);
            }

            // BUSCAR POR AÑOS DE EXPERIENCIA

            System.out.println("Buscar por años de experiencia:");

            for (Profesor p : profesorService.seleccionarAñosExperienciaNative(10)) {
                System.out.println(p);
            }

            // BUSCAR POR SALARIO
            System.out.println("Profesores con salario de 750.50:");
            double salarioB = 750.50;
            for (Profesor p : profesorService.seleccionarSalarioNative(salarioB)) {
                System.out.println(p);
            }

            // BUSCAR POR APELLIDO
            System.out.println("\nProfesores con apellido 'Perez' Native:");
            for (Profesor p : profesorService.seleccionarPorApellidoNative("Gomez")) {
                System.out.println(p);
            }

            // BUSCAR POR RANGO DE EXPERIENCIA
            System.out.println("\nProfesores con experiencia entre 5 y 8 años :");
            int expIn = 5;
            int expFi = 8;
            for (Profesor p : profesorService.seleccionarPorRangoExperienciaNative(expIn, expFi)) {
                System.out.println(p);
            }

            // CONTAR PROFESORES
            System.out.println("\nTotal de profesores registrados Native:");
            Long totalPr = profesorService.contarProfesoresNative();
            System.out.println("Cantidad: " + totalPr);

            return 0;

        }
    }
}
