package com.example.nsilva.miapp1;

import java.io.Serializable;

public class Deudas  implements Serializable {

    private String FECHAREPORTE;
    private String ENTIDAD;
    private String MONEDA;
    private String DIASATRASO;
    private String CLASIFICACION;
    private String SALDO;
    private String TIPODEUDA;


    public void SetFechaReporte(String pFechaReporte){
        this.FECHAREPORTE=pFechaReporte;
    }

    public String GetFechaReporte(){
        return FECHAREPORTE;
    }


    public void SetENTIDAD(String pENTIDAD){
        this.ENTIDAD=pENTIDAD;
    }

    public String GetENTIDAD(){
        return ENTIDAD;
    }

    public void SetMONEDA(String pMONEDA){
        this.MONEDA=pMONEDA;
    }

    public String GetMONEDA(){
        return MONEDA;
    }

    public void SetDIASATRASO(String pDIASATRASO){
        this.DIASATRASO=pDIASATRASO;
    }

    public String GetDIASATRASO(){
        return DIASATRASO;
    }

    public void SetCLASIFICACION(String pCLASIFICACION){
        this.CLASIFICACION=pCLASIFICACION;
    }

    public String GetCLASIFICACION(){
        return CLASIFICACION;
    }


    public void SetSALDO(String pSALDO){
        this.SALDO=pSALDO;
    }

    public String GetSALDO(){
        return SALDO;
    }

    public void SetTIPODEUDA(String pTIPODEUDA){
        this.TIPODEUDA=pTIPODEUDA;
    }

    public String GetTIPODEUDA(){
        return TIPODEUDA;
    }


}
