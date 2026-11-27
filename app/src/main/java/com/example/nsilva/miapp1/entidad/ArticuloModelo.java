package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ArticuloModelo implements Serializable {
    @SerializedName("nCodModelo")
    public long nCodModelo;
    @SerializedName("nCodMarca")
    public long nCodMarca;
    @SerializedName("cNomModelo")
    public String cNomModelo;
    @SerializedName("cDescrip")
    public String cDescrip;
    @SerializedName("cCaracteristicas")
    public String cCaracteristicas;
    @SerializedName("nValorXGrUni")
    public double nValorXGrUni;
    @SerializedName("bEliminado")
    public boolean bEliminado;



}
