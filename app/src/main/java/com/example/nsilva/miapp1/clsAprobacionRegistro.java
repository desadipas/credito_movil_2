package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsAprobacionRegistro implements Serializable {

    @SerializedName("psCodage")
    public String psCodage;

    @SerializedName("psCodCred")
    public String psCodCred;

    @SerializedName("psComentario")
    public String psComentario;

    @SerializedName("psPrestamo")
    public String psPrestamo;

    @SerializedName("psCuotas")
    public String psCuotas;

    @SerializedName("psMontoCuota")
    public String psMontoCuota;

    @SerializedName("psCodUsu")
    public String psCodUsu;

    @SerializedName("pnCodTamNeg")
    public String pnCodTamNeg;

    @SerializedName("cCodusuCob")
    public String cCodusuCob;
}
