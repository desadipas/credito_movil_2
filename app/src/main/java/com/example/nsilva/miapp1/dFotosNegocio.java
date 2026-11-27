package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dFotosNegocio implements Serializable {

    @SerializedName("nCodFoto")
    public int nCodFoto;
    @SerializedName("nImg")
    public String nImg;


}
