package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsPrecalif implements Serializable {

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("nCantEnt")
    public int nCantEnt;

    @SerializedName("cCalif")
    public String cCalif;

    @SerializedName("ResultadoSemanal")
    public String ResultadoSemanal;

    @SerializedName("nRespSemanal")
    public int nRespSemanal;

    @SerializedName("ResultadoJunior")
    public String ResultadoJunior;

    @SerializedName("ResultadoCredParalelo")
    public String ResultadoCredParalelo;

    @SerializedName("nRespJunior")
    public int nRespJunior;

    @SerializedName("nRespParalelo")
    public int nRespParalelo;

    @SerializedName("ResultadoMicro")
    public String ResultadoMicro;

    @SerializedName("nRespMicro")
    public int nRespMicro;

    @SerializedName("nRespCrediPlus")
    public int nRespCrediPlus;

    @SerializedName("ResultadoCrediPlus")
    public String ResultadoCrediPlus;

}
