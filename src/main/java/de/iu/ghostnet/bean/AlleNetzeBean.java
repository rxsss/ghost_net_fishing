package de.iu.ghostnet.bean;

import de.iu.ghostnet.dao.GeisternetzDao;
import de.iu.ghostnet.entity.Geisternetz;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named
@RequestScoped
public class AlleNetzeBean {

    @Inject
    private GeisternetzDao geisternetzDao;

    private List<Geisternetz> alleNetze;

    @PostConstruct
    public void init() {
        alleNetze = geisternetzDao.findAllNetze();
    }

    public List<Geisternetz> getAlleNetze() {
        return alleNetze;
    }
}
