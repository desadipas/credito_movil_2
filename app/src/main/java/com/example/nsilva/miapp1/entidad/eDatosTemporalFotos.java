package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.util.Date;


@Entity(tableName = "DatosTemporalFotos")
public class eDatosTemporalFotos {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cCodTipo")
    public String cCodTipo;

    @ColumnInfo(name = "cNomTipo")
    public String cNomTipo;

    @ColumnInfo(name = "nImagen")
    public String nImagen;

    @ColumnInfo(name = "cRutaImagen")
    public String cRutaImagen;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg;

}
