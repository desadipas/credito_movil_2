package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsAsigAbonAsesorGrupal implements Serializable {
    @SerializedName("cDoc")
    public String cDoc;
    @SerializedName("cCliente")
    public String cCliente;
    @SerializedName("nCodAge")
    public int nCodAge;
    @SerializedName("nCodCred")
    public int nCodCred;
    @SerializedName("nPrestamo")
    public Double nPrestamo;
    @SerializedName("nDeudaVigente")
    public Double nDeudaVigente;
    @SerializedName("nPrestamoNeto")
    public Double nPrestamoNeto;
    @SerializedName("cDistritoNeg")
    public String cDistritoNeg;
    @SerializedName("cZonaNeg")
    public String cZonaNeg;
    @SerializedName("cDistritoDom")
    public String cDistritoDom;
    @SerializedName("cZonaDom")
    public String cZonaDom;
}
