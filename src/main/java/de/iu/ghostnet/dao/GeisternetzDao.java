package de.iu.ghostnet.dao;

import de.iu.ghostnet.entity.Geisternetz;
import de.iu.ghostnet.entity.GeisternetzStatus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@ApplicationScoped
public class GeisternetzDao {

    @PersistenceContext(unitName = "ghostnetPU")
    private EntityManager entityManager;

    public void save(Geisternetz geisternetz) {
        entityManager.persist(geisternetz);
    }

    public Geisternetz findById(Long id) {
        return entityManager.find(Geisternetz.class, id);
    }

    public List<Geisternetz> findOffeneNetze() {
        return entityManager.createQuery(
                "select g from Geisternetz g where g.status = :status order by g.id",
                Geisternetz.class)
                .setParameter("status", GeisternetzStatus.GEMELDET)
                .getResultList();
    }

    public List<Geisternetz> findAllNetze() {
        return entityManager.createQuery(
                "select g from Geisternetz g order by g.id",
                Geisternetz.class)
                .getResultList();
    }

    public long countByStatus(GeisternetzStatus status) {
        return entityManager.createQuery(
                "select count(g) from Geisternetz g where g.status = :status",
                Long.class)
                .setParameter("status", status)
                .getSingleResult();
    }
}
