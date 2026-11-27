package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.google.gson.annotations.SerializedName;

import java.util.Date;

@Entity(tableName = "tabla_aprobaciones")
public class eAprobacion {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "nID")
    public long nID;

    @ColumnInfo(name = "cDoc")
    public String cDoc;

    @ColumnInfo(name = "cCliente")
    public String cCliente;

    @ColumnInfo(name = "cMovil1")
    public String cMovil1;

    @ColumnInfo(name = "cGenero")
    public String cGenero;

    @ColumnInfo(name = "cEstadoCiv")
    public String cEstadoCiv;

    @ColumnInfo(name = "cCategoria2")
    public String cCategoria2;

    @ColumnInfo(name = "cCodUsuCob")
    public String cCodUsuCob;

    @ColumnInfo(name = "cDistritoDom")
    public String cDistritoDom;

    @ColumnInfo(name = "cZonaDom")
    public String cZonaDom;

    @ColumnInfo(name = "cDirecccionDom")
    public String cDirecccionDom;

    @ColumnInfo(name = "nLatitud")
    public Double nLatitud;

    @ColumnInfo(name = "nLongitud")
    public Double nLongitud;

    @ColumnInfo(name = "ccodusu")
    public String ccodusu;

    @ColumnInfo(name = "dFecha")
    @TypeConverters(DateConverter.class)
    public Date dFecha;

    @ColumnInfo(name = "ncodcred")
    public int ncodcred;

    @ColumnInfo(name = "cRazonSocial")
    public String cRazonSocial;

    @ColumnInfo(name = "cActividadEcon")
    public String cActividadEcon;

    @ColumnInfo(name = "nLatNeg")
    public Double nLatNeg;

    @ColumnInfo(name = "nLongNeg")
    public Double nLongNeg;

    @ColumnInfo(name = "nVentasDiarias")
    public Double nVentasDiarias;

    @ColumnInfo(name = "cDistritoNeg")
    public String cDistritoNeg;

    @ColumnInfo(name = "cZonaNeg")
    public String cZonaNeg;

    @ColumnInfo(name = "cDireccionNeg")
    public String cDireccionNeg;

    @ColumnInfo(name = "cResultadoCall")
    public String cResultadoCall;

    @ColumnInfo(name = "dFechaCall")
    @TypeConverters(DateConverter.class)
    public Date dFechaCall;

    @ColumnInfo(name = "cResultadoVerif")
    public String cResultadoVerif;

    @ColumnInfo(name = "cUsuVerificador")
    public String cUsuVerificador;

    @ColumnInfo(name = "cComentarioSustento")
    public String cComentarioSustento;

    @ColumnInfo(name = "nPrestamoMaximo")
    public Double nPrestamoMaximo;

    @ColumnInfo(name = "nTasaAsignada")
    public Double nTasaAsignada;

    @ColumnInfo(name = "nPrestamo")
    public Double nPrestamo;

    @ColumnInfo(name ="nSaldoAmpliado")
    public Double nSaldoAmpliado;

    @ColumnInfo(name = "cDesembolsoBanco")
    public String cDesembolsoBanco;

    @ColumnInfo(name = "nCuotas")
    public int nCuotas;

    @ColumnInfo(name = "nMontoCuota")
    public Double nMontoCuota;

    @ColumnInfo(name = "cTipoAprobacion")
    public String cTipoAprobacion;

    @ColumnInfo(name = "nPagoPromedio")
    public Double nPagoPromedio;

    @ColumnInfo(name = "nMontoCuotaAnt")
    public Double nMontoCuotaAnt;

    @ColumnInfo(name = "nPrestamoAnt")
    public Double nPrestamoAnt;

    @ColumnInfo(name = "nProd")
    public int nProd;

    @ColumnInfo(name = "nCodAge")
    public int nCodAge;

    @ColumnInfo(name = "cProducto")
    public String cProducto;

    @ColumnInfo(name = "cComentario")
    public String cComentario="";

    @ColumnInfo(name = "nResultado")
    public int nResultado=0;

    @ColumnInfo(name = "nHoraReintento")
    public long nHoraReintento=0;

    @ColumnInfo(name = "nEstado")
    public int nEstado=0;

    @ColumnInfo(name = "nVerificacion")
    public int nVerificacion=0;

    @ColumnInfo(name = "nExcepcion")
    public int nExcepcion=0;

    @ColumnInfo(name = "cComentarioExcepcion")
    public String cComentarioExcepcion="";

    @ColumnInfo(name = "nGrupo")
    public int nGrupo = 0;

    @ColumnInfo(name = "nCampCuotasSinInt")
    public int nCampCuotasSinInt = 0;


}
