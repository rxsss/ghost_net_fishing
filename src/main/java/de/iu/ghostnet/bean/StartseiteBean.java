package de.iu.ghostnet.bean;

import de.iu.ghostnet.dao.GeisternetzDao;
import de.iu.ghostnet.entity.GeisternetzStatus;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@RequestScoped
public class StartseiteBean {

    @Inject
    private GeisternetzDao geisternetzDao;

    private long anzahlGemeldet;
    private long anzahlBergungBevorstehend;
    private long anzahlGeborgen;
    private long anzahlVerschollen;

    @PostConstruct
    public void init() {
        anzahlGemeldet = geisternetzDao.countByStatus(GeisternetzStatus.GEMELDET);
        anzahlBergungBevorstehend = geisternetzDao.countByStatus(GeisternetzStatus.BERGUNG_BEVORSTEHEND);
        anzahlGeborgen = geisternetzDao.countByStatus(GeisternetzStatus.GEBORGEN);
        anzahlVerschollen = geisternetzDao.countByStatus(GeisternetzStatus.VERSCHOLLEN);
    }

    public long getAnzahlGemeldet() {
        return anzahlGemeldet;
    }

    public long getAnzahlBergungBevorstehend() {
        return anzahlBergungBevorstehend;
    }

    public long getAnzahlGeborgen() {
        return anzahlGeborgen;
    }

    public long getAnzahlVerschollen() {
        return anzahlVerschollen;
    }
}
