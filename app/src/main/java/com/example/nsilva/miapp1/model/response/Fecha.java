package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class Fecha implements Serializable {
    private String Califi;
    private List<CueConNiv1> CueConNiv1;
    private String FchPro;
    private String FchPub;

    public String getCalifi() {
        return Califi;
    }

    public void setCalifi(String califi) {
        Califi = califi;
    }

    public List<com.example.nsilva.miapp1.model.response.CueConNiv1> getCueConNiv1() {
        return CueConNiv1;
    }

    public void setCueConNiv1(List<com.example.nsilva.miapp1.model.response.CueConNiv1> cueConNiv1) {
        CueConNiv1 = cueConNiv1;
    }

    public String getFchPro() {
        return FchPro;
    }

    public void setFchPro(String fchPro) {
        FchPro = fchPro;
    }

    public String getFchPub() {
        return FchPub;
    }

    public void setFchPub(String fchPub) {
        FchPub = fchPub;
    }
}