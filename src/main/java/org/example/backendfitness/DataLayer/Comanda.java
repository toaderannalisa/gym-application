package org.example.backendfitness.DataLayer;

import java.math.BigDecimal;
import java.util.Date;

public class Comanda {
    private int comanda_id;
    private int user_id;
    private Date data_comanda;
    private Date data_ridicare;
    private BigDecimal total;
    private String status;
    private String observatii;
    private Date created_at;
    private Date updated_at;

    // Constructors
    public Comanda() {
    }

    public Comanda(int user_id, Date data_comanda, BigDecimal total, String status) {
        this.user_id = user_id;
        this.data_comanda = data_comanda;
        this.total = total;
        this.status = status;
    }

    // Getters and Setters
    public int getComanda_id() {
        return comanda_id;
    }

    public void setComanda_id(int comanda_id) {
        this.comanda_id = comanda_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public Date getData_comanda() {
        return data_comanda;
    }

    public void setData_comanda(Date data_comanda) {
        this.data_comanda = data_comanda;
    }

    public Date getData_ridicare() {
        return data_ridicare;
    }

    public void setData_ridicare(Date data_ridicare) {
        this.data_ridicare = data_ridicare;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getObservatii() {
        return observatii;
    }

    public void setObservatii(String observatii) {
        this.observatii = observatii;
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

    // toString method for debugging
    @Override
    public String toString() {
        return "Comanda{" +
                "comanda_id=" + comanda_id +
                ", user_id=" + user_id +
                ", data_comanda=" + data_comanda +
                ", data_ridicare=" + data_ridicare +
                ", total=" + total +
                ", status='" + status + '\'' +
                ", observatii='" + observatii + '\'' +
                ", created_at=" + created_at +
                ", updated_at=" + updated_at +
                '}';
    }
}