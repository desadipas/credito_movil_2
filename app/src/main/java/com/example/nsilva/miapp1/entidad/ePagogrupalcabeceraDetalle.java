package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.util.Date;

@Entity(tableName = "tabla_pagogrupalcabeceradetalle")
public class ePagogrupalcabeceraDetalle {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nIDTran")
    public long nIDTran;

    @ColumnInfo(name = "nID")
    public int nID;
    @ColumnInfo(name = "nCodCred")
    public int nCodCred;
    @ColumnInfo(name = "nCodAge")
    public int nCodAge;
    @ColumnInfo(name = "nMontoCuota")
    public double nMontoCuota;
    @ColumnInfo(name = "cCliente")
    public String cCliente;
    @ColumnInfo(name = "cDoc")
    public String cDoc;
    @ColumnInfo(name = "nCuotas")
    public int nCuotas;
    @ColumnInfo(name = "nCuotapendiente")
    public int nCuotapendiente;
    @ColumnInfo(name = "dFecVenc")
    @TypeConverters(DateConverter.class)
    public Date dFecVenc;
    @ColumnInfo(name = "nMontoPago")
    public Double nMontoPago;
    @ColumnInfo(name = "nPagoConfirmado")
    public int nPagoConfirmado;

}
