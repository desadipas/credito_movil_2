package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class dAsignaAsesor implements Serializable {

    @SerializedName("nProd")
    public int nProd;

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("nCodCred")
    public int nCodCred;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("nPrestamo")
    public Double nPrestamo;

    @SerializedName("nDeudaVigente")
    public Double nDeudaVigente;

    @SerializedName("nMontoNeto")
    public Double nMontoNeto;

    @SerializedName("cDistritoNeg")
    public String cDistritoNeg;

    @SerializedName("cZonaNeg")
    public String cZonaNeg;

    @SerializedName("cDistritoDom")
    public String cDistritoDom;

    @SerializedName("cZonaDom")
    public String cZonaDom;

    @SerializedName("cAsesorActual")
    public String cAsesorActual;

    @SerializedName("cCodUsuDesemNuevo")
    public String cCodUsuDesemNuevo;

    @SerializedName("cCodUsuAsesorNuevo")
    public String cCodUsuAsesorNuevo;

    @SerializedName("ListaDesembolsadores")
    public ArrayList<String> ListaDesembolsadores;

    @SerializedName("ListaAsesores")
    public ArrayList<String> ListaAsesores;

}
