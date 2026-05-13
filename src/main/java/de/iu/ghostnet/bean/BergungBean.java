package de.iu.ghostnet.bean;

import de.iu.ghostnet.entity.BergendePerson;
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
public class BergungBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private GeisternetzService geisternetzService;

    private Long geisternetzId;

    private BergendePerson bergendePerson;

    @PostConstruct
    public void init() {
        bergendePerson = new BergendePerson();
    }

    public String speichern() {
        if (geisternetzId == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Kein Geisternetz ausgewählt.", null));
            return null;
        }
        geisternetzService.uebernehmeBergung(geisternetzId, bergendePerson);
        FacesContext fc = FacesContext.getCurrentInstance();
        fc.getExternalContext().getFlash().setKeepMessages(true);
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Bergung für Geisternetz Nr. " + geisternetzId + " wurde übernommen.", null));
        return "offene-netze?faces-redirect=true";
    }

    public Long getGeisternetzId() {
        return geisternetzId;
    }

    public void setGeisternetzId(Long geisternetzId) {
        this.geisternetzId = geisternetzId;
    }

    public BergendePerson getBergendePerson() {
        return bergendePerson;
    }

    public void setBergendePerson(BergendePerson bergendePerson) {
        this.bergendePerson = bergendePerson;
    }
}
