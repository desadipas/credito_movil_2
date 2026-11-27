package com.example.nsilva.miapp1;

import java.io.Serializable;

/**
 * Created by nsilva on 27/05/2018.
 */

public class clsDesembolso implements Serializable {


    private String sCodAge;
    private String sCodCred;
    private String sCredito;
    private String sCliente;
    private String sDNI;
    private String sPrestamo;
    private String sAsesor;
    private String sTasa;
    private String sCuotas;
    private String sMontoCuota;
    private String sAmpliado;

    public void SetAmpliado(String psAmpliado){
        this.sAmpliado=psAmpliado.trim();
    }

    public String GetsAmpliado(){
        return  sAmpliado;
    }

    public void SetMontoCuota(String psMontoCuota){
        this.sMontoCuota=psMontoCuota;
    }

    public String GetMontoCuota(){
        return  sMontoCuota;
    }


    public void SetCuotas(String psCuotas){
        this.sCuotas=psCuotas;
    }

    public String GetCuotas(){
        return  sCuotas;
    }

    public void SetTasa(String psTasa){
        this.sTasa=psTasa;
    }

    public String GetTasa(){
        return  sTasa;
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

    public void SetDNI(String psDNI){
        this.sDNI=psDNI;
    }

    public String GetDNI(){
        return  sDNI;
    }
    public void SetCliente(String psCliente){
        this.sCliente=psCliente;
    }

    public String GetCliente(){
        return  sCliente;
    }


    public void SetCredito(String psCredito){
        this.sCredito=psCredito;
    }

    public String GetCredito(){
        return  sCredito;
    }

    public void SetCodCred(String psCodCred){
        this.sCodCred=psCodCred;
    }

    public String GetCodCred(){
        return  sCodCred;
    }


    public void SetCodAge(String psCodAge){
        this.sCodAge=psCodAge;
    }

    public String GetCodAge(){
        return  sCodAge;
    }


}
