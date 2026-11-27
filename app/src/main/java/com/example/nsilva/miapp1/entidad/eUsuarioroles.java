package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.annotation.NonNull;

@Entity(tableName = "tabla_usuarioroles",primaryKeys = {"cCodUsu", "cCodRol"})
public class eUsuarioroles {

    @ColumnInfo(name = "cCodUsu")
    @NonNull
    public String cCodUsu;
    @ColumnInfo(name = "cCodRol")
    @NonNull
    public String cCodRol;

    public String getcCodUsu() {
        return cCodUsu;
    }

    public void setcCodUsu(String cCodUsu) {
        this.cCodUsu = cCodUsu;
    }

    public String getcCodRol() {
        return cCodRol;
    }

    public void setcCodRol(String cCodRol) {
        this.cCodRol = cCodRol;
    }
}
