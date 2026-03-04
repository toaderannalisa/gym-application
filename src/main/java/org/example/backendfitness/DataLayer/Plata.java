package org.example.backendfitness.DataLayer;


import java.math.BigDecimal;
import java.util.Date;

public class Plata {
    private Integer plata_id;
    private Integer user_id;
    private String tip_plata; // 'abonament', 'comanda'
    private Integer referinta_id; // ID-ul abonamentului sau comenzii
    private BigDecimal suma;
    private String metoda_plata; // 'cash', 'card', 'transfer'
    private String status; // 'pending', 'completata', 'esuata'
    private Date data_plata;

    public Plata() {}

    public Plata(Integer plata_id, Integer user_id, String tip_plata, Integer referinta_id,
                 BigDecimal suma, String metoda_plata, String status, Date data_plata) {
        this.plata_id = plata_id;
        this.user_id = user_id;
        this.tip_plata = tip_plata;
        this.referinta_id = referinta_id;
        this.suma = suma;
        this.metoda_plata = metoda_plata;
        this.status = status;
        this.data_plata = data_plata;
    }

    // Getters and Setters
    public Integer getPlata_id() {
        return plata_id;
    }

    public void setPlata_id(Integer plata_id) {
        this.plata_id = plata_id;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public String getTip_plata() {
        return tip_plata;
    }

    public void setTip_plata(String tip_plata) {
        this.tip_plata = tip_plata;
    }

    public Integer getReferinta_id() {
        return referinta_id;
    }

    public void setReferinta_id(Integer referinta_id) {
        this.referinta_id = referinta_id;
    }

    public BigDecimal getSuma() {
        return suma;
    }

    public void setSuma(BigDecimal suma) {
        this.suma = suma;
    }

    public String getMetoda_plata() {
        return metoda_plata;
    }

    public void setMetoda_plata(String metoda_plata) {
        this.metoda_plata = metoda_plata;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getData_plata() {
        return data_plata;
    }

    public void setData_plata(Date data_plata) {
        this.data_plata = data_plata;
    }

    @Override
    public String toString() {
        return "Plata{" +
                "plata_id=" + plata_id +
                ", user_id=" + user_id +
                ", tip_plata='" + tip_plata + '\'' +
                ", referinta_id=" + referinta_id +
                ", suma=" + suma +
                ", metoda_plata='" + metoda_plata + '\'' +
                ", status='" + status + '\'' +
                ", data_plata=" + data_plata +
                '}';
    }
}