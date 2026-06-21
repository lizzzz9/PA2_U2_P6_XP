package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.AutorService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.LibroService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Autor;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Libro;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private AlumnoService alumnoService;
        @Inject
        private MateriaService materiaService;
        @Inject
        private EstudianteService estudianteService;
        @Inject
        private ProfesorService profesorService;
        @Inject
        private AutorService autorService;
        @Inject
        private LibroService libroService;

        @Transactional
        @Override
        public int run(String... args) throws Exception {
            System.out.println("Inicio programa");

            Alumno a1 = new Alumno();
            a1.setNombre("lizbeth");

            Materia m1 = new Materia();

            m1.setNombre("2P. Avanzada");
            m1.setNumeroCreditos(4);

            Materia m2 = new Materia();

            m2.setNombre("P. Web");
            m2.setNumeroCreditos(6);

            List<Materia> listaMaterias = List.of(m1, m2);
            a1.setMaterias(listaMaterias);

            Materia m3 = new Materia();

            m3.setNombre("P.Distribuida");
            m3.setNumeroCreditos(8);

            Alumno a2 = new Alumno();
            a2.setNombre("Luis");
            a2.setMaterias(List.of(m3));

            Alumno a3 = new Alumno();
            a3.setNombre("Carlos");
            a3.setMaterias(List.of(m3));

            m3.setAlumnos(List.of(a2, a3));

            alumnoService.crear(a2);
            alumnoService.crear(a3);
            System.out.println("-----------Buscar materia por ID y listar sus alumnos-------------");

            Materia matBuscada = materiaService.buscarIdMateria(1);

            if (matBuscada != null) {
                System.out.println("Materia encontrada: " + matBuscada.getNombre());
                System.out.println("Lista de alumnos en esta materia:");
                for (Alumno al : matBuscada.getAlumnos()) {
                    System.out.println("  - " + al);
                }
            }
            System.out.println("-----------Buscar alumno por id y listar sus materias-------------");
            Alumno alumBuscado = alumnoService.buscarAlumnoporId(2);

            if (alumBuscado != null) {
                System.out.println("Alumno encontrado: " + alumBuscado.getNombre());
                System.out.println("Lista de materias que toma este alumno:");

                for (Materia mat : alumBuscado.getMaterias()) {
                    System.out.println("  - " + mat);
                }
            }
            System.out.println("-----------Deber 15-------------");
            // Datos para Estudiantes - Profesores
            Estudiante est1 = new Estudiante();
            est1.setCedula("1723456789");
            est1.setNombre("Lizbeth");
            est1.setApellido("Sánchez");
            est1.setFechaNacimiento(LocalDate.of(2002, 5, 12));
            est1.setGenero("Femenino");

            Profesor prof1 = new Profesor();
            prof1.setNombre("Dr. Edison ");
            prof1.setEscalafon("Principal");
            prof1.setLineaInvestigacion("Inteligencia Artificial");
            prof1.setPresupuestoInvestigacion(5000.0);

            // Asignar relaciones cruzadas
            prof1.setEstudiantes(new ArrayList<>(List.of(est1)));
            est1.setProfesores(new ArrayList<>(List.of(prof1)));

            profesorService.crear(prof1);

            // Datos para Autores - Libros
            Autor autor1 = new Autor();
            autor1.setNombre("Gabriel García Márquez");

            Libro libro1 = new Libro();
            libro1.setTitulo("Cien años de soledad");
            libro1.setIsbn("978-0307474728");

            autor1.setLibros(new ArrayList<>(List.of(libro1)));
            libro1.setAutores(new ArrayList<>(List.of(autor1)));

            autorService.crear(autor1);
            System.out.println("-----------Buscar estudiante por ID y listar los profesores-------------");
            Estudiante estBuscado = estudianteService.seleccionarPorId(1);
            if (estBuscado != null) {
                System.out.println("Estudiante: " + estBuscado.getNombre() + " " + estBuscado.getApellido());
                System.out.println("Profesores asignados:");
                for (Profesor prof : estBuscado.getProfesores()) {
                    System.out.println("  -  " + prof);
                }
            }
            System.out.println("-----------Buscar profesor por ID y listar sus estudiantes-------------");
            Profesor profBuscado = profesorService.buscarIdProfesor(1);
            if (profBuscado != null) {
                System.out.println("Profesor: " + profBuscado.getNombre());
                System.out.println("Estudiantes a su cargo:");
                for (Estudiante est : profBuscado.getEstudiantes()) {
                    System.out.println("  - " + est);
                }
            }
            System.out.println("-----------Buscar Autor por ID y listar los libros-------------");
            Autor autBuscado = autorService.buscarAutorporId(1);
            if (autBuscado != null) {
                System.out.println("Autor: " + autBuscado.getNombre());
                System.out.println("Libros publicados:");
                for (Libro lib : autBuscado.getLibros()) {
                    System.out.println("  - " + lib);
                }
            }
            System.out.println("-----------Buscar Libro por ID y listar sus autores-------------");
            Libro libBuscado = libroService.buscarLibroporId(1);
            if (libBuscado != null) {
                System.out.println("Libro: " + libBuscado.getTitulo());
                System.out.println("Autores del libro:");
                for (Autor aut : libBuscado.getAutores()) {
                    System.out.println("  - " + aut);
                }
            }
            return 0;
        }
    }
}
