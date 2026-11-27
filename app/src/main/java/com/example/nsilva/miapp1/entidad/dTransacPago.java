package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dTransacPago implements Serializable {

    @SerializedName("nId")
    public Long nId;

    @SerializedName("sCodAge")
    public String sCodAge;

    @SerializedName("sCodCred")
    public String sCodCred;

    @SerializedName("sMontoPago")
    public String sMontoPago;

    @SerializedName("cUser")
    public String cUser;

    @SerializedName("psMetLiquid")
    public String psMetLiquid ;

    @SerializedName("sLat")
    public String sLat;

    @SerializedName("sLong")
    public String sLong;

}
