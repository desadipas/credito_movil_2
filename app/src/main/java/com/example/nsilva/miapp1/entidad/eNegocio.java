package com.example.nsilva.miapp1.entidad;

import java.util.Date;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

@Entity(tableName = "tabla_negocio")
public class eNegocio {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg;


    @ColumnInfo(name = "cRazonSocial")
    public String cRazonSocial;

    @ColumnInfo(name = "cDirecNeg")
    public String cDirecNeg;

    @ColumnInfo(name = "cRefDirecNeg")
    public String cRefDirecNeg;

    @ColumnInfo(name = "cCodDist")
    public String cCodDist;

    @ColumnInfo(name = "cCodZona")
    public String cCodZona;

    @ColumnInfo(name = "cCodActEcon")
    public String cCodActEcon;

    @ColumnInfo(name = "dFechaIniNeg")
    @TypeConverters(DateConverter.class)
    public Date dFechaIniNeg;

    @ColumnInfo(name = "nNumTrab")
    public int nNumTrab=0;

    @ColumnInfo(name = "nGastosMensFam")
    public Double nGastosMensFam;

    @ColumnInfo(name = "nMontoVentasDiarias")
    public Double nMontoVentasDiarias=0.0;

    @ColumnInfo(name = "nEnviado")
    public int nEnviado=0;

    @ColumnInfo(name = "nActualizado")
    public int nActualizado=0;

    @ColumnInfo(name = "cUser")
    public String cUser;

    @ColumnInfo(name = "nLatitud")
    public Double nLatitud;

    @ColumnInfo(name = "nLongitud")
    public Double nLongitud;

    // Geolocalización del domicilio
    @ColumnInfo(name = "nLatitudDomi")
    public Double nLatitudDomi;

    @ColumnInfo(name = "nLongitudDomi")
    public Double nLongitudDomi;

    @ColumnInfo(name = "nVentadialv")
    public Double nVentadialv=0.0;

    @ColumnInfo(name = "nVentadiasd")
    public Double nVentadiasd=0.0;

    @ColumnInfo(name = "nComprasSemanal")
    public Double nComprasSemanal=0.0;

    @ColumnInfo(name = "nCajaEfectivo")
    public Double nCajaEfectivo=0.0;

    @ColumnInfo(name = "nGastoAlquiler")
    public Double nGastoAlquiler=0.0;

    @ColumnInfo(name = "nGastoFinanciero")
    public Double nGastoFinanciero=0.0;

    @ColumnInfo(name = "nGastoPrestamistas")
    public Double nGastoPrestamistas=0.0;

    @ColumnInfo(name = "nMontoInventario")
    public Double nMontoInventario=0.0;

    @ColumnInfo(name = "nDepositosMN")
    public Double nDepositosMN=0.0;

    @ColumnInfo(name = "nDepositosME")
    public Double nDepositosME=0.0;

    @ColumnInfo(name = "nCuentasXCob")
    public Double nCuentasXCob=0.0;

    @ColumnInfo(name = "nInmuebles")
    public Double nInmuebles=0.0;

    @ColumnInfo(name = "nMaquinYEquipos")
    public Double nMaquinYEquipos=0.0;

    @ColumnInfo(name = "nMontoServicios")
    public Double nMontoServicios=0.0;

    @ColumnInfo(name = "nTransporte")
    public Double nTransporte=0.0;

    @ColumnInfo(name = "nRefrigerio")
    public Double nRefrigerio=0.0;

    @ColumnInfo(name = "nOtros")
    public Double nOtros=0.0;

    @ColumnInfo(name = "nVentasSemanal")
    public Double nVentasSemanal=0.0;

    //Gastos Familiares
    @ColumnInfo(name = "nNumHijos")
    public int nNumHijos=0;

    @ColumnInfo(name = "nGasFamAlimentac")
    public Double nGasFamAlimentac=0.0;

    @ColumnInfo(name = "nGasFamTransporte")
    public Double nGasFamTransporte=0.0;

    @ColumnInfo(name = "nGasFamAlquiler")
    public Double nGasFamAlquiler=0.0;

    @ColumnInfo(name = "nGasFamServicios")
    public Double nGasFamServicios=0.0;

    @ColumnInfo(name = "cComentarios")
    public String cComentarios="";

    @ColumnInfo(name = "nMontoDBueno") // mdipas 2024
    public Double nMontoDBueno=0.0;

    @ColumnInfo(name = "nNroDBuenoSeman")
    public int nNroDBuenoSeman=0;

    @ColumnInfo(name = "nMontoDiaNormal")
    public Double nMontoDiaNormal=0.0;

    @ColumnInfo(name = "nOtrosIngresos")// mdipas 2024
    public Double nOtrosIngresos = 0.0;

    @ColumnInfo(name = "cComentariosOtrosIngresos")// mdipas 2024
    public String cComentariosOtrosIngresos = "";

    @ColumnInfo(name = "nTrabajaConInformales")
    public int nTrabajaConInformales = 0;

    @ColumnInfo(name = "nNroInformales")
    public int nNroInformales = 0;

    @ColumnInfo(name = "nMontoInformales")
    public Double nMontoInformales = 0.0;

    // mdipas diciembre 2025
    @ColumnInfo(name = "nGasFamOtros")
    public Double nGasFamOtros=0.0;

    @ColumnInfo(name = "nCosOpeTransp")
    public Double nCosOpeTransp=0.0;

    @ColumnInfo(name = "nUtilidadBrutaTotal")
    public Double nUtilidadBrutaTotal=0.0;

    @ColumnInfo(name = "nGastosNegocio")
    public Double nGastosNegocio=0.0;

    @ColumnInfo(name = "nGastosTotalFam")
    public Double nGastosTotalFam=0.0;

    @ColumnInfo(name = "nDeudasFinancieras")
    public Double nDeudasFinancieras=0.0;

    @ColumnInfo(name = "nUtilidadNetaTotal")
    public Double nUtilidadNetaTotal=0.0;

    @ColumnInfo(name = "nEndeudamientoMax")
    public Double nEndeudamientoMax=0.0;

    @ColumnInfo(name = "nAsumeCuotaDiaria")
    public Double nAsumeCuotaDiaria=0.0;

    @ColumnInfo(name = "nAsumeSemanal")
    public Double nAsumeSemanal=0.0;

    @ColumnInfo(name = "nAsumeCatorcenal")
    public Double nAsumeCatorcenal=0.0;

    @ColumnInfo(name = "nAsumeMensual")
    public Double nAsumeMensual=0.0;
    //
    @ColumnInfo(name = "nCodEval")
    public int nCodEval=0;

    @ColumnInfo(name = "dFechaEval")
    public String dFechaEvaluacion="";


}
