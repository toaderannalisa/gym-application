package org.example.backendfitness.DataLayer;

import java.math.BigDecimal;
import java.util.Date;

public class AbonamentClient {
    private Integer abonament_id;
    private Integer user_id;
    private Integer tip_abonament_id;
    private Date data_inceput;
    private Date data_expirare;
    private BigDecimal pret_platit;
    private Boolean activ;
    private Date data_cumparare;

    public AbonamentClient() {}

    public AbonamentClient(Integer abonament_id, Integer user_id, Integer tip_abonament_id,
                           Date data_inceput, Date data_expirare, BigDecimal pret_platit,
                           Boolean activ, Date data_cumparare) {
        this.abonament_id = abonament_id;
        this.user_id = user_id;
        this.tip_abonament_id = tip_abonament_id;
        this.data_inceput = data_inceput;
        this.data_expirare = data_expirare;
        this.pret_platit = pret_platit;
        this.activ = activ;
        this.data_cumparare = data_cumparare;
    }

    // Getters and Setters
    public Integer getAbonament_id() {
        return abonament_id;
    }

    public void setAbonament_id(Integer abonament_id) {
        this.abonament_id = abonament_id;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public Integer getTip_abonament_id() {
        return tip_abonament_id;
    }

    public void setTip_abonament_id(Integer tip_abonament_id) {
        this.tip_abonament_id = tip_abonament_id;
    }

    public Date getData_inceput() {
        return data_inceput;
    }

    public void setData_inceput(Date data_inceput) {
        this.data_inceput = data_inceput;
    }

    public Date getData_expirare() {
        return data_expirare;
    }

    public void setData_expirare(Date data_expirare) {
        this.data_expirare = data_expirare;
    }

    public BigDecimal getPret_platit() {
        return pret_platit;
    }

    public void setPret_platit(BigDecimal pret_platit) {
        this.pret_platit = pret_platit;
    }

    public Boolean getActiv() {
        return activ;
    }

    public void setActiv(Boolean activ) {
        this.activ = activ;
    }

    public Date getData_cumparare() {
        return data_cumparare;
    }

    public void setData_cumparare(Date data_cumparare) {
        this.data_cumparare = data_cumparare;
    }

    @Override
    public String toString() {
        return "AbonamentClient{" +
                "abonament_id=" + abonament_id +
                ", user_id=" + user_id +
                ", tip_abonament_id=" + tip_abonament_id +
                ", data_inceput=" + data_inceput +
                ", data_expirare=" + data_expirare +
                ", pret_platit=" + pret_platit +
                ", activ=" + activ +
                '}';
    }
}