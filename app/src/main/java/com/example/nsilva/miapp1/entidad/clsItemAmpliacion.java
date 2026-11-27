package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsItemAmpliacion implements Serializable {

    @SerializedName("cDNI")
    public String cDNI;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("nLatNeg")
    public Double nLatNeg;

    @SerializedName("nLongNeg")
    public Double nLongNeg;

    @SerializedName("cDirecNeg")
    public String cDirecNeg;

    @SerializedName("cRazonSocial")
    public String cRazonSocial;

    @SerializedName("nDistancia")
    public Double nDistancia=0.0;

    @SerializedName("nPrestamo")
    public Double nPrestamo=0.0;

    @SerializedName("nSaldoK")
    public Double nSaldoK=0.0;

    @SerializedName("nCuotas")
    public int nCuotas;

    @SerializedName("nCuotaPendiente")
    public int nCuotaPendiente;

    @SerializedName("nTasacomp")
    public  Double nTasacomp ;


    @SerializedName("nExcedente")
    public Double nExcedente=0.0;

}
