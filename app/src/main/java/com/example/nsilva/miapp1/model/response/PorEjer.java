package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class PorEjer implements Serializable {
    private int Ejer;
    private String Act;
    private int NumOpe;
    private String ImpDol;
    private int NumPai;
    private String PaiMayOpe;

    public int getEjer() {
        return Ejer;
    }

    public void setEjer(int ejer) {
        Ejer = ejer;
    }

    public String getAct() {
        return Act;
    }

    public void setAct(String act) {
        Act = act;
    }

    public int getNumOpe() {
        return NumOpe;
    }

    public void setNumOpe(int numOpe) {
        NumOpe = numOpe;
    }

    public String getImpDol() {
        return ImpDol;
    }

    public void setImpDol(String impDol) {
        ImpDol = impDol;
    }

    public int getNumPai() {
        return NumPai;
    }

    public void setNumPai(int numPai) {
        NumPai = numPai;
    }

    public String getPaiMayOpe() {
        return PaiMayOpe;
    }

    public void setPaiMayOpe(String paiMayOpe) {
        PaiMayOpe = paiMayOpe;
    }
}