package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsEvalNegocio implements Serializable {

    @SerializedName("cRazonSocial")
    public String cRazonSocial;

    @SerializedName("cDirecNeg")
    public String cDirecNeg;

    @SerializedName("cReferenciaNeg")
    public String cReferenciaNeg;

    @SerializedName("nLatNeg")
    public Double nLatNeg;

    @SerializedName("nLongNeg")
    public Double nLongNeg;

    @SerializedName("cCodActEcon")
    public String cCodActEcon;


}
