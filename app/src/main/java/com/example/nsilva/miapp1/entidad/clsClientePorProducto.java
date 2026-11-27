package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsClientePorProducto  implements Serializable {

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("sFechaVencimiento")
    public String sFechaVencimiento;

    @SerializedName("nMontoCuota")
    public Double nMontoCuota;

    @SerializedName("nCodCred")
    public int nCodCred;

    @SerializedName("nPrestamo")
    public Double nPrestamo;

    @SerializedName("cMovil1")
    public String cMovil1;

    @SerializedName("cZonaPersona")
    public String cZonaPersona;

    @SerializedName("cDireccionDom")
    public String cDireccionDom;

    @SerializedName("cZonaNegocio")
    public String cZonaNegocio;

    @SerializedName("cDirecNeg")
    public String cDirecNeg;

    @SerializedName("nNroProxCuota")
    public int nNroProxCuota;

    @SerializedName("nDeudaAtrasada")
    public Double nDeudaAtrasada;

    @SerializedName("nDiasAtraso")
    public int nDiasAtraso;

    @SerializedName("UltFecCob")
    public java.util.Date UltFecCob;

    @SerializedName("cReferenciaNeg")
    public String cReferenciaNeg;

    @SerializedName("cRazonSocial")
    public String cRazonSocial;

    @SerializedName("cMovil2")
    public String cMovil2;

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("MontoCancelaCuota")
    public Double MontoCancelaCuota;

    @SerializedName("MontoCancelaCredito")
    public Double MontoCancelaCredito;

    @SerializedName("Ampliacion")
    public String Ampliacion;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("nLatitud")
    public Double nLatitud;

    @SerializedName("nLongitud")
    public Double nLongitud;

    @SerializedName("nPagoMinimo")
    public Double nPagoMinimo;

}
