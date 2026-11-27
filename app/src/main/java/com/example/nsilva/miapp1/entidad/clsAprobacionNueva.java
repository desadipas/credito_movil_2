package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class clsAprobacionNueva implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("cMovil1")
    public String cMovil1;

    @SerializedName("cGenero")
    public String cGenero;

    @SerializedName("cEstadoCiv")
    public String cEstadoCiv;

    @SerializedName("cCategoria2")
    public String cCategoria2;

    @SerializedName("cCodUsuCob")
    public String cCodUsuCob;


    @SerializedName("cDistritoDom")
    public String cDistritoDom;

    @SerializedName("cZonaDom")
    public String cZonaDom;

    @SerializedName("cDirecccionDom")
    public String cDirecccionDom;

    @SerializedName("nLatitud")
    public Double nLatitud;

    @SerializedName("nLongitud")
    public Double nLongitud;

    @SerializedName("ccodusu")
    public String ccodusu;

    @SerializedName("dFecha")
    public Date dFecha;

    @SerializedName("ncodcred")
    public int ncodcred;

    @SerializedName("cRazonSocial")
    public String cRazonSocial;

    @SerializedName("cActividadEcon")
    public String cActividadEcon;

    @SerializedName("nLatNeg")
    public Double nLatNeg;

    @SerializedName("nLongNeg")
    public Double nLongNeg;

    @SerializedName("nVentasDiarias")
    public Double nVentasDiarias;

    @SerializedName("cDistritoNeg")
    public String cDistritoNeg;

    @SerializedName("cZonaNeg")
    public String cZonaNeg;

    @SerializedName("cDireccionNeg")
    public String cDireccionNeg;

    @SerializedName("cResultadoCall")
    public String cResultadoCall;


    @SerializedName("dFechaCall")
    public Date dFechaCall;

    @SerializedName("cResultadoVerif")
    public String cResultadoVerif;

    @SerializedName("cUsuVerificador")
    public String cUsuVerificador;

    @SerializedName("cComentarioSustento")
    public String cComentarioSustento;

    @SerializedName("nPrestamoMaximo")
    public Double nPrestamoMaximo;

    @SerializedName("nTasaAsignada")
    public Double nTasaAsignada;

    @SerializedName("nPrestamo")
    public Double nPrestamo;

    @SerializedName("nSaldoAmpliado")
    public Double nSaldoAmpliado;

    @SerializedName("cDesembolsoBanco")
    public String cDesembolsoBanco;

    @SerializedName("nCuotas")
    public int nCuotas;

    @SerializedName("nMontoCuota")
    public Double nMontoCuota;

    @SerializedName("cTipoAprobacion")
    public String cTipoAprobacion;

    @SerializedName("nPagoPromedio")
    public Double nPagoPromedio;

    @SerializedName("nMontoCuotaAnt")
    public Double nMontoCuotaAnt;

    @SerializedName("nPrestamoAnt")
    public Double nPrestamoAnt;

    @SerializedName("nProd")
    public int nProd;

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("cProducto")
    public String cProducto;

    @SerializedName("nVerificacion")
    public int nVerificacion;

    @SerializedName("nExcepcion")
    public int nExcepcion=0;

    @SerializedName("cComentarioExcepcion")
    public String cComentarioExcepcion="";

    @SerializedName("oImagenes")
    public ArrayList<clsVerificacionClienteImagenes> oImagenes;

    @SerializedName("oRecord")
    public ArrayList<clsRecordNuevo> oRecord;

    @SerializedName("oSBS")
    public ArrayList<clsSBSHist> oSBS;

    @SerializedName("oSBSDetalle")
    public ArrayList<clsSBSHistDet> oSBSDetalle;

    @SerializedName("nCampCuotasSinInt")
    public int nCampCuotasSinInt;

}
