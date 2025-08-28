package com.paulkerlau4.crewBoard.bo;


import com.paulkerlau4.crewBoard.bo.EmbeddedKeys.UsersFinesKey;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table (name = "users_fines")
public class UsersFines {
    @EmbeddedId
    private UsersFinesKey idUsersFines;

    public UsersFines() {
        super();
    }

    public UsersFines(UsersFinesKey idUsersFines) {
        this.idUsersFines = idUsersFines;
    }

    public UsersFinesKey getIdUsersFines() {
        return idUsersFines;
    }

    public void setIdUsersFines(UsersFinesKey idUsersFines) {
        this.idUsersFines = idUsersFines;
    }
}
