package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_verificacionfotos")
public class eVerificacionFotos {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg= new Date();

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "nImagen")
    public String nImagen;

    @ColumnInfo(name = "nEnviado")
    public int nEnviado=0;

    @ColumnInfo(name = "cUser")
    public String cUser;


}
