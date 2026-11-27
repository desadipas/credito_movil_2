package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_verificacionreferencia")
public class eVerificacionReferencia implements Serializable {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public int nID;

    @ColumnInfo(name = "nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "cNombres")
    public String cNombres;

    @ColumnInfo(name = "cTelefono")
    public String cTelefono;

    @ColumnInfo(name = "nRecomienda")
    public int nRecomienda;

    @ColumnInfo(name = "cRecomienda")
    public String cRecomienda;

}
