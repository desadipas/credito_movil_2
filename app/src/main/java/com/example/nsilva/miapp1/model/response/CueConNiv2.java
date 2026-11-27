package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class CueConNiv2 implements Serializable {
    private String CueCon;
    private List<CueConNiv3> CueConNiv3;
    private String DesCueCon;
    private String Diaven;
    private String MonDeu;

    public String getCueCon() {
        return CueCon;
    }

    public void setCueCon(String cueCon) {
        CueCon = cueCon;
    }

    public List<com.example.nsilva.miapp1.model.response.CueConNiv3> getCueConNiv3() {
        return CueConNiv3;
    }

    public void setCueConNiv3(List<com.example.nsilva.miapp1.model.response.CueConNiv3> cueConNiv3) {
        CueConNiv3 = cueConNiv3;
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