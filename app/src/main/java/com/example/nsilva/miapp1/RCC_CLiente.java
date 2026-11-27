package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class RCC_CLiente implements Serializable {

    @SerializedName("Cod_Doc_ID")
    public String Cod_Doc_ID;

    @SerializedName("EMPRESA")
    public String EMPRESA;

    @SerializedName("TIPO_DEUDA")
    public String TIPO_DEUDA;

    @SerializedName("MONTO")
    public Double MONTO;

    @SerializedName("CLASIFICACION")
    public String CLASIFICACION;

    @SerializedName("DIAS_ATRASO")
    public int DIAS_ATRASO;


}
