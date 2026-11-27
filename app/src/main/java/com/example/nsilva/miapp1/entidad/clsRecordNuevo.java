package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsRecordNuevo implements Serializable {

    @SerializedName("ncodcred")
    public int ncodcred;

    @SerializedName("cEstado")
    public String cEstado;

    @SerializedName("nDiasAtraso")
    public int nDiasAtraso;

    @SerializedName("dFecVig")
    public java.util.Date dFecVig;

    @SerializedName("dFecUltPago")
    public java.util.Date dFecUltPago;

    @SerializedName("nDiasAtrasoProm")
    public int nDiasAtrasoProm;

    @SerializedName("nPrestamo")
    public Double nPrestamo;

    @SerializedName("nMontoCuota")
    public Double nMontoCuota;

    @SerializedName("nMontoPagoPromedio")
    public Double nMontoPagoPromedio;

    @SerializedName("nTasaComp")
    public Double nTasaComp;

    @SerializedName("nCuotasPag")
    public int nCuotasPag;

    @SerializedName("nCuotasPend")
    public int nCuotasPend;


}
