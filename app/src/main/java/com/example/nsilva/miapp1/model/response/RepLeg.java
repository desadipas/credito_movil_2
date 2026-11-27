package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class RepLeg implements Serializable {
    private String TDoc;
    private String NDoc;
    private String Nombre;
    private String FecIniCar;
    private String Cargo;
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

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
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