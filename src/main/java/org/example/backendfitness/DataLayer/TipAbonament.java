package org.example.backendfitness.DataLayer;


import java.math.BigDecimal;
import java.util.Date;

public class TipAbonament {
    private Integer tip_abonament_id;
    private String nume;
    private String descriere;
    private BigDecimal pret;
    private Integer durata_zile;
    private String beneficii;
    private Boolean activ;
    private Date created_at;
    private Date updated_at;

    public TipAbonament() {}

    public TipAbonament(Integer tip_abonament_id, String nume, String descriere,
                        BigDecimal pret, Integer durata_zile, String beneficii,
                        Boolean activ, Date created_at, Date updated_at) {
        this.tip_abonament_id = tip_abonament_id;
        this.nume = nume;
        this.descriere = descriere;
        this.pret = pret;
        this.durata_zile = durata_zile;
        this.beneficii = beneficii;
        this.activ = activ;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    // Getters and Setters
    public Integer getTip_abonament_id() {
        return tip_abonament_id;
    }

    public void setTip_abonament_id(Integer tip_abonament_id) {
        this.tip_abonament_id = tip_abonament_id;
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

    public Integer getDurata_zile() {
        return durata_zile;
    }

    public void setDurata_zile(Integer durata_zile) {
        this.durata_zile = durata_zile;
    }

    public String getBeneficii() {
        return beneficii;
    }

    public void setBeneficii(String beneficii) {
        this.beneficii = beneficii;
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
        return "TipAbonament{" +
                "tip_abonament_id=" + tip_abonament_id +
                ", nume='" + nume + '\'' +
                ", descriere='" + descriere + '\'' +
                ", pret=" + pret +
                ", durata_zile=" + durata_zile +
                ", activ=" + activ +
                '}';
    }
}