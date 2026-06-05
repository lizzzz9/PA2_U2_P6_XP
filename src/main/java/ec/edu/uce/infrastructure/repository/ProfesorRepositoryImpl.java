package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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

    @Override
    public List<Profesor> seleccionarTodosCriteria() {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
        Root<Profesor> root = cq.from(Profesor.class);
        cq.select(root);
        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> seleccionarTituloCriteria(String titulo) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
        Root<Profesor> root = cq.from(Profesor.class);
        cq.select(root).where(cb.equal(root.get("titulo"), titulo));
        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> seleccionarEspecialidadCriteria(String especialidad) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
        Root<Profesor> root = cq.from(Profesor.class);
        cq.select(root).where(cb.equal(root.get("especialidad"), especialidad));
        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> seleccionarAñosExperienciaCriteria(int aniosExperiencia) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
        Root<Profesor> root = cq.from(Profesor.class);
        cq.select(root).where(cb.equal(root.get("aniosExperiencia"), aniosExperiencia));
        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> seleccionarSalarioCriteria(double salario) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
        Root<Profesor> root = cq.from(Profesor.class);
        cq.select(root).where(cb.equal(root.get("salario"), salario));
        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorApellidoCriteria(String apellido) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
        Root<Profesor> root = cq.from(Profesor.class);
        cq.select(root).where(cb.equal(root.get("apellido"), apellido));
        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> seleccionarPorRangoExperienciaCriteria(int aniosExperienciaInicio, int aniosExperienciaFin) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);
        Root<Profesor> root = cq.from(Profesor.class);
        Predicate rango = cb.between(root.get("aniosExperiencia"), aniosExperienciaInicio, aniosExperienciaFin);
        cq.select(root).where(rango);
        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public Long contarProfesoresCriteria() {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Profesor> root = cq.from(Profesor.class);
        cq.select(cb.count(root));
        return this.em.createQuery(cq).getSingleResult();
    }

}
