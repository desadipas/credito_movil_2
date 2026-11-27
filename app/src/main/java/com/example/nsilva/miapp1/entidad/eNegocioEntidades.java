package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_negocioentidad")
public class eNegocioEntidades {
    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;
    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cEntidad")
    public String nombre;

    @ColumnInfo(name = "nDeuda")
    public Double deuda;

    @ColumnInfo(name = "nCodEval")
    public int nCodEval=0;

}
