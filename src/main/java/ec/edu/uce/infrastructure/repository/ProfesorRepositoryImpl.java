package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped

@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionarPorId(Integer id) {

        if (id == null)
            return null;
        return this.em.find(Profesor.class, id);

    }

    @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {

        if (id == null)
            return;

        Profesor prof = this.seleccionarPorId(id);
        if (prof != null) {
            this.em.remove(prof);
        }

    }

    // 1.Query
    // 1.1 TypedQuery
    @Override
    public List<Profesor> seleccionarTodos() {
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p", Profesor.class);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarTitulo(String titulo) {
        TypedQuery<Profesor> miQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.titulo = :titulo",
                Profesor.class);
        miQuery.setParameter("titulo", titulo);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarEspecialidad(String especialidad) {
        TypedQuery<Profesor> miQuery = this.em.createQuery(
                "SELECT p FROM Profesor p WHERE p.especialidad = :especialidad", Profesor.class);
        miQuery.setParameter("especialidad", especialidad);

        return miQuery.getResultList();

    }

    @Override
    public List<Profesor> seleccionarAñosExperiencia(int aniosExperiencia) {
        TypedQuery<Profesor> miQuery = this.em.createQuery(
                "SELECT p FROM Profesor p WHERE p.aniosExperiencia = :aniosExperiencia", Profesor.class);
        miQuery.setParameter("aniosExperiencia", aniosExperiencia);

        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarSalario(double salario) {
        TypedQuery<Profesor> miQuery = this.em.createNamedQuery("Profesor.buscarPorSalario", Profesor.class);
        miQuery.setParameter("salario", salario);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorApellido(String apellido) {
        TypedQuery<Profesor> miQuery = this.em.createNamedQuery("Profesor.buscarPorApellido", Profesor.class);
        miQuery.setParameter("apellido", apellido);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorRangoExperiencia(int aniosExperienciaInicio, int aniosExperienciaFin) {
        TypedQuery<Profesor> miQuery = this.em.createNamedQuery("Profesor.buscarPorRangoExperiencia", Profesor.class);
        miQuery.setParameter("inicio", aniosExperienciaInicio);
        miQuery.setParameter("fin", aniosExperienciaFin);
        return miQuery.getResultList();
    }

    @Override
    public Long contarProfesores() {
        TypedQuery<Long> miQuery = this.em.createNamedQuery("Profesor.contar", Long.class);
        return miQuery.getSingleResult();

    }

    // NATIVE query
    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarTodosNative() {
        Query miQuery = this.em.createNativeQuery("SELECT * FROM profesor", Profesor.class);
        return miQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarTituloNative(String titulo) {
        Query miQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_titulo = :titulo", Profesor.class);
        miQuery.setParameter("titulo", titulo);
        return miQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarEspecialidadNative(String especialidad) {
        Query miQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_especialidad = :especialidad",
                Profesor.class);
        miQuery.setParameter("especialidad", especialidad);
        return miQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarAñosExperienciaNative(int aniosExperiencia) {
        Query miQuery = this.em.createNativeQuery(
                "SELECT * FROM profesor WHERE prof_anios_experiencia = :aniosExperiencia",
                Profesor.class);
        miQuery.setParameter("aniosExperiencia", aniosExperiencia);
        return miQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> seleccionarSalarioNative(double salario) {
        Query miQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_salario = :salario",
                Profesor.class);
        miQuery.setParameter("salario", salario);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorApellidoNative(String apellido) {
        Query miQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_apellido = :apellido",
                Profesor.class);
        miQuery.setParameter("apellido", apellido);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorRangoExperienciaNative(int aniosExperienciaInicio, int aniosExperienciaFin) {
        Query miQuery = this.em.createNativeQuery(
                "SELECT * FROM profesor WHERE prof_anios_experiencia BETWEEN :inicio AND :fin", Profesor.class);
        miQuery.setParameter("inicio", aniosExperienciaInicio);
        miQuery.setParameter("fin", aniosExperienciaFin);
        return miQuery.getResultList();

    }

    @Override
    public Long contarProfesoresNative() {
        Query miQuery = this.em.createNativeQuery("SELECT COUNT(*) FROM profesor");
        Number total = (Number) miQuery.getSingleResult();
        return total.longValue();
    }

}
