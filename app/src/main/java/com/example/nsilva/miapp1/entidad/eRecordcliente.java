package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.util.Date;

@Entity(tableName = "tabla_recordcliente")
public class eRecordcliente {


    @PrimaryKey
    @ColumnInfo(name = "ncodcred")
    @NonNull
    public int ncodcred;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cEstado")
    public String cEstado;

    @ColumnInfo(name = "nDiasAtraso")
    public int nDiasAtraso;

    @ColumnInfo(name = "dFecVig")
    @TypeConverters(DateConverter.class)
    public Date dFecVig;

    @ColumnInfo(name = "dFecUltPago")
    @TypeConverters(DateConverter.class)
    public Date dFecUltPago;

    @ColumnInfo(name = "nDiasAtrasoProm")
    public int nDiasAtrasoProm;

    @ColumnInfo(name = "nPrestamo")
    public double nPrestamo;

    @ColumnInfo(name = "nMontoCuota")
    public Double nMontoCuota;

    @ColumnInfo(name = "nMontoPagoPromedio")
    public Double nMontoPagoPromedio;

    @ColumnInfo(name = "nTasaComp")
    public Double nTasaComp;

    @ColumnInfo(name = "nCuotasPag")
    public int nCuotasPag;

    @ColumnInfo(name = "nCuotasPend")
    public int nCuotasPend;

}
