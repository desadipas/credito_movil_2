package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;

@Entity(tableName = "tabla_sbshistdet",primaryKeys = {"cDoc", "nombre"})
public class eSBSHistDet {

    @ColumnInfo(name = "cDoc")
    @NonNull
    public String cDoc;

    @ColumnInfo(name = "nombre")
    @NonNull
    public String nombre;

    @ColumnInfo(name = "nDeuda")
    public Double nDeuda;

    @ColumnInfo(name = "clasificacion")
    public String clasificacion;

}
