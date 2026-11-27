package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class ResDocPro implements Serializable {
    private String TipPro;
    private String EstPro;
    private String NroPro;
    private String MonPro;
    private String MaxDia;

    public String getTipPro() {
        return TipPro;
    }

    public void setTipPro(String tipPro) {
        TipPro = tipPro;
    }

    public String getEstPro() {
        return EstPro;
    }

    public void setEstPro(String estPro) {
        EstPro = estPro;
    }

    public String getNroPro() {
        return NroPro;
    }

    public void setNroPro(String nroPro) {
        NroPro = nroPro;
    }

    public String getMonPro() {
        return MonPro;
    }

    public void setMonPro(String monPro) {
        MonPro = monPro;
    }

    public String getMaxDia() {
        return MaxDia;
    }

    public void setMaxDia(String maxDia) {
        MaxDia = maxDia;
    }
}