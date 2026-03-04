package org.example.backendfitness.DataLayer;

import java.util.Date;

public class Utilizator {
    private Integer user_id;
    private String nume;
    private String username;
    private String parola;
    private String email;
    private String telefon;
    private Date data_nasterii;
    private String rol; // 'user' sau 'admin'
    private Date data_inregistrare;
    private Boolean activ;

    public Utilizator() {}

    public Utilizator(Integer user_id, String nume, String username, String parola,
                      String email, String telefon, Date data_nasterii, String rol,
                      Date data_inregistrare, Boolean activ) {
        this.user_id = user_id;
        this.nume = nume;
        this.username = username;
        this.parola = parola;
        this.email = email;
        this.telefon = telefon;
        this.data_nasterii = data_nasterii;
        this.rol = rol;
        this.data_inregistrare = data_inregistrare;
        this.activ = activ;
    }

    // Getters and Setters
    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getParola() {
        return parola;
    }

    public void setParola(String parola) {
        this.parola = parola;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public Date getData_nasterii() {
        return data_nasterii;
    }

    public void setData_nasterii(Date data_nasterii) {
        this.data_nasterii = data_nasterii;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Date getData_inregistrare() {
        return data_inregistrare;
    }

    public void setData_inregistrare(Date data_inregistrare) {
        this.data_inregistrare = data_inregistrare;
    }

    public Boolean getActiv() {
        return activ;
    }

    public void setActiv(Boolean activ) {
        this.activ = activ;
    }

    @Override
    public String toString() {
        return "Utilizator{" +
                "user_id=" + user_id +
                ", nume='" + nume + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", telefon='" + telefon + '\'' +
                ", rol='" + rol + '\'' +
                ", activ=" + activ +
                '}';
    }
}