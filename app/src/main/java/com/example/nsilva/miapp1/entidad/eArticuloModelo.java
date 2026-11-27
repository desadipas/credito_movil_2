package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "tabla_articulomodelos")
public class eArticuloModelo {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "nCodModelo")
    public long nCodModelo;
    @ColumnInfo(name = "nCodMarca")
    public long nCodMarca;
    @ColumnInfo(name = "cNomModelo")
    public String cNomModelo;
    @ColumnInfo(name = "cDescrip")
    public String cDescrip;
    @ColumnInfo(name = "cCaracteristicas")
    public String cCaracteristicas;
    @ColumnInfo(name = "nValorXGrUni")
    public double nValorXGrUni;
    @ColumnInfo(name = "bEliminado")
    public boolean bEliminado;

    @Override
    public String toString() {
        return this.cNomModelo;
    }

    public int getId() {
        return (int) this.nCodModelo;
    }


}
