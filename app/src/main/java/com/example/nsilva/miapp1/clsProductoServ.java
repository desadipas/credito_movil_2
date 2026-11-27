package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsProductoServ  implements Serializable {

    @SerializedName("cNomProdServ")
    public String cNomProdServ;

    @SerializedName("nMontoDiaBueno")
    public Double nMontoDiaBueno;

    @SerializedName("nNumDiasBuenos")
    public int nNumDiasBuenos;

    @SerializedName("nMontoDiaNormal")
    public Double nMontoDiaNormal;

    @SerializedName("nComprasSemanal")
    public Double nComprasSemanal;

}
