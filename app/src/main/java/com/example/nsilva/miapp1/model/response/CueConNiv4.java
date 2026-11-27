package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class CueConNiv4 implements Serializable {
    private String CueCon;
    private String DesCueCon;
    private String Diaven;
    private String MonDeu;

    public String getCueCon() {
        return CueCon;
    }

    public void setCueCon(String cueCon) {
        CueCon = cueCon;
    }

    public String getDesCueCon() {
        return DesCueCon;
    }

    public void setDesCueCon(String desCueCon) {
        DesCueCon = desCueCon;
    }

    public String getDiaven() {
        return Diaven;
    }

    public void setDiaven(String diaven) {
        Diaven = diaven;
    }

    public String getMonDeu() {
        return MonDeu;
    }

    public void setMonDeu(String monDeu) {
        MonDeu = monDeu;
    }
}