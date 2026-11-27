package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsExperianEntDet implements Serializable {

    @SerializedName("cNomEnt")
    public String cNomEnt;

    @SerializedName("nSaldoDeuda")
    public Double nSaldoDeuda;

    @SerializedName("cCalif")
    public String cCalif;

    @SerializedName("nDiasVenc")
    public int nDiasVenc;

    @SerializedName("dFecRepo")
    public Date dFecRepo;

    @SerializedName("dFecProc")
    public Date dFecProc;


}
