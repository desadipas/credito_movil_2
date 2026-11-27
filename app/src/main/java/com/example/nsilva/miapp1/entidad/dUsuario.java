package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dUsuario implements Serializable {
    @SerializedName("cCodUsu")
    public String cCodUsu;
    @SerializedName("nCodAge")
    public int nCodAge;
    @SerializedName("sContrasenia")
    public String sContrasenia;
    @SerializedName("cIMEI")
    public String cIMEI;
    @SerializedName("cNombres")
    public String cNombres;
    @SerializedName("nMontoLimiteCob")
    public Double nMontoLimiteCob;
    @SerializedName("nHoraIni")
    public int nHoraIni;
    @SerializedName("nHoraFin")
    public int nHoraFin;
    @SerializedName("nCierre")
    public int nCierre;
    @SerializedName("nVersion")
    public Double nVersion;

}
