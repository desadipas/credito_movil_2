package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsCalendario implements Serializable {


    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("nCodCred")
    public int nCodCred;

    @SerializedName("nNroCuota")
    public int nNroCuota;

    @SerializedName("nDiasAtraso")
    public int nDiasAtraso;

    @SerializedName("nMontoPago")
    public Double nMontoPago;

    @SerializedName("nMontoPagoPendiente")
    public Double nMontoPagoPendiente;

    @SerializedName("dFechaVenc")
    public Date dFechaVenc;

    @SerializedName("dFechaPago")
    public Date dFechaPago;

    @SerializedName("cEstado")
    public String cEstado;


}
