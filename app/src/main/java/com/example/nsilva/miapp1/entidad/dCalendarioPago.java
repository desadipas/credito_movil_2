package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "tabla_Calendario")
public class dCalendarioPago implements Serializable {

    @ColumnInfo(name = "nCodAge")
    @SerializedName("nCodAge")
    public int nCodAge;

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "nCodCred")
    @SerializedName("nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "nNroCuota")
    @SerializedName("nNroCuota")
    public int nNroCuota;

    @ColumnInfo(name = "dFechaVenc")
    @TypeConverters(DateConverter.class)
    @SerializedName("dFechaVenc")
    public Date dFechaVenc;

    @ColumnInfo(name = "dFechaPago")
    @TypeConverters(DateConverter.class)
    @SerializedName("dFechaPago")
    public Date dFechaPago;

    @ColumnInfo(name = "nEstado")
    @SerializedName("nEstado")
    public int nEstado;

    @ColumnInfo(name = "nCapital")
    @SerializedName("nCapital")
    public Double nCapital;

    @ColumnInfo(name = "nCapPag")
    @SerializedName("nCapPag")
    public Double nCapPag;

    @ColumnInfo(name = "nInteres")
    @SerializedName("nInteres")
    public Double nInteres;

    @ColumnInfo(name = "nIntPag")
    @SerializedName("nIntPag")
    public Double nIntPag;

    @ColumnInfo(name = "nIgv")
    @SerializedName("nIgv")
    public Double nIgv;

    @ColumnInfo(name = "nIgvPag")
    @SerializedName("nIgvPag")
    public Double nIgvPag;

}
