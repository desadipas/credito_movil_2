package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsCreditosVencidosNuevos  implements Serializable {

    @SerializedName("nCodCred")
    public int nCodCred;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("nDiasAtraso")
    public int nDiasAtraso;

    @SerializedName("dFecVig")
    public java.util.Date dFecVig;

    @SerializedName("cCodUsuCob")
    public String cCodUsuCob;

    @SerializedName("nSaldok")
    public Double nSaldok;


}
