package com.paulkerlau4.crewBoard.bo;

import jakarta.persistence.*;

@Entity
@Table(name = "rules")
public class Rules {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rule")
    private Long idRule;
    @Column(name = "name_rule", nullable = false)
    private String nameRule;
    @Column(name = "cost",  nullable = false)
    private double cost;

    public Rules() {
        super();
    }

    public Rules(Long idRule, String nameRule, double cost) {
        this.idRule = idRule;
        this.nameRule = nameRule;
        this.cost = cost;
    }

    public Long getIdRule() {
        return idRule;
    }

    public void setIdRule(Long idRule) {
        this.idRule = idRule;
    }

    public String getNameRule() {
        return nameRule;
    }

    public void setNameRule(String nameRule) {
        this.nameRule = nameRule;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
}
