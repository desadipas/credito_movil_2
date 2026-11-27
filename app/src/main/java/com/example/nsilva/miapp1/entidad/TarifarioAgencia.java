package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class TarifarioAgencia implements Serializable {
    @SerializedName("nCodAge")
    public int nCodAge;
    @SerializedName("nProd")
    public int nProd;
    @SerializedName("nTasaComp")
    public Double nTasaComp;
    @SerializedName("nPlazoMas")
    public int nPlazoMas;
    @SerializedName("nMontoMax")
    public Double nMontoMax;

}
