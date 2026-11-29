package com.hatocontrol.accesodatos;

import com.hatocontrol.modelo.Dueno;
import java.util.List;
import java.util.Optional;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class RepositorioDuenosBD implements IRepositorioDuenos {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void guardar(Dueno dueno) {
        if (dueno.getId() == null) {
            em.persist(dueno);
        } else {
            em.merge(dueno);
        }
    }

    @Override
    public Optional<Dueno> buscarPorNombre(Long fincaId, String nombre) {
        return em.createQuery("select d from Dueno d where d.finca.id = :finca and lower(d.nombre) = lower(:nombre)", Dueno.class)
                .setParameter("finca", fincaId)
                .setParameter("nombre", nombre)
                .getResultStream().findFirst();
    }

    @Override
    public List<Dueno> listar(Long fincaId) {
        return em.createQuery("select d from Dueno d where d.finca.id = :finca order by lower(d.nombre)", Dueno.class)
                .setParameter("finca", fincaId)
                .getResultList();
    }

    @Override
    public long contarAnimales(Long duenoId) {
        return em.createQuery("select count(a) from Animal a where a.dueno.id = :dueno", Long.class)
                .setParameter("dueno", duenoId)
                .getSingleResult();
    }
}
