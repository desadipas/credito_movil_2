package com.example.nsilva.miapp1.entidad;

import java.io.Serializable;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.PrimaryKey;

public class clsVerificacionReferencia implements Serializable {
    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "cNombres")
    public String cNombres;

    @ColumnInfo(name = "cTelefono")
    public String cTelefono;

    @ColumnInfo(name = "nRecomendado")
    public int nRecomendado;

    @ColumnInfo(name = "cRecomendado")
    public String cRecomendado;

}
