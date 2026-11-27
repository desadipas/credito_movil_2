package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class IndCre implements Serializable {
    private String Indicador;

    public String getIndicador() {
        return Indicador;
    }

    public void setIndicador(String indicador) {
        Indicador = indicador;
    }
}