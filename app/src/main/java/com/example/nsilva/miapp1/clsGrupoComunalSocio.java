package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsGrupoComunalSocio implements Serializable {

    @SerializedName("nIdGrupo")
    public int nIdGrupo;
    @SerializedName("cDNI")
    public String cDNI;
    @SerializedName("cApellidos")
    public String cApellidos;
    @SerializedName("cNombres")
    public String cNombres;
    @SerializedName("nMontoAhorroProgramado")
    public Double nMontoAhorroProgramado;
    @SerializedName("cCodCargo")
    public String cCodCargo;
    @SerializedName("nCodCred")
    public int nCodCred;
    @SerializedName("nCodAge")
    public int nCodAge;
    @SerializedName("nMontoPrestamo")
    public Double nMontoPrestamo;
    @SerializedName("sCuotas")
    public String sCuotas;
    @SerializedName("nNumCuotas")
    public int nNumCuotas;
    @SerializedName("nNroCuotaMin")
    public int nNroCuotaMin;
    @SerializedName("nMontoCuota")
    public Double nMontoCuota;
    @SerializedName("dFecVenc")
    public Date dFecVenc;
    @SerializedName("nDiasAtraso")
    public int nDiasAtraso;
    @SerializedName("cEstado")
    public String cEstado;
    @SerializedName("nSaldoK")
    public Double nSaldoK;
    @SerializedName("cNomCargo")
    public String cNomCargo;
    @SerializedName("nCodEstado")
    public int nCodEstado;


}
