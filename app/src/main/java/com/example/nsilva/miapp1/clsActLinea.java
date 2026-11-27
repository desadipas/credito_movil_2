package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsActLinea implements Serializable {

    @SerializedName("psDNI")
    public String psDNI;

    @SerializedName("psMontoLinea")
    public String psMontoLinea;

    @SerializedName("psNumCuotas")
    public String psNumCuotas;


}
