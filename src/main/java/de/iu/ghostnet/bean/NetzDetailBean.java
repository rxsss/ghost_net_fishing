package de.iu.ghostnet.bean;

import de.iu.ghostnet.dao.GeisternetzDao;
import de.iu.ghostnet.entity.Geisternetz;
import de.iu.ghostnet.service.GeisternetzService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named
@ViewScoped
public class NetzDetailBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private GeisternetzDao geisternetzDao;

    @Inject
    private GeisternetzService geisternetzService;

    private Long geisternetzId;

    private Geisternetz geisternetz;

    private String fromPage;

    public Geisternetz getGeisternetz() {
        if (geisternetz == null && geisternetzId != null) {
            geisternetz = geisternetzDao.findById(geisternetzId);
        }
        return geisternetz;
    }

    public String markiereAlsGeborgen() {
        if (geisternetzId != null) {
            geisternetzService.meldeAlsGeborgen(geisternetzId);
            geisternetz = null;
            FacesContext fc = FacesContext.getCurrentInstance();
            fc.getExternalContext().getFlash().setKeepMessages(true);
            fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Geisternetz Nr. " + geisternetzId + " wurde als geborgen markiert.", null));
        }
        return "netz-detail?faces-redirect=true&netzId=" + geisternetzId;
    }

    public Long getGeisternetzId() {
        return geisternetzId;
    }

    public void setGeisternetzId(Long geisternetzId) {
        this.geisternetzId = geisternetzId;
        this.geisternetz = null;
    }

    public String getFromPage() {
        return (fromPage != null && !fromPage.isBlank()) ? fromPage : "alle-netze";
    }

    public void setFromPage(String fromPage) {
        this.fromPage = fromPage;
    }
}
