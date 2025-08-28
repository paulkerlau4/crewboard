package com.paulkerlau4.crewBoard.bo.EmbeddedKeys;

import com.paulkerlau4.crewBoard.bo.Rules;
import com.paulkerlau4.crewBoard.bo.SlashFunds;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;


@Embeddable
public class RulesSlashFundsKey implements Serializable {
    @ManyToOne
    @JoinColumn(name = "RULES_id_rule")
    private Rules idRule;
    @ManyToOne
    @JoinColumn (name = "SLASH_FUNDS_id_slash_fund")
    private SlashFunds idSlashFund;

    public RulesSlashFundsKey() {
        super();
    }


    public RulesSlashFundsKey(Rules idRule, SlashFunds idSlashFund) {
        this.idRule = idRule;
        this.idSlashFund = idSlashFund;
    }

    public Rules getIdRule() {
        return idRule;
    }

    public void setIdRule(Rules idRule) {
        this.idRule = idRule;
    }

    public SlashFunds getIdSlashFund() {
        return idSlashFund;
    }

    public void setIdSlashFund(SlashFunds idSlashFund) {
        this.idSlashFund = idSlashFund;
    }
}
