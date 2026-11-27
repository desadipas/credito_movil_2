package com.example.nsilva.miapp1.entidad;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import androidx.annotation.NonNull;

import java.util.Date;

@Entity(tableName = "tabla_creditospordesemb")
public class eCreditosXDesemb {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "dFechaReg")
    @TypeConverters(DateConverter.class)
    public Date dFechaReg=new Date();

    @ColumnInfo(name = "nEnviado")
    public int nEnviado=0;

    @ColumnInfo(name = "cUser")
    public String cUser="";

    @ColumnInfo(name = "cResultado")
    public String cResultado="";

    @ColumnInfo(name = "nEnvioCorrecto")
    public int nEnvioCorrecto=0;


    @ColumnInfo(name = "nCodCred")
    public long nCodCred;
    @ColumnInfo(name = "nCodAge")
    public long nCodAge;
    @ColumnInfo(name = "Credito")
    public String Credito;
    @ColumnInfo(name = "cDoc")
    public String cDoc;
    @ColumnInfo(name = "Cliente")
    public String Cliente;
    @ColumnInfo(name = "nPrestamo")
    public Double nPrestamo;
    @ColumnInfo(name = "cCodUsuCob")
    public String cCodUsuCob;
    @ColumnInfo(name = "nTasaComp")
    public Double nTasaComp;
    @ColumnInfo(name = "nCuotas")
    public int nCuotas;
    @ColumnInfo(name = "nMontoCuota")
    public double nMontoCuota;
    @ColumnInfo(name = "bAmpliado")
    public int  bAmpliado;

    @ColumnInfo(name = "nDesembolsado")
    public int  nDesembolsado=0;

    @ColumnInfo(name = "nAnulado")
    public int  nAnulado=0;

    @ColumnInfo(name = "nEstado")
    public int  nEstado=0;

    @ColumnInfo(name = "nHoraReintento")
    public long nHoraReintento=0;


}
