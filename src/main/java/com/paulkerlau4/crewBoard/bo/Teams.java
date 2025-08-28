package com.paulkerlau4.crewBoard.bo;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "teams")
public class Teams implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTeam;
    @Column (name = "team_name",  nullable = false)
    private String teamName;
    @Column (name = "code_name",   unique = true, nullable = false)
    private String codeName;
    @Column (name = "creation_date", nullable = false)
    private Date creationDate;
    @ManyToOne
    @JoinColumn(name = "STATUS_id_status")
    private Status id_status;

    public Teams() {
        super();
    }

    public Teams(Long idTeam, String teamName, String codeName, Date creationDate, Status id_status) {
        this.idTeam = idTeam;
        this.teamName = teamName;
        this.codeName = codeName;
        this.creationDate = creationDate;
        this.id_status = id_status;
    }

    public Long getIdTeam() {
        return idTeam;
    }

    public void setIdTeam(Long idTeam) {
        this.idTeam = idTeam;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getCodeName() {
        return codeName;
    }

    public void setCodeName(String codeName) {
        this.codeName = codeName;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public Status getId_status() {
        return id_status;
    }

    public void setId_status(Status id_status) {
        this.id_status = id_status;
    }
}
