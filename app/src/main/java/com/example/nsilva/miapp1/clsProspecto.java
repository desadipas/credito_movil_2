package com.example.nsilva.miapp1;

import java.io.Serializable;

/**
 * Created by nsilva on 19/04/2018.
 */

public class clsProspecto  implements Serializable {

    private String sDNI;
    private String sNomApe;
    private String sMonto;
    private String sCuotas;
    private String sCuota;
    private String sZona;
    private String sDirNeg;
    private String sReferencia;
    private String sCelular;
    private String sAsesor;


    public void SetCelular(String psCelular){
        this.sCelular=psCelular;
    }

    public String GetCelular(){
        return  sCelular;
    }

    public void SetReferencia(String psReferencia){
        this.sReferencia=psReferencia;
    }

    public String GetReferencia(){
        return  sReferencia;
    }


    public void SetDirNeg(String psDirNeg){
        this.sDirNeg=psDirNeg;
    }

    public String GetDirNeg(){
        return  sDirNeg;
    }


    public void SetAsesor(String psAsesor){
        this.sAsesor=psAsesor;
    }

    public String GetAsesor(){
        return  sAsesor;
    }


    public void SetZona(String psZona){
        this.sZona=psZona;
    }

    public String GetZona(){
        return  sZona;
    }

    public void SetCuota(String psCuota){
        this.sCuota=psCuota;
    }

    public String GetCuota(){
        return  sCuota;
    }


    public void SetCuotas(String psCuotas){
        this.sCuotas=psCuotas;
    }

    public String GetCuotas(){
        return  sCuotas;
    }

    public void SetMonto(String psMonto){
        this.sMonto=psMonto;
    }

    public String GetMonto(){
        return  sMonto;
    }


    public void SetDNI(String psDNI){
        this.sDNI=psDNI;
    }

    public String GetDNI(){
        return  sDNI;
    }

    public void SetNomApe(String psNomApe){
        this.sNomApe=psNomApe;
    }

    public String GetNomApe(){
        return  sNomApe;
    }


}
