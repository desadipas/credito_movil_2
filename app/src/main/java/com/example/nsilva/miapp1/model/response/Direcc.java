package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

public class Direcc implements Serializable {
    private String Direccion;
    private String Fuente;

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String direccion) {
        Direccion = direccion;
    }

    public String getFuente() {
        return Fuente;
    }

    public void setFuente(String fuente) {
        Fuente = fuente;
    }
}