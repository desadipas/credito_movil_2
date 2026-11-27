package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.util.Date;


@Entity(tableName = "DatosTemporal")
public class eDatosTemporal {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "nLatitud")
    public Double nLatitud;

    @ColumnInfo(name = "nLongitud")
    public Double nLongitud;

    @ColumnInfo(name = "nLatitudDomi")
    public Double nLatitudDomi;

    @ColumnInfo(name = "nLongitudDomi")
    public Double nLongitudDomi;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg;

    @ColumnInfo(name = "cUser")
    public String cUser;

}
