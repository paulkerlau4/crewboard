package com.paulkerlau4.crewBoard.bo;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table (name = "users")
public class Users implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_user")
    private Long idUser;
    @Column (name = "first_name", nullable = false, length = 50)
    private String firstName;
    @Column (name = "surname", nullable = false, length = 50)
    private String surname;
    @Column (name = "city",  nullable = false, length = 200)
    private String city;
    @Column (name = "email",  nullable = false, unique = true)
    private String email;
    @Column (name = "password",  nullable = false, length = 50)
    private String password;
    @Column (name = "birthdate")
    private String birthdate;
    @Column (name = "gender",   nullable = false)
    private String gender;
    @Column (name = "phone", length = 10)
    private String phone;
    @Column (name = "num_match_duties")
    private int numMatchDuties;
    @Column (name = "num_driver")
    private int numDriver;
    @ManyToOne
    @JoinColumn (name = "ROLES_id_role", nullable = false)
    private Roles idRole;

    public Users() {
        super();
    }

    public Users(Long idUser, String firstName, String surname, String city, String email, String password, String birthdate, String gender, String phone, int numMatchDuties, int numDriver, Roles idRole) {
        this.idUser = idUser;
        this.firstName = firstName;
        this.surname = surname;
        this.city = city;
        this.email = email;
        this.password = password;
        this.birthdate = birthdate;
        this.gender = gender;
        this.phone = phone;
        this.numMatchDuties = numMatchDuties;
        this.numDriver = numDriver;
        this.idRole = idRole;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getNumMatchDuties() {
        return numMatchDuties;
    }

    public void setNumMatchDuties(int numMatchDuties) {
        this.numMatchDuties = numMatchDuties;
    }

    public int getNumDriver() {
        return numDriver;
    }

    public void setNumDriver(int numDriver) {
        this.numDriver = numDriver;
    }

    public Roles getIdRole() {
        return idRole;
    }

    public void setIdRole(Roles idRole) {
        this.idRole = idRole;
    }
}
