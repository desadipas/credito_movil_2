package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_verificacionclienteimagenes")
public class eVerificacionClienteImagenes implements Serializable {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public int nID;

    @ColumnInfo(name = "nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "cTipo")
    public String cTipo;

    @ColumnInfo(name = "iImagen")
    public String iImagen;


}
