package com.example.nsilva.miapp1.entidad;

import java.util.Date;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

@Entity(tableName = "tabla_solicitud")
public class eSolicitud {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "nIDGrupo")
    public int nIDGrupo;

    @ColumnInfo(name = "nCodCagrgoGrupo")
    public int nCodCagrgoGrupo;

    @ColumnInfo(name = "cCliente")
    public String cCliente;

    @ColumnInfo(name = "dFechaReg")
    @TypeConverters(DateConverter.class)
    public Date dFechaReg=new Date();


    @ColumnInfo(name = "nPrestamo")
    public Double nPrestamo;

    @ColumnInfo(name = "nNumCuotas")
    public int nNumCuotas;

    @ColumnInfo(name = "nProd")
    public int nProd;

    @ColumnInfo(name = "cNomProd")
    public String cNomProd;

    @ColumnInfo(name = "nEnviado")
    public int nEnviado=0;

    @ColumnInfo(name = "cCodUsuAna")
    public String cCodUsuAna="";

    @ColumnInfo(name = "nMontoCuota")
    public Double nMontoCuota;

    @ColumnInfo(name = "nTipoPlazo")
    public int nTipoPlazo;

    @ColumnInfo(name = "sFechaPago")
    public String sFechaPago;


    @ColumnInfo(name = "cUser")
    public String cUser="";

    @ColumnInfo(name = "cResultado")
    public String cResultado="";

    @ColumnInfo(name = "nEnvioCorrecto")
    public int nEnvioCorrecto=0;

    @ColumnInfo(name = "nAnulado")
    public int nAnulado=0;

    @ColumnInfo(name = "nAmpliado")
    public int nAmpliado=0;

    @ColumnInfo(name = "nCampCuotasSinInt")
    public int nCampCuotasSinInt=0;

    @ColumnInfo(name = "nCodDestinoCredito") // mdipas 2024
    public int nCodDestinoCredito;

}
