package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_tasacion")
public class eTasacion {
    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "nCodFamilia")
    public long nCodFamilia;

    @ColumnInfo(name = "cNomFamilia")
    public String cNomFamilia;

    @ColumnInfo(name = "nCodMarca")
    public long nCodMarca;

    @ColumnInfo(name = "cNomMarca")
    public String cNomMarca;

    @ColumnInfo(name = "nCodModelo")
    public long nCodModelo;

    @ColumnInfo(name = "cNomModelo")
    public String cNomModelo;

    @ColumnInfo(name = "nMontoTasado")
    public double nMontoTasado;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg=new Date();

    @ColumnInfo(name = "nEnviado")
    public int nEnviado=0;

    @ColumnInfo(name = "cUser")
    public String cUser;

}
