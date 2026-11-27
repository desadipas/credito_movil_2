package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsResumenCobranza implements Serializable {

    @SerializedName("nPagos")
    public Double nPagos;

    @SerializedName("nDepositos")
    public Double nDepositos;

    @SerializedName("nEntrega")
    public Double nEntrega;

    @SerializedName("nDiferencia")
    public Double nDiferencia;

}
