package com.example.nsilva.miapp1;

import java.io.Serializable;

/**
 * Created by nsilva on 28/11/2017.
 */

public class Pagos implements Serializable {

    private String sCliente;
    private String sFecha;
    public String sPrestamo;
    private String sCodAge;
    private String sCredito;
    private String sMonto;
    private String cMovil1;
    private String cZonaPersona;
    private String cDireccionDom;
    private String cZonaNegocio;
    private String cDirecNeg;
    private String nNroProxCuota;
    private String nDeudaAtrasada;
    private String nDiasAtraso;
    private String UltFecCob;
    private String cMovil2;
    private String cReferencia;
    private String cRazonSocial;
    private String nMontoCancelaCuota;
    private String nMontoCancelaCredito;
    private String sAmpliacion;
    private String sDoc;
    public String sLatitud;
    public String sLongitud;
    private String sPagoMinio;
    public Double nDistancia;

    public void SetPagoMinio(String pPagoMinio){
        this.sPagoMinio=pPagoMinio;
    }

    public String GetPagoMinio(){
        return sPagoMinio;
    }

    public void SetLatitud(String pLatitud){
        this.sLatitud=pLatitud;
    }

    public String GetLatitud(){
        return sLatitud;
    }

    public void SetLongitud(String pLongitud){
        this.sLongitud=pLongitud;
    }

    public String GetLongitud(){
        return sLongitud;
    }


    public void SetDocumento(String pDocumento){
        this.sDoc=pDocumento;
    }

    public String GetDocumento(){
        return sDoc;
    }


    public void SetAmpliacion(String pAmpliacion){
        this.sAmpliacion=pAmpliacion;
    }

    public String GetAmpliacion(){
        return sAmpliacion;
    }


    public void SetMontoCancelaCredito(String pMontoCancelaCredito){
        this.nMontoCancelaCredito=pMontoCancelaCredito;
    }

    public String GetMontoCancelaCredito(){
        return nMontoCancelaCredito;
    }


    public void SetMontoCancelaCuota(String pMontoCancelaCuota){
        this.nMontoCancelaCuota=pMontoCancelaCuota;
    }

    public String GetMontoCancelaCuota(){
        return nMontoCancelaCuota;
    }

    public void SetCodAge(String pCodAge){
        this.sCodAge=pCodAge;
    }

    public String GetCodAge(){
        return sCodAge;
    }

    public void SetMovil2(String pMovil2){
        this.cMovil2=pMovil2;
    }

    public String GetMovil2(){
        return cMovil2;
    }

    public void SetReferencia(String pReferencia){
        this.cReferencia=pReferencia;
    }

    public String GetReferencia(){
        return cReferencia;
    }

    public void SetRazonSocial(String pRazonSocial){
        this.cRazonSocial=pRazonSocial;
    }

    public String GetRazonSocial(){
        return cRazonSocial;
    }

    public void SetUltFecCob(String pUltFecCob){
        this.UltFecCob=pUltFecCob;
    }

    public String GetUltFecCob(){
        return UltFecCob;
    }

    public void SetnDiasAtraso(String pDiasAtraso){
        this.nDiasAtraso=pDiasAtraso;
    }

    public String GetDiasAtraso(){
        return nDiasAtraso;
    }

    public void SetDeudaAtrasada(String pDeudaAtrasada){
        this.nDeudaAtrasada=pDeudaAtrasada;
    }

    public String GetDeudaAtrasada(){
        return nDeudaAtrasada;
    }

    public void SetNroProxCuota(String pNroProxCuota){
        this.nNroProxCuota=pNroProxCuota;
    }

    public String GetNroProxCuota(){
        return nNroProxCuota;
    }

    public void SetDirecNeg(String psDirecNeg){
        this.cDirecNeg=psDirecNeg;
    }

    public String GetDirecNeg(){
        return cDirecNeg;
    }

    public void SetZonaZonaNegocio(String psZonaNegocio){
        this.cZonaNegocio=psZonaNegocio;
    }

    public String GetZonaNegocio(){
        return cZonaNegocio;
    }

    public void SetZonaDireccionDom(String psDireccionDom){
        this.cDireccionDom=psDireccionDom;
    }

    public String GetDireccionDom(){
        return cDireccionDom;
    }

    public void SetZonaPersona(String psZonaPersona){
        this.cZonaPersona=psZonaPersona;
    }

    public String GetZonaPersona(){
        return cZonaPersona;
    }

    public void SetMovil1(String psMovil1){
        this.cMovil1=psMovil1;
    }

    public String GetMovil1(){
        return cMovil1;
    }

    public void SetCliente(String psCliente){
        this.sCliente=psCliente;
    }

    public String GetCliente(){
        return sCliente;
    }

    public void SetFecha(String psFecha){
        this.sFecha=psFecha;
    }

    public String GetFecha(){
        return sFecha;
    }

    public void SetPrestamo(String psPrestamo){
        this.sPrestamo=psPrestamo;
    }

    public String GetPrestamo(){
        return sPrestamo;
    }

    public void SetCredito(String psCredito){
        this.sCredito=psCredito;
    }

    public String GetCredito(){
        return sCredito;
    }

    public void SetMonto(String psMonto){
        this.sMonto=psMonto;
    }

    public String GetMonto(){
        return sMonto;
    }
}
