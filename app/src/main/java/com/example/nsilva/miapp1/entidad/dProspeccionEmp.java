package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dProspeccionEmp implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cNomApe")
    public String cNomApe;

    @SerializedName("cMovil")
    public String cMovil;

    @SerializedName("cDireccion")
    public String cDireccion;

    @SerializedName("cReferencia")
    public String cReferencia;

    @SerializedName("nPrestamo")
    public Double nPrestamo;

    @SerializedName("cArticulo")
    public String cArticulo;

    @SerializedName("nDelivery")
    public int nDelivery;

    @SerializedName("nLatitud")
    public Double nLatitud;

    @SerializedName("nLongitud")
    public Double nLongitud;

    @SerializedName("cHoraVisita")
    public String cHoraVisita;

}
