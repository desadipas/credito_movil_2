package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dZonas implements Serializable {

    @SerializedName("cCodZona")
    public String cCodZona;

    @SerializedName("cNomZona")
    public String cNomZona;

    @SerializedName("bVisible")
    public boolean bVisible;



}
