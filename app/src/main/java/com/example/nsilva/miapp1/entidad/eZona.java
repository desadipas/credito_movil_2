package com.example.nsilva.miapp1.entidad;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_zonas")
public class eZona {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "cCodZona")
    public String cCodZona;

    @ColumnInfo(name = "cNomZona")
    public String cNomZona;

    @ColumnInfo(name = "bVisible")
    public boolean bVisible;

    @ColumnInfo(name = "dFechaReg")
    @TypeConverters(DateConverter.class)
    public Date dFechaReg=new Date();

}
