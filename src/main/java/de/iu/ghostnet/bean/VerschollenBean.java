package de.iu.ghostnet.bean;

import de.iu.ghostnet.entity.VerschollenMeldung;
import de.iu.ghostnet.service.GeisternetzService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named
@ViewScoped
public class VerschollenBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private GeisternetzService geisternetzService;

    private Long geisternetzId;

    private VerschollenMeldung verschollenMeldung;

    @PostConstruct
    public void init() {
        verschollenMeldung = new VerschollenMeldung();
    }

    public String speichern() {
        if (geisternetzId == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Kein Geisternetz ausgewählt.", null));
            return null;
        }
        geisternetzService.meldeAlsVerschollen(geisternetzId, verschollenMeldung);
        FacesContext fc = FacesContext.getCurrentInstance();
        fc.getExternalContext().getFlash().setKeepMessages(true);
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Geisternetz Nr. " + geisternetzId + " wurde als verschollen gemeldet.", null));
        return "offene-netze?faces-redirect=true";
    }

    public Long getGeisternetzId() {
        return geisternetzId;
    }

    public void setGeisternetzId(Long geisternetzId) {
        this.geisternetzId = geisternetzId;
    }

    public VerschollenMeldung getVerschollenMeldung() {
        return verschollenMeldung;
    }

    public void setVerschollenMeldung(VerschollenMeldung verschollenMeldung) {
        this.verschollenMeldung = verschollenMeldung;
    }
}
