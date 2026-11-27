package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_clientesinactivos")
public class eClientesInactivos {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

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
    public double nLatNeg;
    @ColumnInfo(name = "nLonNeg")
    public double nLonNeg;
    @ColumnInfo(name = "nLatDom")
    public double nLatDom;
    @ColumnInfo(name = "nLonDom")
    public double nLonDom;
    @ColumnInfo(name = "dUltFechaCancel")
    @TypeConverters(DateConverter.class)
    public java.util.Date dUltFechaCancel;
    @ColumnInfo(name = "nMontoUltPrestamo")
    public Double  nMontoUltPrestamo;
    @ColumnInfo(name = "nCodAge")
    public int  nCodAge;
    @ColumnInfo(name = "nDistancia")
    public Double nDistancia=0.0;
    @ColumnInfo(name = "nProspectado")
    public int nProspectado=0;


}
