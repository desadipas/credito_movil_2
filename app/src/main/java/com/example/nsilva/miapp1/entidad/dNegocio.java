package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class dNegocio implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;
    @SerializedName("dFechareg")
    public Date dFechareg;
    @SerializedName("cRazonSocial")
    public String cRazonSocial;
    @SerializedName("cDirecNeg")
    public String cDirecNeg;
    @SerializedName("cRefDirecNeg")
    public String cRefDirecNeg;
    @SerializedName("cCodDist")
    public String cCodDist;
    @SerializedName("cCodZona")
    public String cCodZona;
    @SerializedName("cCodActEcon")
    public String cCodActEcon;
    @SerializedName("dFechaIniNeg")
    public Date dFechaIniNeg;
    @SerializedName("nNumTrab")
    public int nNumTrab;
    @SerializedName("nGastosMensFam")
    public Double nGastosMensFam;
    @SerializedName("nMontoVentasDiarias")
    public Double nMontoVentasDiarias;

    @SerializedName("nVentadialv")
    public Double nVentadialv;
    @SerializedName("nVentadiasd")
    public Double nVentadiasd;
    @SerializedName("nComprasSemanal")
    public Double nComprasSemanal;
    @SerializedName("nCajaEfectivo")
    public Double nCajaEfectivo;
    @SerializedName("nGastoAlquiler")
    public Double nGastoAlquiler;
    @SerializedName("nGastoFinanciero")
    public Double nGastoFinanciero;
    @SerializedName("nGastoPrestamistas")
    public Double nGastoPrestamistas;
    @SerializedName("nMontoInventario")
    public Double nMontoInventario;
    @SerializedName("nMaquinYEquipos")
    public Double nMaquinYEquipos;
    @SerializedName("nCodEval")
    public int nCodEval;

    public Double nMontoDBueno;
    public int nNroDBuenoSeman = 0;
    public Double nMontoDiaNormal = 0.;
    public Double nOtrosIngresos = 0.;
    public String cComentariosOtrosIngresos = "";
    //public Double nGastoAlquiler = 0.;
    public Double nMontoServicios = 0.;
    public Double nOtros = 0.;
    public int nNroInformales = 0;
    public Double nMontoInformales = 0.;
    public int nTrabajaConInformales = 0;
    public int nNumHijos = 0;
    public Double nGasFamAlimentac = 0.;
    public Double nGasFamTransporte = 0.;
    public Double nGasFamAlquiler = 0.;
    public Double nGasFamServicios = 0.;
    public String cComentariosEval = "";
    public Double nCosOpeAlquiler;

    public Double nGasFamOtros=0.0;
    public Double nCosOpeTransp=0.0;
    public Double nUtilidadBrutaTotal=0.0;
    public Double nGastosNegocio=0.0;
    public Double nGastosTotalFam=0.0;
    public Double nDeudasFinancieras=0.0;
    public Double nUtilidadNetaTotal=0.0;
    public Double nEndeudamientoMax=0.0;
    public Double nAsumeCuotaDiaria=0.0;
    public Double nAsumeSemanal=0.0;
    public Double nAsumeCatorcenal=0.0;
    public Double nAsumeMensual=0.0;
    public String dFechaEval= "";


}
