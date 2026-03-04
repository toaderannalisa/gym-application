package org.example.backendfitness.DataLayer;


import java.math.BigDecimal;
import java.util.Date;

public class Produs {
    private Integer produs_id;
    private String nume;
    private String descriere;
    private BigDecimal pret;
    private String categorie; // 'Suplimente', 'Bauturi Proteice', 'Accesorii', 'Imbracaminte', 'Altele'
    private Integer stoc;
    private String poza_url;
    private Boolean activ;
    private Date created_at;
    private Date updated_at;

    public Produs() {}

    public Produs(Integer produs_id, String nume, String descriere, BigDecimal pret,
                  String categorie, Integer stoc, String poza_url, Boolean activ,
                  Date created_at, Date updated_at) {
        this.produs_id = produs_id;
        this.nume = nume;
        this.descriere = descriere;
        this.pret = pret;
        this.categorie = categorie;
        this.stoc = stoc;
        this.poza_url = poza_url;
        this.activ = activ;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    // Getters and Setters
    public Integer getProdus_id() {
        return produs_id;
    }

    public void setProdus_id(Integer produs_id) {
        this.produs_id = produs_id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public BigDecimal getPret() {
        return pret;
    }

    public void setPret(BigDecimal pret) {
        this.pret = pret;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public Integer getStoc() {
        return stoc;
    }

    public void setStoc(Integer stoc) {
        this.stoc = stoc;
    }

    public String getPoza_url() {
        return poza_url;
    }

    public void setPoza_url(String poza_url) {
        this.poza_url = poza_url;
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

    public Date getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }

    @Override
    public String toString() {
        return "Produs{" +
                "produs_id=" + produs_id +
                ", nume='" + nume + '\'' +
                ", descriere='" + descriere + '\'' +
                ", pret=" + pret +
                ", categorie='" + categorie + '\'' +
                ", stoc=" + stoc +
                ", activ=" + activ +
                '}';
    }
}