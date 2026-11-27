package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class Sabio implements Serializable {
    private String Resul;
    private int ScoreSabio;
    private String NivSco;
    private String DesSco;
    private String CapacidadPago;
    private String CuoEst;

    public String getCapacidadPago() {
        return CapacidadPago;
    }

    public void setCapacidadPago(String capacidadPago) {
        CapacidadPago = capacidadPago;
    }

    public String getCuoEst() {
        return CuoEst;
    }

    public void setCuoEst(String cuoEst) {
        CuoEst = cuoEst;
    }

    public String getDesSco() {
        return DesSco;
    }

    public void setDesSco(String desSco) {
        DesSco = desSco;
    }

    public String getNivSco() {
        return NivSco;
    }

    public void setNivSco(String nivSco) {
        NivSco = nivSco;
    }

    public String getResul() {
        return Resul;
    }

    public void setResul(String resul) {
        Resul = resul;
    }

    public int getScoreSabio() {
        return ScoreSabio;
    }

    public void setScoreSabio(int scoreSabio) {
        ScoreSabio = scoreSabio;
    }
}