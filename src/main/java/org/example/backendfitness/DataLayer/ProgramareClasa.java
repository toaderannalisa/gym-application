package org.example.backendfitness.DataLayer;


import java.util.Date;

public class ProgramareClasa {
    private Integer programare_id;
    private Integer user_id;
    private Integer clasa_id;
    private Date data_programarii;
    private String status; // 'confirmata', 'anulata', 'finalizata'
    private Date data_rezervare;

    public ProgramareClasa() {}

    public ProgramareClasa(Integer programare_id, Integer user_id, Integer clasa_id,
                           Date data_programarii, String status, Date data_rezervare) {
        this.programare_id = programare_id;
        this.user_id = user_id;
        this.clasa_id = clasa_id;
        this.data_programarii = data_programarii;
        this.status = status;
        this.data_rezervare = data_rezervare;
    }

    // Getters and Setters
    public Integer getProgramare_id() {
        return programare_id;
    }

    public void setProgramare_id(Integer programare_id) {
        this.programare_id = programare_id;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public Integer getClasa_id() {
        return clasa_id;
    }

    public void setClasa_id(Integer clasa_id) {
        this.clasa_id = clasa_id;
    }

    public Date getData_programarii() {
        return data_programarii;
    }

    public void setData_programarii(Date data_programarii) {
        this.data_programarii = data_programarii;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getData_rezervare() {
        return data_rezervare;
    }

    public void setData_rezervare(Date data_rezervare) {
        this.data_rezervare = data_rezervare;
    }

    @Override
    public String toString() {
        return "ProgramareClasa{" +
                "programare_id=" + programare_id +
                ", user_id=" + user_id +
                ", clasa_id=" + clasa_id +
                ", data_programarii=" + data_programarii +
                ", status='" + status + '\'' +
                ", data_rezervare=" + data_rezervare +
                '}';
    }
}