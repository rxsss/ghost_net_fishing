package de.iu.ghostnet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "geisternetz")
public class Geisternetz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal latitude;

    private BigDecimal longitude;

    private String geschaetzteGroesse;

    private String beschreibung;

    @Enumerated(EnumType.STRING)
    private GeisternetzStatus status = GeisternetzStatus.GEMELDET;

    private LocalDateTime meldedatum;

    private LocalDateTime bergungEingetragenAm;

    private LocalDateTime geborgenAm;

    @ManyToOne
    @JoinColumn(name = "meldende_person_id")
    private MeldendePerson meldendePerson;

    @ManyToOne
    @JoinColumn(name = "bergende_person_id")
    private BergendePerson bergendePerson;

    @OneToOne
    @JoinColumn(name = "verschollen_meldung_id")
    private VerschollenMeldung verschollenMeldung;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public String getGeschaetzteGroesse() {
        return geschaetzteGroesse;
    }

    public void setGeschaetzteGroesse(String geschaetzteGroesse) {
        this.geschaetzteGroesse = geschaetzteGroesse;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public GeisternetzStatus getStatus() {
        return status;
    }

    public void setStatus(GeisternetzStatus status) {
        this.status = status;
    }

    public LocalDateTime getMeldedatum() {
        return meldedatum;
    }

    public void setMeldedatum(LocalDateTime meldedatum) {
        this.meldedatum = meldedatum;
    }

    public LocalDateTime getBergungEingetragenAm() {
        return bergungEingetragenAm;
    }

    public void setBergungEingetragenAm(LocalDateTime bergungEingetragenAm) {
        this.bergungEingetragenAm = bergungEingetragenAm;
    }

    public LocalDateTime getGeborgenAm() {
        return geborgenAm;
    }

    public void setGeborgenAm(LocalDateTime geborgenAm) {
        this.geborgenAm = geborgenAm;
    }

    public MeldendePerson getMeldendePerson() {
        return meldendePerson;
    }

    public void setMeldendePerson(MeldendePerson meldendePerson) {
        this.meldendePerson = meldendePerson;
    }

    public BergendePerson getBergendePerson() {
        return bergendePerson;
    }

    public void setBergendePerson(BergendePerson bergendePerson) {
        this.bergendePerson = bergendePerson;
    }

    public VerschollenMeldung getVerschollenMeldung() {
        return verschollenMeldung;
    }

    public void setVerschollenMeldung(VerschollenMeldung verschollenMeldung) {
        this.verschollenMeldung = verschollenMeldung;
    }
}
