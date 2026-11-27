package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_productoserv")
public class eProductosServ {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cDescripcion")
    public String cDescripcion;

    @ColumnInfo(name = "nMontoDiaBueno")
    public Double  nMontoDiaBueno=0.0;

    @ColumnInfo(name = "nNumDiasBuenos")
    public int  nNumDiasBuenos=0;

    @ColumnInfo(name = "nMontoDiaNormal")
    public Double  nMontoDiaNormal=0.0;

    @ColumnInfo(name = "nNumDiasNormal")
    public int  nNumDiasNormal=0;

    @ColumnInfo(name = "nComprasSemanal")
    public Double  nComprasSemanal=0.0;

}
