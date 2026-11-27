package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsBonoXColocacion implements Serializable {

    @SerializedName("dfecha")
    public Date dfecha;

    @SerializedName("nMonto")
    public Double nMonto;

    @SerializedName("nMontoAcumulado")
    public Double nMontoAcumulado;

    @SerializedName("nAvance")
    public Double nAvance;

    @SerializedName("nMeta")
    public Double nMeta;

    @SerializedName("nComision")
    public Double nComision;

}
