package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class CueConNiv3 implements Serializable {
    private String CueCon;
    private List<CueConNiv4> CueConNiv4;
    private String DesCueCon;
    private String Diaven;
    private String MonDeu;

    public String getCueCon() {
        return CueCon;
    }

    public void setCueCon(String cueCon) {
        CueCon = cueCon;
    }

    public List<com.example.nsilva.miapp1.model.response.CueConNiv4> getCueConNiv4() {
        return CueConNiv4;
    }

    public void setCueConNiv4(List<com.example.nsilva.miapp1.model.response.CueConNiv4> cueConNiv4) {
        CueConNiv4 = cueConNiv4;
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