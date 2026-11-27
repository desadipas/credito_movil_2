package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_verificacion")
public class eVerificacion {

    @NonNull
    @ColumnInfo(name = "nID")
    public long nID=0;

    @ColumnInfo(name = "dFechaReg")
    @TypeConverters(DateConverter.class)
    public Date dFechaReg=new Date();

    @ColumnInfo(name = "nEnviado")
    public int nEnviado=0;

    @ColumnInfo(name = "cUser")
    public String cUser="";

    @ColumnInfo(name = "cResultado")
    public String cResultado="";

    @ColumnInfo(name = "nEnvioCorrecto")
    public int nEnvioCorrecto=0;

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cCliente")
    public String cCliente;

    @ColumnInfo(name = "cDirecDom")
    public String cDirecDom;

    @ColumnInfo(name = "cMovil1")
    public String cMovil1;

    @ColumnInfo(name = "cMovil2")
    public String cMovil2;

    @ColumnInfo(name = "cTelfijo")
    public String cTelfijo;

    @ColumnInfo(name = "cDirecNegocio")
    public String cDirecNegocio;

    @ColumnInfo(name = "nLatNeg")
    public Double nLatNeg;

    @ColumnInfo(name = "nLonNeg")
    public Double nLonNeg;

    @ColumnInfo(name = "cComentario")
    public String cComentario="";

    @ColumnInfo(name = "cReferencia1")
    public String cReferencia1="";

    @ColumnInfo(name = "cReferencia2")
    public String cReferencia2="";

    @ColumnInfo(name = "cReferencia3")
    public String cReferencia3="";

    @ColumnInfo(name = "nCodCred")
    public long nCodCred=0;

    @ColumnInfo(name = "nLatDom")
    public Double nLatDom;

    @ColumnInfo(name = "nLonDom")
    public Double nLonDom;

    @ColumnInfo(name = "cCodUsuCob")
    public String cCodUsuCob;

    @ColumnInfo(name = "nPrestamo")
    public Double nPrestamo;

    @ColumnInfo(name = "nVerificado")
    public int nVerificado=0;

    @ColumnInfo(name = "nAnulado")
    public int nAnulado=0;


    @ColumnInfo(name = "nMontoPrestamoUltCred")
    public Double nMontoPrestamoUltCred;

    @ColumnInfo(name = "nDiasAtrasoPromUltCred")
    public int nDiasAtrasoPromUltCred;

    @ColumnInfo(name = "cCategoria2")
    public String cCategoria2;

    @ColumnInfo(name = "nCuotasPagadas")
    public int nCuotasPagadas;

    @ColumnInfo(name = "nCuotasPendientes")
    public int nCuotasPendientes;

    @ColumnInfo(name = "nCalifMax")
    public int nCalifMax;

    @ColumnInfo(name = "nEstado")
    public int nEstado;


}
