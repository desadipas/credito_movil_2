package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class vRecordCliente implements Serializable {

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

    @SerializedName("nNumPagos")
    public int nNumPagos;

    @SerializedName("nNumPagosConAtraso")
    public int nNumPagosConAtraso;

    @SerializedName("nDiasAtrasoPromedio")
    public int nDiasAtrasoPromedio;

    @SerializedName("nPrestamo")
    public Double nPrestamo;

    @SerializedName("nMontoCuota")
    public Double nMontoCuota;

    @SerializedName("clsPagos")
    public ArrayList<clsPagos> Pagos ;

    @SerializedName("clsCalendario")
    public ArrayList<clsCalendario> Calendario;

}
