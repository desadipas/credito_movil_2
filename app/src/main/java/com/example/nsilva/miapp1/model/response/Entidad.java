package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class Entidad implements Serializable {
    private String Cal;
    private int DiaVen;
    private String FchPro;
    private String FchRep;
    private String NomEnt;
    private String SalDeu;

    public String getCal() {
        return Cal;
    }

    public void setCal(String cal) {
        Cal = cal;
    }

    public int getDiaVen() {
        return DiaVen;
    }

    public void setDiaVen(int diaVen) {
        DiaVen = diaVen;
    }

    public String getFchPro() {
        return FchPro;
    }

    public void setFchPro(String fchPro) {
        FchPro = fchPro;
    }

    public String getFchRep() {
        return FchRep;
    }

    public void setFchRep(String fchRep) {
        FchRep = fchRep;
    }

    public String getNomEnt() {
        return NomEnt;
    }

    public void setNomEnt(String nomEnt) {
        NomEnt = nomEnt;
    }

    public String getSalDeu() {
        return SalDeu;
    }

    public void setSalDeu(String salDeu) {
        SalDeu = salDeu;
    }
}