package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tabla_gestorescobranza")
public class eGestoresCobranza {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "cCodUsu")
    public String cCodUsu;

}
