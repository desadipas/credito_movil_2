package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ArticuloFamilia implements Serializable {
    @SerializedName("nID")
    public long nID;
    @SerializedName("cNomFamilia")
    public String cNomFamilia;
    @SerializedName("bEliminado")
    public boolean bEliminado;


}
