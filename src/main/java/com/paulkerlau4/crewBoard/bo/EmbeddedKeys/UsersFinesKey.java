package com.paulkerlau4.crewBoard.bo.EmbeddedKeys;


import com.paulkerlau4.crewBoard.bo.Fines;
import com.paulkerlau4.crewBoard.bo.Users;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.io.Serializable;

@Embeddable
public class UsersFinesKey implements Serializable {
    @ManyToOne
    @JoinColumn (name = "USERS_id_user")
    private Users idUser;
    @ManyToOne
    @JoinColumn (name = "FINES_id_fine")
    private Fines idFine;

    public UsersFinesKey() {
        super();
    }


    public UsersFinesKey(Users idUser, Fines idFine) {
        this.idUser = idUser;
        this.idFine = idFine;
    }

    public Users getIdUser() {
        return idUser;
    }

    public void setIdUser(Users idUser) {
        this.idUser = idUser;
    }

    public Fines getIdFine() {
        return idFine;
    }

    public void setIdFine(Fines idFine) {
        this.idFine = idFine;
    }
}
