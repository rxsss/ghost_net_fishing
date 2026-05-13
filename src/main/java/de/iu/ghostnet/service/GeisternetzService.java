package de.iu.ghostnet.service;

import de.iu.ghostnet.entity.BergendePerson;
import de.iu.ghostnet.entity.Geisternetz;
import de.iu.ghostnet.entity.GeisternetzStatus;
import de.iu.ghostnet.entity.MeldendePerson;
import de.iu.ghostnet.entity.VerschollenMeldung;
import de.iu.ghostnet.dao.GeisternetzDao;
import jakarta.annotation.sql.DataSourceDefinition;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@DataSourceDefinition(
        name = "java:app/ghostnetDS",
        className = "com.mysql.cj.jdbc.MysqlDataSource",
        url = "jdbc:mysql://localhost:3306/ghostnet?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Europe/Berlin",
        user = "ghostnet_user",
        password = "ghostnet_pass"
)
@ApplicationScoped
public class GeisternetzService {

    @PersistenceContext(unitName = "ghostnetPU")
    private EntityManager entityManager;

    @Inject
    private GeisternetzDao geisternetzDao;

    @Transactional
    public void meldeGeisternetz(Geisternetz geisternetz, MeldendePerson meldendePerson) {
        entityManager.persist(meldendePerson);
        geisternetz.setMeldendePerson(meldendePerson);
        geisternetz.setStatus(GeisternetzStatus.GEMELDET);
        geisternetz.setMeldedatum(LocalDateTime.now());
        entityManager.persist(geisternetz);
    }

    @Transactional
    public void uebernehmeBergung(Long geisternetzId, BergendePerson bergendePerson) {
        Geisternetz geisternetz = geisternetzDao.findById(geisternetzId);
        if (geisternetz == null || geisternetz.getStatus() != GeisternetzStatus.GEMELDET) {
            return;
        }
        entityManager.persist(bergendePerson);
        geisternetz.setBergendePerson(bergendePerson);
        geisternetz.setStatus(GeisternetzStatus.BERGUNG_BEVORSTEHEND);
        geisternetz.setBergungEingetragenAm(LocalDateTime.now());
    }

    @Transactional
    public void meldeAlsGeborgen(Long geisternetzId) {
        Geisternetz geisternetz = geisternetzDao.findById(geisternetzId);
        if (geisternetz == null || geisternetz.getStatus() != GeisternetzStatus.BERGUNG_BEVORSTEHEND) {
            return;
        }
        geisternetz.setStatus(GeisternetzStatus.GEBORGEN);
        geisternetz.setGeborgenAm(LocalDateTime.now());
    }

    @Transactional
    public void meldeAlsVerschollen(Long geisternetzId, VerschollenMeldung verschollenMeldung) {
        Geisternetz geisternetz = geisternetzDao.findById(geisternetzId);
        if (geisternetz == null) {
            return;
        }
        verschollenMeldung.setGemeldetAm(LocalDateTime.now());
        entityManager.persist(verschollenMeldung);
        geisternetz.setVerschollenMeldung(verschollenMeldung);
        geisternetz.setStatus(GeisternetzStatus.VERSCHOLLEN);
    }

    public List<Geisternetz> findeOffeneGeisternetze() {
        return geisternetzDao.findOffeneNetze();
    }
}
