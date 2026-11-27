package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class vListaClientesPorVerificar  implements Serializable {

    @SerializedName("nCodcred")
    public int nCodcred;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("cDirecDom")
    public String cDirecDom;

    @SerializedName("cMovil1")
    public String cMovil1;

    @SerializedName("cMovil2")
    public String cMovil2;

    @SerializedName("cTelfijo")
    public String cTelfijo;

    @SerializedName("cDirecNegocio")
    public String cDirecNegocio;

    @SerializedName("nLatNeg")
    public Double nLatNeg;

    @SerializedName("nLonNeg")
    public Double nLonNeg;

    @SerializedName("nLatDom")
    public Double nLatDom;

    @SerializedName("nLonDom")
    public Double nLonDom;

    @SerializedName("cCodUsuCob")
    public String cCodUsuCob;

    @SerializedName("nPrestamo")
    public Double nPrestamo;


    @SerializedName("nMontoPrestamoUltCred")
    public Double nMontoPrestamoUltCred;

    @SerializedName("nDiasAtrasoPromUltCred")
    public int nDiasAtrasoPromUltCred;

    @SerializedName("cCategoria2")
    public String cCategoria2;

    @SerializedName("nCuotasPagadas")
    public int nCuotasPagadas;

    @SerializedName("nCuotasPendientes")
    public int nCuotasPendientes;

    @SerializedName("nCalifMax")
    public int nCalifMax;

    @SerializedName("nEstado")
    public int nEstado;

}