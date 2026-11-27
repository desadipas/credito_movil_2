package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class HueCon implements Serializable {
    private String ActEco;
    private String CanCon;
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

    public String getMesAnio() {
        return MesAnio;
    }

    public void setMesAnio(String mesAnio) {
        MesAnio = mesAnio;
    }
}