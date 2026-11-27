package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsAsistencia implements Serializable {

    @SerializedName("sCodUsu")
    public String sCodUsu;

    @SerializedName("nImg")
    public String nImg;

    @SerializedName("sLatitud")
    public String sLatitud;

    @SerializedName("sLongitud")
    public String sLongitud;

    @SerializedName("sTipoMarcado")
    public String sTipoMarcado;
}
