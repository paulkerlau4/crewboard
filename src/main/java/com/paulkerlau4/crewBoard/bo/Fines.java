package com.paulkerlau4.crewBoard.bo;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table (name = "fines")
public class Fines implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_fine")
    private Long idFine;
    @Column (name = "numbers_fines", nullable = false)
    private int numberOfFines;
    @Column (name = "date_fine",  nullable = false)
    private Date dateFine;
    @ManyToOne
    @JoinColumns({
            @JoinColumn(name= "RULES_id_rule"),
            @JoinColumn(name = "SLASH_FUNDS_id_slash_fund")
    })
    private RulesSlashFunds idRulesSlashFunds;

    public Fines() {
        super();
    }

    public Fines(Long idFine, int numberOfFines, Date dateFine, RulesSlashFunds idRulesSlashFunds) {
        this.idFine = idFine;
        this.numberOfFines = numberOfFines;
        this.dateFine = dateFine;
        this.idRulesSlashFunds = idRulesSlashFunds;
    }

    public Long getIdFine() {
        return idFine;
    }

    public void setIdFine(Long idFine) {
        this.idFine = idFine;
    }

    public int getNumberOfFines() {
        return numberOfFines;
    }

    public void setNumberOfFines(int numberOfFines) {
        this.numberOfFines = numberOfFines;
    }

    public Date getDateFine() {
        return dateFine;
    }

    public void setDateFine(Date dateFine) {
        this.dateFine = dateFine;
    }

    public RulesSlashFunds getIdRulesSlashFunds() {
        return idRulesSlashFunds;
    }

    public void setIdRulesSlashFunds(RulesSlashFunds idRulesSlashFunds) {
        this.idRulesSlashFunds = idRulesSlashFunds;
    }
}
