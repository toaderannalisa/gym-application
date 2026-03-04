package org.example.backendfitness.DataLayer;

import java.util.Date;

public class Antrenor {
    private Integer antrenor_id;
    private String nume;
    private String specializare;
    private String telefon;
    private String email;
    private Integer experienta_ani;
    private String descriere;
    private Date data_angajare;
    private Boolean activ;
    private Date created_at;

    public Antrenor() {}

    public Antrenor(Integer antrenor_id, String nume, String specializare,
                    String telefon, String email, Integer experienta_ani,
                    String descriere, Date data_angajare, Boolean activ, Date created_at) {
        this.antrenor_id = antrenor_id;
        this.nume = nume;
        this.specializare = specializare;
        this.telefon = telefon;
        this.email = email;
        this.experienta_ani = experienta_ani;
        this.descriere = descriere;
        this.data_angajare = data_angajare;
        this.activ = activ;
        this.created_at = created_at;
    }

    // Getters and Setters
    public Integer getAntrenor_id() {
        return antrenor_id;
    }

    public void setAntrenor_id(Integer antrenor_id) {
        this.antrenor_id = antrenor_id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getSpecializare() {
        return specializare;
    }

    public void setSpecializare(String specializare) {
        this.specializare = specializare;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getExperienta_ani() {
        return experienta_ani;
    }

    public void setExperienta_ani(Integer experienta_ani) {
        this.experienta_ani = experienta_ani;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public Date getData_angajare() {
        return data_angajare;
    }

    public void setData_angajare(Date data_angajare) {
        this.data_angajare = data_angajare;
    }

    public Boolean getActiv() {
        return activ;
    }

    public void setActiv(Boolean activ) {
        this.activ = activ;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    @Override
    public String toString() {
        return "Antrenor{" +
                "antrenor_id=" + antrenor_id +
                ", nume='" + nume + '\'' +
                ", specializare='" + specializare + '\'' +
                ", telefon='" + telefon + '\'' +
                ", email='" + email + '\'' +
                ", experienta_ani=" + experienta_ani +
                ", activ=" + activ +
                '}';
    }
}