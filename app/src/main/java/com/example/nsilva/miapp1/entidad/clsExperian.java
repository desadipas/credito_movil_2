package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class clsExperian implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cNomApe")
    public String cNomApe;

    @SerializedName("nScore")
    public int nScore;

    @SerializedName("cNivScore")
    public String cNivScore;

    @SerializedName("cCapPago")
    public String cCapPago;

    @SerializedName("cResultado")
    public String cResultado;

    @SerializedName("cCalif")
    public String cCalif;

    @SerializedName("cSemaforo")
    public String cSemaforo;

    @SerializedName("nNumEnt")
    public int nNumEnt;

    @SerializedName("nDeudaTotal")
    public Double nDeudaTotal;

    @SerializedName("dFechaProc")
    public Date dFechaProc;

    @SerializedName("oEntidadesDetalle")
    public ArrayList<clsExperianEntDet> oEntidadesDetalle;

    @SerializedName("cApeMat")
    public String cApeMat;
    @SerializedName("cApePat")
    public String cApePat;
    @SerializedName("cNombres")
    public String cNombres;

}
