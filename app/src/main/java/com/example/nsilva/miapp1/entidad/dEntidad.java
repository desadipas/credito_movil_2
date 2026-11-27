package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;

public class dEntidad implements Serializable {
    public String nombre;
    public double deuda;
    public int nCodEval ;

    public dEntidad(String nombre, double deuda ){
        this.nombre = nombre;
        this.deuda = deuda;
    }
}
