package com.paulkerlau4.crewBoard.bo;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "Status")
public class Status implements Serializable {
    @Id
    @Column(name = "id_status")
    private Long idStatus;
    @Column (name = "wording",  nullable = false)
    private String wording;

    public Status() {
        super();
    }

    public Status(Long idStatus, String wording) {
        this.idStatus = idStatus;
        this.wording = wording;
    }

    public Long getIdStatus() {
        return idStatus;
    }

    public void setIdStatus(Long idStatus) {
        this.idStatus = idStatus;
    }

    public String getWording() {
        return wording;
    }

    public void setWording(String wording) {
        this.wording = wording;
    }
}
