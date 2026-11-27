package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.annotation.NonNull;

@Entity(tableName = "tabla_catalogocodigos",primaryKeys = {"nCodigo", "cValor"})
public class eCatalogocodigos {

    @ColumnInfo(name = "nCodigo")
    @NonNull
    public int nCodigo;
    @ColumnInfo(name = "cDescripcion")
    public String cDescripcion;
    @ColumnInfo(name = "cValor")
    @NonNull
    public String cValor;

    public int getnCodigo() {
        return nCodigo;
    }

    public void setnCodigo(int nCodigo) {
        this.nCodigo = nCodigo;
    }

    public String getcDescripcion() {
        return cDescripcion;
    }

    public void setcDescripcion(String cDescripcion) {
        this.cDescripcion = cDescripcion;
    }

    public String getcValor() {
        return cValor;
    }

    public void setcValor(String cValor) {
        this.cValor = cValor;
    }

    @Override
    public String toString() {
        return this.cDescripcion;
    }

    public int getId() {
        return Integer.valueOf( this.cValor );
    }
}
