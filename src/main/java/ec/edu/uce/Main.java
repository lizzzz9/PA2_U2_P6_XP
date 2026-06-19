package ec.edu.uce;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AutorService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Autor;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Libro;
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
        private ProfesorService profesorService;

        @Inject
        private AutorService autorService;

        @Override
        public int run(String... args) {
            System.out.println("--------------Entidad Estudiante-Profesor : One To Many --------------");

            Profesor prof = new Profesor();
            prof.setNombre("Dr. Edison Jaramillo");
            prof.setEscalafon("Principal A1");
            prof.setLineaInvestigacion("Procesamiento de Lenguaje Natural en Kichwa");
            prof.setPresupuestoInvestigacion(Double.valueOf(12500.50));

            Estudiante e1 = new Estudiante();
            e1.setNombreCompleto("Carlos Ivan Andrade");
            e1.setTemaTesis("Desarrollo de un traductor automático utilizando Transformers");
            e1.setPorcentajeAvance(65);
            e1.setPromedioPonderadoAcumulado(9.12);
            e1.setProfesor(prof);

            Estudiante e2 = new Estudiante();
            e2.setNombreCompleto("Ana Belén Flores");
            e2.setTemaTesis("Análisis de sentimiento en textos antiguos mediante Redes Neuronales Recurrentes");
            e2.setPorcentajeAvance(20);
            e2.setPromedioPonderadoAcumulado(8.85);
            e2.setProfesor(prof);

            List<Estudiante> tesistas = new ArrayList<>();
            tesistas.add(e1);
            tesistas.add(e2);

            prof.setEstudiantes(tesistas);

            profesorService.crear(prof);

            System.out.println("--------------Entidad Autor-Libro : One To Many --------------");
            Autor autor = new Autor();
            autor.setNombre("Gabriel García Márquez");

            Libro l1 = new Libro();
            l1.setTitulo("Cien años de soledad");
            l1.setIsbn("978-0307474728");
            l1.setAutor(autor);

            Libro l2 = new Libro();
            l2.setTitulo("El amor en los tiempos del cólera");
            l2.setIsbn("978-0307387264");
            l2.setAutor(autor);

            List<Libro> libros = new ArrayList<>();
            libros.add(l1);
            libros.add(l2);
            autor.setLibros(libros);
            autorService.crear(autor);

            return 0;
        }
    }

}
