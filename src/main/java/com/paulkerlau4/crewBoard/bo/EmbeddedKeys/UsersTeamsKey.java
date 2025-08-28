package com.paulkerlau4.crewBoard.bo.EmbeddedKeys;

import com.paulkerlau4.crewBoard.bo.Teams;
import com.paulkerlau4.crewBoard.bo.Users;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;
@Embeddable
public class UsersTeamsKey implements Serializable {
    @ManyToOne
    @JoinColumn (name = "TEAMS_id_team")
    private Teams idTeam;
    @ManyToOne
    @JoinColumn (name = "USERS_id_user")
    private Users idUser;

    public UsersTeamsKey() {
        super();
    }

    public UsersTeamsKey(Teams idTeam, Users idUser) {
        this.idTeam = idTeam;
        this.idUser = idUser;
    }

    public Teams getIdTeam() {
        return idTeam;
    }

    public void setIdTeam(Teams idTeam) {
        this.idTeam = idTeam;
    }

    public Users getIdUser() {
        return idUser;
    }

    public void setIdUser(Users idUser) {
        this.idUser = idUser;
    }
}

