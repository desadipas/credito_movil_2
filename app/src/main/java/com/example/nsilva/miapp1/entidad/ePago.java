package com.example.nsilva.miapp1.entidad;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.util.Date;

@Entity(tableName = "tabla_pagos")
public  class ePago {

    @ColumnInfo(name = "dFechaData")
    @TypeConverters(DateConverter.class)
    public Date dFechaData;

    @ColumnInfo(name = "cDoc")
    public String cDoc;
    @ColumnInfo(name = "cNomcliente")
    public String cNomcliente;

    @ColumnInfo(name = "dFechaVenc")
    @TypeConverters(DateConverter.class)
    public Date dFechaVenc;

    @ColumnInfo(name = "nPrestamo")
    public Double nPrestamo;
    @ColumnInfo(name = "nCodAge")
    public int nCodAge;

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "nCodCred")
    public int nCodCred;

    @ColumnInfo(name = "nMonto")
    public Double nMonto;
    @ColumnInfo(name = "cMovil")
    public String cMovil;
    @ColumnInfo(name = "cZonaPersona")
    public String cZonaPersona;
    @ColumnInfo(name = "cDireccionDom")
    public String cDireccionDom;
    @ColumnInfo(name = "cZonaNegocio")
    public String cZonaNegocio;
    @ColumnInfo(name = "cDirecNeg")
    public String cDirecNeg;
    @ColumnInfo(name = "nNroProxCuota")
    public int nNroProxCuota;
    @ColumnInfo(name = "nDeudaAtrasada")
    public Double nDeudaAtrasada;
    @ColumnInfo(name = "nDiasAtraso")
    public int nDiasAtraso;

    @ColumnInfo(name = "UltFecCob")
    @TypeConverters(DateConverter.class)
    public Date UltFecCob;

    @ColumnInfo(name = "cMovil2")
    public String cMovil2;
    @ColumnInfo(name = "cReferencia")
    public String cReferencia;
    @ColumnInfo(name = "cRazonSocial")
    public String cRazonSocial;
    @ColumnInfo(name = "nMontoCancelaCuota")
    public Double nMontoCancelaCuota;
    @ColumnInfo(name = "nMontoCancelaCredito")
    public Double nMontoCancelaCredito;
    @ColumnInfo(name = "sAmpliacion")
    public String sAmpliacion;
    @ColumnInfo(name = "nLatitud")
    public float nLatitud;
    @ColumnInfo(name = "nLongitud")
    public float nLongitud;
    @ColumnInfo(name = "nPagoMinio")
    public Double nPagoMinio;
    @ColumnInfo(name = "bPagadoHoy")
    public boolean bPagadoHoy;

    @ColumnInfo(name = "nIDGrupo")
    public int nIDGrupo;

    @ColumnInfo(name = "cCodUsuCob")
    public String cCodUsuCob;
    @ColumnInfo(name = "nPorAmpliar")
    public int nPorAmpliar;
    @ColumnInfo(name = "nAmpliado")
    public int nAmpliado;
    @ColumnInfo(name = "nNumPagosDelDia")
    public int nNumPagosDelDia;

    @ColumnInfo(name = "nCuotasTotales")
    public int nCuotasTotales;
    @ColumnInfo(name = "nCuotasPagadas")
    public int nCuotasPagadas;
    @ColumnInfo(name = "nCuotasPendientes")
    public int nCuotasPendientes;


    @ColumnInfo(name = "nProd")
    public int nProd;

    @ColumnInfo(name = "nCiclos")
    public int nCiclos;

    @ColumnInfo(name = "cCategoria")
    public String cCategoria;

    @ColumnInfo(name = "cCodUsuAnalista")
    public String cCodUsuAnalista;

    @ColumnInfo(name = "nOrdenRuta")
    public int nOrdenRuta;

    @ColumnInfo(name = "nPagopromedio")
    public Double nPagopromedio=0.0;


    public String getcDoc() {
        return cDoc;
    }

    public void setcDoc(String cDoc) {
        this.cDoc = cDoc;
    }

    public String getcNomcliente() {
        return cNomcliente;
    }

    public void setcNomcliente(String cNomcliente) {
        this.cNomcliente = cNomcliente;
    }

    public Date getdFechaVenc() {
        return dFechaVenc;
    }

    public void setdFechaVenc(Date dFechaVenc) {
        this.dFechaVenc = dFechaVenc;
    }

    public Double getnPrestamo() {
        return nPrestamo;
    }

    public void setnPrestamo(Double nPrestamo) {
        this.nPrestamo = nPrestamo;
    }

    public int getnCodAge() {
        return nCodAge;
    }

    public void setnCodAge(int nCodAge) {
        this.nCodAge = nCodAge;
    }

    public int getnCodCred() {
        return nCodCred;
    }

    public void setnCodCred(int nCodCred) {
        this.nCodCred = nCodCred;
    }

    public Double getnMonto() {
        return nMonto;
    }

    public void setnMonto(Double nMonto) {
        this.nMonto = nMonto;
    }

    public String getcMovil() {
        return cMovil;
    }

    public void setcMovil(String cMovil) {
        this.cMovil = cMovil;
    }

    public String getcZonaPersona() {
        return cZonaPersona;
    }

    public void setcZonaPersona(String cZonaPersona) {
        this.cZonaPersona = cZonaPersona;
    }

    public String getcDireccionDom() {
        return cDireccionDom;
    }

    public void setcDireccionDom(String cDireccionDom) {
        this.cDireccionDom = cDireccionDom;
    }

    public String getcZonaNegocio() {
        return cZonaNegocio;
    }

    public void setcZonaNegocio(String cZonaNegocio) {
        this.cZonaNegocio = cZonaNegocio;
    }

    public String getcDirecNeg() {
        return cDirecNeg;
    }

    public void setcDirecNeg(String cDirecNeg) {
        this.cDirecNeg = cDirecNeg;
    }

    public int getnNroProxCuota() {
        return nNroProxCuota;
    }

    public void setnNroProxCuota(int nNroProxCuota) {
        this.nNroProxCuota = nNroProxCuota;
    }

    public Double getnDeudaAtrasada() {
        return nDeudaAtrasada;
    }

    public void setnDeudaAtrasada(Double nDeudaAtrasada) {
        this.nDeudaAtrasada = nDeudaAtrasada;
    }

    public int getnDiasAtraso() {
        return nDiasAtraso;
    }

    public void setnDiasAtraso(int nDiasAtraso) {
        this.nDiasAtraso = nDiasAtraso;
    }

    public Date getUltFecCob() {
        return UltFecCob;
    }

    public void setUltFecCob(Date ultFecCob) {
        UltFecCob = ultFecCob;
    }

    public String getcMovil2() {
        return cMovil2;
    }

    public void setcMovil2(String cMovil2) {
        this.cMovil2 = cMovil2;
    }

    public String getcReferencia() {
        return cReferencia;
    }

    public void setcReferencia(String cReferencia) {
        this.cReferencia = cReferencia;
    }

    public String getcRazonSocial() {
        return cRazonSocial;
    }

    public void setcRazonSocial(String cRazonSocial) {
        this.cRazonSocial = cRazonSocial;
    }

    public Double getnMontoCancelaCuota() {
        return nMontoCancelaCuota;
    }

    public void setnMontoCancelaCuota(Double nMontoCancelaCuota) {
        this.nMontoCancelaCuota = nMontoCancelaCuota;
    }

    public Double getnMontoCancelaCredito() {
        return nMontoCancelaCredito;
    }

    public void setnMontoCancelaCredito(Double nMontoCancelaCredito) {
        this.nMontoCancelaCredito = nMontoCancelaCredito;
    }

    public String getsAmpliacion() {
        return sAmpliacion;
    }

    public void setsAmpliacion(String sAmpliacion) {
        this.sAmpliacion = sAmpliacion;
    }

    public float getnLatitud() {
        return nLatitud;
    }

    public void setnLatitud(float nLatitud) {
        this.nLatitud = nLatitud;
    }

    public float getnLongitud() {
        return nLongitud;
    }

    public void setnLongitud(float nLongitud) {
        this.nLongitud = nLongitud;
    }

    public Double getnPagoMinio() {
        return nPagoMinio;
    }

    public void setnPagoMinio(Double nPagoMinio) {
        this.nPagoMinio = nPagoMinio;
    }

    public boolean isbPagadoHoy() {
        return bPagadoHoy;
    }

    public void setbPagadoHoy(boolean bPagadoHoy) {
        this.bPagadoHoy = bPagadoHoy;
    }

    public String getcCodUsuCob() {
        return cCodUsuCob;
    }

    public void setcCodUsuCob(String cCodUsuCob) {
        this.cCodUsuCob = cCodUsuCob;
    }

    public int getnPorAmpliar() {
        return nPorAmpliar;
    }

    public void setnPorAmpliar(int nPorAmpliar) {
        this.nPorAmpliar = nPorAmpliar;
    }

    public int getnAmpliado() {
        return nAmpliado;
    }

    public void setnAmpliado(int nAmpliado) {
        this.nAmpliado = nAmpliado;
    }

    public int getnNumPagosDelDia() {
        return nNumPagosDelDia;
    }

    public void setnNumPagosDelDia(int nNumPagosDelDia) {
        this.nNumPagosDelDia = nNumPagosDelDia;
    }
}
