package com.paulkerlau4.crewBoard.bo;

import jakarta.persistence.*;

import java.io.Serializable;
@Entity
@Table (name = "slash_funds")
public class SlashFunds implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fund")
    private Long idFund;
    @Column (name = "total_fund", nullable = false)
    private double totalFund;
    @ManyToOne
    @JoinColumn (name = "TEAMS_id_team")
    private Teams idTeam;
    public SlashFunds() {
        super();
    }

    public SlashFunds(Long idFund, double totalFund, Teams idTeam) {
        this.idFund = idFund;
        this.totalFund = totalFund;
        this.idTeam = idTeam;
    }

    public Long getIdFund() {
        return idFund;
    }

    public void setIdFund(Long idFund) {
        this.idFund = idFund;
    }

    public double getTotalFund() {
        return totalFund;
    }

    public void setTotalFund(double totalFund) {
        this.totalFund = totalFund;
    }

    public Teams getIdTeam() {
        return idTeam;
    }

    public void setIdTeam(Teams idTeam) {
        this.idTeam = idTeam;
    }
}
