package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_deuda")
public class eDeuda {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cEntidad")
    public String cEntidad;

    @ColumnInfo(name = "cMoneda")
    public String cMoneda;

    @ColumnInfo(name = "nMonto")
    public Double nMonto=0.0;

    @ColumnInfo(name = "nDiasAtraso")
    public int nDiasAtraso=0;

}
