package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsPagos implements Serializable {
    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("nCodCred")
    public int nCodCred;

    @SerializedName("nDiasAtraso")
    public int nDiasAtraso;

    @SerializedName("nMontoPago")
    public Double nMontoPago;

    @SerializedName("nCapital")
    public Double nCapital;

    @SerializedName("nInteres")
    public Double nInteres;

    @SerializedName("nIgv")
    public Double nIgv;

    @SerializedName("nGasto")
    public Double nGasto;

    @SerializedName("dFecha")
    public Date dFecha;

    @SerializedName("cUser")
    public String cUser;

    @SerializedName("cNomOpe")
    public String cNomOpe;


}
