package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class vListaCreditosPorDesembolsar implements Serializable {

    @SerializedName("nCodCred")
    public long nCodCred;
    @SerializedName("nCodAge")
    public long nCodAge;
    @SerializedName("Credito")
    public String Credito;
    @SerializedName("cDoc")
    public String cDoc;
    @SerializedName("Cliente")
    public String Cliente;
    @SerializedName("nPrestamo")
    public Double nPrestamo;
    @SerializedName("cCodUsuCob")
    public String cCodUsuCob;
    @SerializedName("nTasaComp")
    public Double nTasaComp;
    @SerializedName("nCuotas")
    public int nCuotas;
    @SerializedName("nMontoCuota")
    public double nMontoCuota;
    @SerializedName("bAmpliado")
    public int  bAmpliado;
    @SerializedName("cCodUsuDesem")
    public String cCodUsuDesem;
}
