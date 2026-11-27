package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class TarifarioGrupal implements Serializable {

    @SerializedName("nId")
    public long nId;

    @SerializedName("cCodCat")
    public String cCodCat;

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("cDescripcion")
    public String cDescripcion;

    @SerializedName("nPretamoIni")
    public Double nPretamoIni;

    @SerializedName("nPrestamoFin")
    public Double nPrestamoFin;

    @SerializedName("nTasaComp")
    public Double nTasaComp;

    @SerializedName("nTasaCompNeto")
    public Double nTasaCompNeto;



}
