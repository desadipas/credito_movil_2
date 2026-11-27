package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class AvalDe implements Serializable {
    private String TDoc;
    private String NDoc;
    private String RazSoc;
    private String SemAct;
    private String SemPre;
    private String Sem12Mes;
    private List<Acreedor> Acreedor;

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

    public String getSemAct() {
        return SemAct;
    }

    public void setSemAct(String semAct) {
        SemAct = semAct;
    }

    public String getSemPre() {
        return SemPre;
    }

    public void setSemPre(String semPre) {
        SemPre = semPre;
    }

    public String getSem12Mes() {
        return Sem12Mes;
    }

    public void setSem12Mes(String sem12Mes) {
        Sem12Mes = sem12Mes;
    }

    public List<Acreedor> getAcreedor() {
        return Acreedor;
    }

    public void setAcreedor(List<Acreedor> acreedor) {
        Acreedor = acreedor;
    }
}