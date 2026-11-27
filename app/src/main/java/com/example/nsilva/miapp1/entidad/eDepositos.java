package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "tabla_depositos")
public class eDepositos {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;
    @ColumnInfo(name = "cUser")
    public String cUser;
    @ColumnInfo(name = "nMonto")
    public Double nMonto;


}
