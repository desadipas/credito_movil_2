package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class clsRecord implements Serializable {


    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("ncodcred")
    public int ncodcred;

    @SerializedName("nCuotas")
    public int nCuotas;

    @SerializedName("nDiasAtraso")
    public int nDiasAtraso;

    @SerializedName("cEstado")
    public String cEstado;

    @SerializedName("cAsesor")
    public String cAsesor;

    @SerializedName("nNumPagos")
    public int nNumPagos;

    @SerializedName("nNumPagosConAtraso")
    public int nNumPagosConAtraso;

    @SerializedName("nDiasAtrasoPromedio")
    public int nDiasAtrasoPromedio;

    @SerializedName("nPrestamo")
    public Double nPrestamo;

    @SerializedName("nTasacomp")
    public Double nTasacomp;

    @SerializedName("nMontoCuota")
    public Double nMontoCuota;

    @SerializedName("dFecVig")
    public Date dFecVig;

    @SerializedName("cNomGrupo")
    public String cNomGrupo;

    @SerializedName("cNomProd")
    public String cNomProd;


    @SerializedName("Pagos")
    public ArrayList<clsPagos> Pagos ;

    @SerializedName("Calendario")
    public ArrayList<clsCalendario> Calendario;

}
