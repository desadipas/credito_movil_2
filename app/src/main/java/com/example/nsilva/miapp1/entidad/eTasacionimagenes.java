package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_tasacionimagenes")
public class eTasacionimagenes {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nItemID")
    public long nItemID;

    @NonNull
    @ColumnInfo(name = "nIDtasacion")
    public long nIDtasacion;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cCodTipo")
    public String cCodTipo;

    @ColumnInfo(name = "nImagen")
    public String nImagen;

    @ColumnInfo(name = "nEnviado")
    public int nEnviado=0;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg=new Date();

}
