package com.example.nsilva.miapp1;

import java.io.Serializable;

public class ClsListaSuperv implements Serializable {

    private String sCodCred;
    private String sCliente;
    private String sDiasAtraso;
    private String sUltFechaPago;
    private String sDiasNoPago;
    private String sPrestamo;
    private String sAsesor;
    private String sSaldoCartera;
    private String sCuotasPend;
    private String sDoc;


    public void SetDoc(String psDoc){
        this.sDoc=psDoc;
    }

    public String GetDoc(){
        return  sDoc;
    }


    public void SetCuotasPend(String psCuotasPend){
        this.sCuotasPend=psCuotasPend;
    }

    public String GetCuotasPend(){
        return  sCuotasPend;
    }


    public void SetSaldoCartera(String psSaldoCartera){
        this.sSaldoCartera=psSaldoCartera;
    }

    public String GetSaldoCartera(){
        return  sSaldoCartera;
    }


    public void SetAsesor(String psAsesor){
        this.sAsesor=psAsesor;
    }

    public String GetAsesor(){
        return  sAsesor;
    }


    public void SetPrestamo(String psPrestamo){
        this.sPrestamo=psPrestamo;
    }

    public String GetPrestamo(){
        return  sPrestamo;
    }


    public void SetDiasNoPago(String psDiasNoPago){
        this.sDiasNoPago=psDiasNoPago;
    }

    public String GetDiasNoPago(){
        return  sDiasNoPago;
    }


    public void SetUltFechaPago(String psUltFechaPago){
        this.sUltFechaPago=psUltFechaPago;
    }

    public String GetUltFechaPago(){
        return  sUltFechaPago;
    }


    public void SetDiasAtraso(String psDiasAtraso){
        this.sDiasAtraso=psDiasAtraso;
    }

    public String GetDiasAtraso(){
        return  sDiasAtraso;
    }


    public void SetCliente(String psCliente){
        this.sCliente=psCliente;
    }

    public String GetCliente(){
        return  sCliente;
    }

    public void SetCodCred(String psCodCred){
        this.sCodCred=psCodCred;
    }

    public String GetCodCred(){
        return  sCodCred;
    }

}
