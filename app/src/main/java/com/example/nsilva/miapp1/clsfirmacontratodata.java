package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsfirmacontratodata   implements Serializable {

    @SerializedName("nCodPers")
    public int nCodPers;

    @SerializedName("nNumFotos")
    public int nNumFotos;

    @SerializedName("Cliente")
    public String Cliente;

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("nCodCred")
    public int nCodCred;

    @SerializedName("nLatitud")
    public Double nLatitud;

    @SerializedName("nLongitud")
    public Double nLongitud;


}
