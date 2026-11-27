package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "tabla_articulofamilia")
public class eArticuloFamilia {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;
    @ColumnInfo(name = "nIDFam")
    public long nIDFam;
    @ColumnInfo(name = "cNomFamilia")
    public String cNomFamilia;
    @ColumnInfo(name = "bEliminado")
    public boolean bEliminado;

    @Override
    public String toString() {
        return this.cNomFamilia;
    }

    public int getId() {
        return (int) this.nIDFam;
    }


}
