package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsCanceladosHoy implements Serializable {

    @SerializedName("dFecha")
    public String dFecha;

    @SerializedName("ncodcred")
    public String ncodcred;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("cMovil1")
    public String cMovil1;

    @SerializedName("nPrestamo")
    public String nPrestamo;

    @SerializedName("cDireccion")
    public String cDireccion;

    @SerializedName("nDiasAtraso")
    public String nDiasAtraso;

}
