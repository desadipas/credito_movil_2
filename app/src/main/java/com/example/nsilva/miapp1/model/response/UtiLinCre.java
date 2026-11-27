package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class UtiLinCre implements Serializable {
    private String Inst;
    private String LinApr;
    private String LinNoUti;
    private String LinUti;
    private String TipCred;

    public String getInst() {
        return Inst;
    }

    public void setInst(String inst) {
        Inst = inst;
    }

    public String getLinApr() {
        return LinApr;
    }

    public void setLinApr(String linApr) {
        LinApr = linApr;
    }

    public String getLinNoUti() {
        return LinNoUti;
    }

    public void setLinNoUti(String linNoUti) {
        LinNoUti = linNoUti;
    }

    public String getLinUti() {
        return LinUti;
    }

    public void setLinUti(String linUti) {
        LinUti = linUti;
    }

    public String getTipCred() {
        return TipCred;
    }

    public void setTipCred(String tipCred) {
        TipCred = tipCred;
    }
}