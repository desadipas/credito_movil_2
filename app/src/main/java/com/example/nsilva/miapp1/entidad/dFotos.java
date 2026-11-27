package com.example.nsilva.miapp1.entidad;

import android.graphics.Bitmap;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dFotos implements Serializable {

    @SerializedName("nId")
    public int nId;

    @SerializedName("cTipo")
    public String cTipo;

    @SerializedName("cCodTipo")
    public String cCodTipo;

    @SerializedName("iFoto")
    public Bitmap iFoto;

    @SerializedName("uploadBuffer")
    public String uploadBuffer;

    @SerializedName("cRutaFoto")
    public String cRutaFoto;


}
