package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;
import java.util.List;

public class DeuOpe implements Serializable {
    private String AcrNom;
    private List<Fecha> Fecha;

    public String getAcrNom() {
        return AcrNom;
    }

    public void setAcrNom(String acrNom) {
        AcrNom = acrNom;
    }

    public List<com.example.nsilva.miapp1.model.response.Fecha> getFecha() {
        return Fecha;
    }

    public void setFecha(List<com.example.nsilva.miapp1.model.response.Fecha> fecha) {
        Fecha = fecha;
    }
}