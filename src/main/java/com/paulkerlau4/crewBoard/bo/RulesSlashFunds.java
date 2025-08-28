package com.paulkerlau4.crewBoard.bo;

import com.paulkerlau4.crewBoard.bo.EmbeddedKeys.RulesSlashFundsKey;
import jakarta.persistence.*;

@Entity
@Table (name = "rules_slash_funds")
public class RulesSlashFunds {
    @EmbeddedId
    private RulesSlashFundsKey idRulesSlashFunds;

    public RulesSlashFunds () {
        super();
    }

    public RulesSlashFunds(RulesSlashFundsKey idRulesSlashFunds) {
        this.idRulesSlashFunds = idRulesSlashFunds;
    }

    public RulesSlashFundsKey getIdRulesSlashFunds() {
        return idRulesSlashFunds;
    }

    public void setIdRulesSlashFunds(RulesSlashFundsKey idRulesSlashFunds) {
        this.idRulesSlashFunds = idRulesSlashFunds;
    }
}
