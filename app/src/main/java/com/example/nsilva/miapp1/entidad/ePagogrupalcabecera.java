package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.util.Date;

@Entity(tableName = "tabla_pagogrupalcabecera")
public class ePagogrupalcabecera {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "cNombre")
    public String cNombre;

    @ColumnInfo(name = "dFechaVenc")
    @TypeConverters(DateConverter.class)
    public Date dFechaVenc;

    @ColumnInfo(name = "nNumSocios")
    public int nNumSocios;

    @ColumnInfo(name = "nPrestamo")
    public Double nPrestamo;

    @ColumnInfo(name = "nSaldok")
    public Double nSaldok;

    @ColumnInfo(name = "nNumcuotas")
    public int nNumcuotas;

    @ColumnInfo(name = "dFecVig")
    @TypeConverters(DateConverter.class)
    public Date dFecVig;

    @ColumnInfo(name = "nCuotasPagadas")
    public int nCuotasPagadas;

    @ColumnInfo(name = "nMontoCuota")
    public Double nMontoCuota;

    @ColumnInfo(name = "nDiasAtraso")
    public int nDiasAtraso;

}
