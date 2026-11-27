package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsBono implements Serializable {

    @SerializedName("cConcepto")
    public String cConcepto;

    @SerializedName("nMetaReal")
    public Double nMetaReal;

    @SerializedName("nMontoBono")
    public Double nMontoBono;

    @SerializedName("nComision")
    public Double nComision;

    @SerializedName("nMeta")
    public Double nMeta;

    @SerializedName("cComentario")
    public String cComentario;

}
