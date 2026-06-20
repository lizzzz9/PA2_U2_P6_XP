package ec.edu.uce;

import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Materia;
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

        @Transactional
        @Override
        public int run(String... args) throws Exception {
            System.out.println("Inicio programa");
            /*
             * Alumno a1 = new Alumno();
             * a1.setNombre("lizbeth");
             * 
             * Materia m1 = new Materia();
             * 
             * m1.setNombre("2P. Avanzada");
             * m1.setNumeroCreditos(4);
             * 
             * Materia m2 = new Materia();
             * 
             * m1.setNombre("P. Web");
             * m1.setNumeroCreditos(6);
             * 
             * List<Materia> listaMaterias = List.of(m1, m2);
             * a1.setMaterias(listaMaterias);
             * 
             */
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

            System.out.print("consultar materia por id");
            Materia matBuscada = materiaService.buscarIdMateria(1);
            System.out.println(matBuscada);

            for (Alumno a : alumnoService.seleccionarLista()) {
                System.out.println(a);
            }
            System.out.println("--- Consultando alumno desde el Main ---");

            int idBuscado = 1;

            Alumno alumnoConsultado = alumnoService.obtenerAlumnoPorId(idBuscado);

            if (alumnoConsultado != null) {
                int totalMaterias = alumnoConsultado.getMaterias().size();

                System.out.println("Estudiante: " + alumnoConsultado.getNombre());
                System.out.println("Inscrito en: " + totalMaterias + " materias.");
            } else {
                System.out.println("No se encontró el alumno con ID: " + idBuscado);
            }

            return 0;
        }
    }

}
