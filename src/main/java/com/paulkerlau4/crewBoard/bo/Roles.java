package com.paulkerlau4.crewBoard.bo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "roles")
public class Roles {
    @Id
    @Column(name = "id_role")
    private Long idRole;
    @Column (name = "wording", unique = true, nullable = false)
    private String wording;

    public Roles() {
        super();
    }

    public Roles(Long idRole, String wording) {
        this.idRole = idRole;
        this.wording = wording;
    }

    public Long getIdRole() {
        return idRole;
    }

    public void setIdRole(Long idRole) {
        this.idRole = idRole;
    }

    public String getWording() {
        return wording;
    }

    public void setWording(String wording) {
        this.wording = wording;
    }
}
