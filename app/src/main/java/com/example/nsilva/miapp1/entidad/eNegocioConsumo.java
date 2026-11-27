package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_negocioconsumo")
public class eNegocioConsumo {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "dFechareg")
    @TypeConverters(DateConverter.class)
    public Date dFechareg;

    @ColumnInfo(name = "nEnviado")
    public int nEnviado=0;

    @ColumnInfo(name = "nActualizado")
    public int nActualizado=0;

    @ColumnInfo(name = "cUser")
    public String cUser;

    @ColumnInfo(name = "nLatitud")
    public Double nLatitud;

    @ColumnInfo(name = "nLongitud")
    public Double nLongitud;

    @ColumnInfo(name = "cNomBanco")
    public String cNomBanco;

    @ColumnInfo(name = "cCtaBanco")
    public String cCtaBanco;

    @ColumnInfo(name = "cNomConyuge")
    public String cNomConyuge;

    @ColumnInfo(name = "cDNIConyuge")
    public String cDNIConyuge;

    @ColumnInfo(name = "nNumDep")
    public int nNumDep;

    @ColumnInfo(name = "cTipoRelaLab")
    public String cTipoRelaLab;

    @ColumnInfo(name = "cTelefEmp")
    public String cTelefEmp;

    @ColumnInfo(name = "cNomEmp")
    public String cNomEmp;

    @ColumnInfo(name = "cDirecEmp")
    public String cDirecEmp;

    @ColumnInfo(name = "cCargo")
    public String cCargo;

    @ColumnInfo(name = "nSueldoBruto")
    public Double nSueldoBruto;

    @ColumnInfo(name = "dFechaIngEmp")
    @TypeConverters(DateConverter.class)
    public Date dFechaIngEmp;



}
