package ec.edu.uce.infrastructure.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped

@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {

        if (id == null)
            return null;
        return this.em.find(Estudiante.class, id);

    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.em.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {

        if (id == null)
            return;

        Estudiante est = this.seleccionarPorId(id);
        if (est != null) {
            this.em.remove(est);
        }

    }

    // 1.Query(JPQL Query)
    // 1.1 TypedQuery
    @Override
    public List<Estudiante> seleccionarTodos() {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return miQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarNombre(String nombre) {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nombre1",
                Estudiante.class);
        miQuery.setParameter("nombre1", nombre);// en esta variable me remplaza por un valor del nombre1 al nombre
        return miQuery.getResultList();
    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {

        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula",
                Estudiante.class);

        miQuery.setParameter("cedula", cedula);

        return miQuery.getResultList().getLast();
    }
    // 1.2 NamedQuery

    @Override
    public List<Estudiante> seleccionarPorGenero(String genero) {
        Query myQuery = this.em.createNamedQuery("Estudiante.buscarPorGenero");
        myQuery.setParameter("genero", genero);
        return (List<Estudiante>) myQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorGeneroTyped(String genero) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorGenero", Estudiante.class);
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorApellido(String apellido) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorApellido", Estudiante.class);
        myQuery.setParameter("apellido", apellido);
        return myQuery.getResultList();

    }

    @Override
    public List<Estudiante> seleccionarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);
        myQuery.setParameter("inicio", fechaInicio);
        myQuery.setParameter("fin", fechaFin);
        return myQuery.getResultList();
    }

    @Override
    public Long contarEstudiantes() {
        TypedQuery<Long> myQuery = this.em.createNamedQuery("Estudiante.contar", Long.class);
        return myQuery.getSingleResult();

    }

    // NATIVE QUERY
    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarTodosNative() {
        Query myQuery = this.em.createNativeQuery("SELECT *FROM estudiante", Estudiante.class);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarNombreNative(String nombre) {
        Query miQuery = this.em.createNativeQuery("SELECT * FROM estudiante WHERE estu_nombre = :nombre1",
                Estudiante.class);
        miQuery.setParameter("nombre1", nombre);
        return miQuery.getResultList();
    }

    @Override
    public Estudiante seleccionarPorCedulaNative(String cedula) {
        Query miQuery = this.em.createNativeQuery("SELECT * FROM estudiante WHERE estu_cedula = :cedula",
                Estudiante.class);
        miQuery.setParameter("cedula", cedula);
        List<Estudiante> resultados = miQuery.getResultList();
        if (!resultados.isEmpty()) {
            return resultados.get(0);
        }
        return null;
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarPorGeneroNative(String genero) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM estudiante WHERE estu_genero = :genero",
                Estudiante.class);
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarPorGeneroTypedNative(String genero) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM estudiante WHERE estu_genero = :genero",
                Estudiante.class);
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarPorApellidoNative(String apellido) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM estudiante WHERE estu_apellido = :apellido",
                Estudiante.class);
        myQuery.setParameter("apellido", apellido);
        return myQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarPorRangoFechasNative(LocalDate fechaInicio, LocalDate fechaFin) {
        Query myQuery = this.em.createNativeQuery(
                "SELECT * FROM estudiante WHERE estu_fecha_nacimiento BETWEEN :inicio AND :fin", Estudiante.class);
        myQuery.setParameter("inicio", fechaInicio);
        myQuery.setParameter("fin", fechaFin);
        return myQuery.getResultList();
    }

    @Override
    public Long contarEstudiantesNative() {
        Query myQuery = this.em.createNativeQuery("SELECT COUNT(*) FROM estudiante");
        Number total = (Number) myQuery.getSingleResult();
        return total.longValue();
    }

}
