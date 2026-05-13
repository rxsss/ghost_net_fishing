package de.iu.ghostnet.bean;

import de.iu.ghostnet.entity.Geisternetz;
import de.iu.ghostnet.entity.MeldendePerson;
import de.iu.ghostnet.service.GeisternetzService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@RequestScoped
public class GeisternetzMeldenBean {

    @Inject
    private GeisternetzService geisternetzService;

    private Geisternetz geisternetz;

    private MeldendePerson meldendePerson;

    @PostConstruct
    public void init() {
        geisternetz = new Geisternetz();
        meldendePerson = new MeldendePerson();
        meldendePerson.setAnonym(true);
    }

    public String speichern() {
        if (!meldendePerson.isAnonym() && !pflichtfelderGueltig()) {
            return null;
        }
        geisternetzService.meldeGeisternetz(geisternetz, meldendePerson);
        FacesContext fc = FacesContext.getCurrentInstance();
        fc.getExternalContext().getFlash().setKeepMessages(true);
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Geisternetz wurde erfolgreich gemeldet.", null));
        return "offene-netze?faces-redirect=true";
    }

    private boolean pflichtfelderGueltig() {
        boolean gueltig = true;
        FacesContext ctx = FacesContext.getCurrentInstance();
        if (meldendePerson.getName() == null || meldendePerson.getName().isBlank()) {
            ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Name ist erforderlich, wenn die Meldung nicht anonym erfolgt.", null));
            gueltig = false;
        }
        if (meldendePerson.getTelefonnummer() == null || meldendePerson.getTelefonnummer().isBlank()) {
            ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Telefonnummer ist erforderlich, wenn die Meldung nicht anonym erfolgt.", null));
            gueltig = false;
        }
        return gueltig;
    }

    public Geisternetz getGeisternetz() {
        return geisternetz;
    }

    public void setGeisternetz(Geisternetz geisternetz) {
        this.geisternetz = geisternetz;
    }

    public MeldendePerson getMeldendePerson() {
        return meldendePerson;
    }

    public void setMeldendePerson(MeldendePerson meldendePerson) {
        this.meldendePerson = meldendePerson;
    }
}
