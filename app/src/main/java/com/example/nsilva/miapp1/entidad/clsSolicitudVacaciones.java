package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsSolicitudVacaciones implements Serializable {
    @SerializedName("nCod")
    public int nCod;
    @SerializedName("cUser")
    public String cUser;
    @SerializedName("cNombres")
    public String cNombres;
    @SerializedName("nDiasVaciones")
    public int nDiasVaciones;
    @SerializedName("dFechaIniVac")
    public String dFechaIniVac;
    @SerializedName("dFechaReg")
    public String dFechaReg;
    @SerializedName("cNombreAge")
    public String cNombreAge;
    @SerializedName("cUserAprob")
    public String cUserAprob;
    @SerializedName("dFechaAprob")
    public String dFechaAprob;
    @SerializedName("nEstado")
    public int nEstado;
    @SerializedName("cEstado")
    public String cEstado;
    @SerializedName("dFechaFinVac")
    public String dFechaFinVac;
}
