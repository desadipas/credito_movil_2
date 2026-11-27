package com.example.nsilva.miapp1.model.response;

import java.io.Serializable;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.PrimaryKey;

public class clsConsultaSolicitudes implements Serializable {
    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "nCodCred")
    public int nCodCred;
    @ColumnInfo(name = "cDoc")
    public String cDoc;
    @ColumnInfo(name = "cCliente")
    public String cCliente;
    @ColumnInfo(name = "cUsuOrig")
    public String cUsuOrig;
    @ColumnInfo(name = "cProd")
    public String cProd;
    @ColumnInfo(name = "nPrestamo")
    public double nPrestamo;
    @ColumnInfo(name = "nCuotas")
    public int nCuotas;
    @ColumnInfo(name = "cEstado")
    public String cEstado;
    @ColumnInfo(name = "nPrestamoOrig")
    public double nPrestamoOrig;
    @ColumnInfo(name = "nCuotasOrig")
    public int nCuotasOrig;
    @ColumnInfo(name = "cComentario")
    public String cComentario;

}
