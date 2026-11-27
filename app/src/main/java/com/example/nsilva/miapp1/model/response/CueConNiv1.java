package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class CueConNiv1 implements Serializable {
    private String CueCon;
    private List<CueConNiv2> CueConNiv2;
    private String DesCueCon;
    private String DiaVen;
    private String MonDeu;

    public String getCueCon() {
        return CueCon;
    }

    public void setCueCon(String cueCon) {
        CueCon = cueCon;
    }

    public List<com.example.nsilva.miapp1.model.response.CueConNiv2> getCueConNiv2() {
        return CueConNiv2;
    }

    public void setCueConNiv2(List<com.example.nsilva.miapp1.model.response.CueConNiv2> cueConNiv2) {
        CueConNiv2 = cueConNiv2;
    }

    public String getDesCueCon() {
        return DesCueCon;
    }

    public void setDesCueCon(String desCueCon) {
        DesCueCon = desCueCon;
    }

    public String getDiaVen() {
        return DiaVen;
    }

    public void setDiaVen(String diaVen) {
        DiaVen = diaVen;
    }

    public String getMonDeu() {
        return MonDeu;
    }

    public void setMonDeu(String monDeu) {
        MonDeu = monDeu;
    }
}