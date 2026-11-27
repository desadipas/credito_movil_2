package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.TypeConverters;

import java.util.Date;

@Entity(tableName = "tabla_sbshist",primaryKeys = {"cDoc", "Fec_rep"})
public class eSBSHist {


    @ColumnInfo(name = "cDoc")
    @NonNull
    public String cDoc;

    @ColumnInfo(name = "Fec_rep")
    @NonNull
    @TypeConverters(DateConverter.class)
    public Date Fec_rep;

    @ColumnInfo(name = "Calif_0")
    public Double Calif_0;

    @ColumnInfo(name = "Calif_1")
    public Double Calif_1;

    @ColumnInfo(name = "Calif_2")
    public Double Calif_2;

    @ColumnInfo(name = "Calif_3")
    public Double Calif_3;

    @ColumnInfo(name = "Calif_4")
    public Double Calif_4;

    @ColumnInfo(name = "Can_Ents")
    public int Can_Ents;

}
