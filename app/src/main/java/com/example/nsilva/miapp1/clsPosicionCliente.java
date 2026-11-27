package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class clsPosicionCliente implements Serializable {

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("cDirecDom")
    public String cDirecDom;

    @SerializedName("cDirecNeg")
    public String cDirecNeg;

    @SerializedName("nLatNeg")
    public float nLatNeg;

    @SerializedName("nLongNeg")
    public float nLongNeg;

    @SerializedName("nLatDom")
    public float nLatDom;

    @SerializedName("nLongDom")
    public float nLongDom;

    @SerializedName("cMovil1")
    public String cMovil1;

    @SerializedName("cCentralNegativa")
    public String cCentralNegativa;

    @SerializedName("RCC")
    public ArrayList<RCC_CLiente> RCC;

    @SerializedName("Record")
    public ArrayList<clsRecord> Record;



}
