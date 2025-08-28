package com.paulkerlau4.crewBoard.bo;

import jakarta.persistence.*;

import java.io.Serializable;
@Entity
@Table (name = "matchs")
public class Matchs implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_match")
    private Long idMatch;
    @Column (name = "home_team",  nullable = false)
    private String homeTeam;
    @Column (name = "away_team", nullable = false)
    private String awayTeam;
    @Column (name = "provide_drivers", nullable = false)
    private boolean provideDrivers;
    @Column (name = "provide_beers",  nullable = false)
    private boolean provideBeers;
    @Column (name = "provide_meal", nullable = false)
    private boolean provideMeal;
    @Column (name = "provide_tasks",  nullable = false)
    private boolean provideTasks;
    @ManyToOne
    @JoinColumn (name = "TEAMS_id_team")
    private Teams idTeam;

    public Matchs() {
        super();
    }

    public Matchs(Long idMatch, String homeTeam, String awayTeam, boolean provideDrivers, boolean provideBeers, boolean provideMeal, boolean provideTasks, Teams idTeam) {
        this.idMatch = idMatch;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.provideDrivers = provideDrivers;
        this.provideBeers = provideBeers;
        this.provideMeal = provideMeal;
        this.provideTasks = provideTasks;
        this.idTeam = idTeam;
    }

    public Long getIdMatch() {
        return idMatch;
    }

    public void setIdMatch(Long idMatch) {
        this.idMatch = idMatch;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public void setHomeTeam(String homeTeam) {
        this.homeTeam = homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public void setAwayTeam(String awayTeam) {
        this.awayTeam = awayTeam;
    }

    public boolean isProvideDrivers() {
        return provideDrivers;
    }

    public void setProvideDrivers(boolean provideDrivers) {
        this.provideDrivers = provideDrivers;
    }

    public boolean isProvideBeers() {
        return provideBeers;
    }

    public void setProvideBeers(boolean provideBeers) {
        this.provideBeers = provideBeers;
    }

    public boolean isProvideMeal() {
        return provideMeal;
    }

    public void setProvideMeal(boolean provideMeal) {
        this.provideMeal = provideMeal;
    }

    public boolean isProvideTasks() {
        return provideTasks;
    }

    public void setProvideTasks(boolean provideTasks) {
        this.provideTasks = provideTasks;
    }

    public Teams getIdTeam() {
        return idTeam;
    }

    public void setIdTeam(Teams idTeam) {
        this.idTeam = idTeam;
    }
}
