package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_tarifarioagencia")
public class eTarifarioAgencia {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "dFechaReg")
    @TypeConverters(DateConverter.class)
    public Date dFechaReg;

    @ColumnInfo(name ="nCodAge")
    public int nCodAge;
    @ColumnInfo(name ="nProd")
    public int nProd;
    @ColumnInfo(name ="nTasaComp")
    public Double nTasaComp;
    @ColumnInfo(name ="nPlazoMas")
    public int nPlazoMas;
    @ColumnInfo(name ="nMontoMax")
    public Double nMontoMax;


}
