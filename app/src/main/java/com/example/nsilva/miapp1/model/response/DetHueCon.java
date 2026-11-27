package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class DetHueCon implements Serializable {
    private String ActEco;
    private String CanCon;
    private String EntNom;
    private String FchUCo;
    private String MesAnio;

    public String getActEco() {
        return ActEco;
    }

    public void setActEco(String actEco) {
        ActEco = actEco;
    }

    public String getCanCon() {
        return CanCon;
    }

    public void setCanCon(String canCon) {
        CanCon = canCon;
    }

    public String getEntNom() {
        return EntNom;
    }

    public void setEntNom(String entNom) {
        EntNom = entNom;
    }

    public String getFchUCo() {
        return FchUCo;
    }

    public void setFchUCo(String fchUCo) {
        FchUCo = fchUCo;
    }

    public String getMesAnio() {
        return MesAnio;
    }

    public void setMesAnio(String mesAnio) {
        MesAnio = mesAnio;
    }
}