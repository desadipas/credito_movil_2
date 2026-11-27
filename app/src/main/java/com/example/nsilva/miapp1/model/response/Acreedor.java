package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class Acreedor implements Serializable {
    private String TDoc;
    private String NDoc;
    private String RazSoc;
    private String Cal;
    private String SalDeu;
    private String TipEnt;
    private String FecRep;

    public String getTDoc() {
        return TDoc;
    }

    public void setTDoc(String TDoc) {
        this.TDoc = TDoc;
    }

    public String getNDoc() {
        return NDoc;
    }

    public void setNDoc(String NDoc) {
        this.NDoc = NDoc;
    }

    public String getRazSoc() {
        return RazSoc;
    }

    public void setRazSoc(String razSoc) {
        RazSoc = razSoc;
    }

    public String getCal() {
        return Cal;
    }

    public void setCal(String cal) {
        Cal = cal;
    }

    public String getSalDeu() {
        return SalDeu;
    }

    public void setSalDeu(String salDeu) {
        SalDeu = salDeu;
    }

    public String getTipEnt() {
        return TipEnt;
    }

    public void setTipEnt(String tipEnt) {
        TipEnt = tipEnt;
    }

    public String getFecRep() {
        return FecRep;
    }

    public void setFecRep(String fecRep) {
        FecRep = fecRep;
    }
}