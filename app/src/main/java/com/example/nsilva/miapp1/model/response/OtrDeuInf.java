package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class OtrDeuInf implements Serializable {
    private int Ano;
    private int Mes;
    private List<Fuentes> Fuentes;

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

    public List<Fuentes> getFuentes() {
        return Fuentes;
    }

    public void setFuentes(List<Fuentes> fuentes) {
        Fuentes = fuentes;
    }
}