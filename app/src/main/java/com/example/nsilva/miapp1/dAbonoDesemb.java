package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dAbonoDesemb implements Serializable {

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("nCodCred")
    public int nCodCred;

    @SerializedName("cCiente")
    public String cCiente;

    @SerializedName("nPrestamo")
    public Double nPrestamo;

    @SerializedName("nDeudaVigente")
    public Double nDeudaVigente;

    @SerializedName("nMontoNeto")
    public Double nMontoNeto;

    @SerializedName("nAbonar")
    public int nAbonar;


}
