package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsCreditosAAprobar  implements Serializable {


    @SerializedName("credito")
    public String credito;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("Cliente")
    public String Cliente;

    @SerializedName("nPrestamo")
    public String nPrestamo;

    @SerializedName("ESTADO")
    public String ESTADO;

    @SerializedName("dFecVig")
    public String dFecVig;

    @SerializedName("cUser")
    public String cUser;


}
