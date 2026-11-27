package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "tabla_articulomarcas")
public class eArticuloMarcas {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "nCodMarca")
    public long nCodMarca;
    @ColumnInfo(name = "cNomMarca")
    public String cNomMarca;
    @ColumnInfo(name = "nTipoGar")
    public int nTipoGar;
    @ColumnInfo(name = "bEliminado")
    public boolean bEliminado;
    @ColumnInfo(name = "nIdFamilia")
    public long  nIdFamilia;

    @Override
    public String toString() {
        return this.cNomMarca;
    }

    public int getId() {
        return (int) this.nCodMarca;
    }
}
