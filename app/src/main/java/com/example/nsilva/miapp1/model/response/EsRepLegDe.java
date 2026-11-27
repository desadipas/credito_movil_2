package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class EsRepLegDe implements Serializable {
    private String TDoc;
    private String NDoc;
    private String RazSoc;
    private String FecIniCar;
    private String Cargo;
    private String Estado;
    private String SemAct;
    private String SemPre;
    private String SemPM12;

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

    public String getFecIniCar() {
        return FecIniCar;
    }

    public void setFecIniCar(String fecIniCar) {
        FecIniCar = fecIniCar;
    }

    public String getCargo() {
        return Cargo;
    }

    public void setCargo(String cargo) {
        Cargo = cargo;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String estado) {
        Estado = estado;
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

    public String getSemPM12() {
        return SemPM12;
    }

    public void setSemPM12(String semPM12) {
        SemPM12 = semPM12;
    }
}