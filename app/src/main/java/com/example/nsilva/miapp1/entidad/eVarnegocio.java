package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_varnegocio")
public class eVarnegocio {
    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name ="nCodVal")
    public int nCodVal;

    @ColumnInfo(name ="cDesVal")
    public String cDesVal;

    @ColumnInfo(name ="cCodVal")
    public String cCodVal;
}
