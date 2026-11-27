package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ClientesInactivos implements Serializable {

    @SerializedName("nID")
    public long nID;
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
    public double nLatNeg;
    @SerializedName("nLonNeg")
    public double nLonNeg;
    @SerializedName("nLatDom")
    public double nLatDom;
    @SerializedName("nLonDom")
    public double nLonDom;
    @SerializedName("dUltFechaCancel")
    public java.util.Date dUltFechaCancel;
    @SerializedName("nMontoUltPrestamo")
    public Double  nMontoUltPrestamo;
    @SerializedName("nCodAge")
    public int  nCodAge;


}
