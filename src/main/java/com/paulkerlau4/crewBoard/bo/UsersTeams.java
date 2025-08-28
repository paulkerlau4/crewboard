package com.paulkerlau4.crewBoard.bo;

import com.paulkerlau4.crewBoard.bo.EmbeddedKeys.UsersTeamsKey;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.io.Serializable;
@Entity
@Table(name = "users_teams")
public class UsersTeams implements Serializable {
    @EmbeddedId
    private UsersTeamsKey idUsersTeams;

    public UsersTeams(){
        super();
    }

    public UsersTeams(UsersTeamsKey idUsersTeams) {
        this.idUsersTeams = idUsersTeams;
    }

    public UsersTeamsKey getIdUsersTeams() {
        return idUsersTeams;
    }

    public void setIdUsersTeam(UsersTeamsKey idUsersTeams) {
        this.idUsersTeams = idUsersTeams;
    }
}
