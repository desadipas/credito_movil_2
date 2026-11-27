package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsBonoXCobranza implements Serializable {

    @SerializedName("dFecha")
    public Date dFecha;

    @SerializedName("nMontoCobrado")
    public Double nMontoCobrado;

    @SerializedName("nMontoPagado")
    public Double nMontoPagado;

    @SerializedName("nBonoGenerado")
    public Double nBonoGenerado;

}
