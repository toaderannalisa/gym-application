package org.example.backendfitness.DataLayer;


import java.sql.Time;
import java.util.Date;

public class ClasaFitness {
    private Integer clasa_id;
    private String nume;
    private String descriere;
    private Integer antrenor_id;
    private String ziua_saptamanii; // 'Luni', 'Marti', etc.
    private Time ora_inceput;
    private Time ora_sfarsit;
    private Integer durata_minute;
    private Integer capacitate_maxima;
    private String nivel_dificultate; // 'Incepator', 'Intermediar', 'Avansat'
    private Boolean activa;
    private Date created_at;

    public ClasaFitness() {}

    public ClasaFitness(Integer clasa_id, String nume, String descriere, Integer antrenor_id,
                        String ziua_saptamanii, Time ora_inceput, Time ora_sfarsit,
                        Integer durata_minute, Integer capacitate_maxima, String nivel_dificultate,
                        Boolean activa, Date created_at) {
        this.clasa_id = clasa_id;
        this.nume = nume;
        this.descriere = descriere;
        this.antrenor_id = antrenor_id;
        this.ziua_saptamanii = ziua_saptamanii;
        this.ora_inceput = ora_inceput;
        this.ora_sfarsit = ora_sfarsit;
        this.durata_minute = durata_minute;
        this.capacitate_maxima = capacitate_maxima;
        this.nivel_dificultate = nivel_dificultate;
        this.activa = activa;
        this.created_at = created_at;
    }

    // Getters and Setters
    public Integer getClasa_id() {
        return clasa_id;
    }

    public void setClasa_id(Integer clasa_id) {
        this.clasa_id = clasa_id;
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

    public Integer getAntrenor_id() {
        return antrenor_id;
    }

    public void setAntrenor_id(Integer antrenor_id) {
        this.antrenor_id = antrenor_id;
    }

    public String getZiua_saptamanii() {
        return ziua_saptamanii;
    }

    public void setZiua_saptamanii(String ziua_saptamanii) {
        this.ziua_saptamanii = ziua_saptamanii;
    }

    public Time getOra_inceput() {
        return ora_inceput;
    }

    public void setOra_inceput(Time ora_inceput) {
        this.ora_inceput = ora_inceput;
    }

    public Time getOra_sfarsit() {
        return ora_sfarsit;
    }

    public void setOra_sfarsit(Time ora_sfarsit) {
        this.ora_sfarsit = ora_sfarsit;
    }

    public Integer getDurata_minute() {
        return durata_minute;
    }

    public void setDurata_minute(Integer durata_minute) {
        this.durata_minute = durata_minute;
    }

    public Integer getCapacitate_maxima() {
        return capacitate_maxima;
    }

    public void setCapacitate_maxima(Integer capacitate_maxima) {
        this.capacitate_maxima = capacitate_maxima;
    }

    public String getNivel_dificultate() {
        return nivel_dificultate;
    }

    public void setNivel_dificultate(String nivel_dificultate) {
        this.nivel_dificultate = nivel_dificultate;
    }

    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    @Override
    public String toString() {
        return "ClasaFitness{" +
                "clasa_id=" + clasa_id +
                ", nume='" + nume + '\'' +
                ", antrenor_id=" + antrenor_id +
                ", ziua_saptamanii='" + ziua_saptamanii + '\'' +
                ", ora_inceput=" + ora_inceput +
                ", ora_sfarsit=" + ora_sfarsit +
                ", nivel_dificultate='" + nivel_dificultate + '\'' +
                ", activa=" + activa +
                '}';
    }
}