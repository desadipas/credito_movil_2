package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "tabla_tarifariomicro")
public class eTarifarioMicro {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name ="cCodCat")
    public String cCodCat;

    @ColumnInfo(name ="nCodAge")
    public int nCodAge;

    @ColumnInfo(name ="cDescripcion")
    public String cDescripcion;

    @ColumnInfo(name ="nPretamoIni")
    public Double nPretamoIni;

    @ColumnInfo(name ="nPrestamoFin")
    public Double nPrestamoFin;

    @ColumnInfo(name ="nTasaComp")
    public Double nTasaComp;

    @ColumnInfo(name ="nTasaCompNeto")
    public Double nTasaCompNeto;

    @ColumnInfo(name ="nCuotasMin")
    public int nCuotasMin;

    @ColumnInfo(name ="nCuotasMax")
    public int  nCuotasMax;

    @ColumnInfo(name ="nProd")
    public int  nProd;

}
