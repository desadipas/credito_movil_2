package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class DeuSBSMicro implements Serializable {
    private int Ano;
    private int Mes;
    private String Califi;
    private List<Entidad> Entidad;
    private int NroEnt;

    public List<Entidad> getEntidad() {
        return Entidad;
    }

    public void setEntidad(List<Entidad> entidad) {
        Entidad = entidad;
    }

    public int getAno() {
        return Ano;
    }

    public void setAno(int ano) {
        Ano = ano;
    }

    public int getMes() {
        return Mes;
    }

    public void setMes(int mes) {
        Mes = mes;
    }

    public String getCalifi() {
        return Califi;
    }

    public void setCalifi(String califi) {
        Califi = califi;
    }

    public int getNroEnt() {
        return NroEnt;
    }

    public void setNroEnt(int nroEnt) {
        NroEnt = nroEnt;
    }
}