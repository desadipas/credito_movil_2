package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsvoucher implements Serializable {

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("nMonto")
    public Double nMonto;

    @SerializedName("cCodUsu")
    public String cCodUsu;

    @SerializedName("iFoto")
    public String iFoto;

    @SerializedName("cNumOperacion")
    public String cNumOperacion;

}
