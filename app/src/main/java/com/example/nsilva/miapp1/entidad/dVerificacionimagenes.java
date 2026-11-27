package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dVerificacionimagenes implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("nImagen")
    public String nImagen;

    @SerializedName("nID")
    public long nID;



}
