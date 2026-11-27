package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsDesembolsoNuevo implements Serializable {

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("nCodCred")
    public long nCodCred;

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
    public Double nMontoCuota;

    @SerializedName("bAmpliado")
    public int bAmpliado;

    @SerializedName("cCodUsuDesem")
    public String cCodUsuDesem;


}
