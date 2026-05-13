package de.iu.ghostnet.bean;

import de.iu.ghostnet.entity.Geisternetz;
import de.iu.ghostnet.service.GeisternetzService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class OffeneNetzeBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private GeisternetzService geisternetzService;

    private List<Geisternetz> offeneNetze;

    @PostConstruct
    public void init() {
        offeneNetze = new ArrayList<>(geisternetzService.findeOffeneGeisternetze());
    }

    public void markiereAlsGeborgen(Long geisternetzId) {
        geisternetzService.meldeAlsGeborgen(geisternetzId);
        offeneNetze = new ArrayList<>(geisternetzService.findeOffeneGeisternetze());
    }

    public List<Geisternetz> getOffeneNetze() {
        return offeneNetze;
    }

    public void setOffeneNetze(List<Geisternetz> offeneNetze) {
        this.offeneNetze = offeneNetze;
    }
}
