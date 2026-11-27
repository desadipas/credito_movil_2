package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsDesembolsos  implements Serializable {

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("sFechaVencimiento")
    public String sFechaVencimiento;

    @SerializedName("nMontoCuota")
    public String nMontoCuota;

    @SerializedName("nCodCred")
    public String nCodCred;

    @SerializedName("nPrestamo")
    public String nPrestamo;

    @SerializedName("UltFecCob")
    public String UltFecCob;

    @SerializedName("nCodAge")
    public String nCodAge;

    @SerializedName("Ampliacion")
    public String Ampliacion;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("nLatNeg")
    public Double nLatNeg;

    @SerializedName("nLongNeg")
    public Double nLongNeg;


}
