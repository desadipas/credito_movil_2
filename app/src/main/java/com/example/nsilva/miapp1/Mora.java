package com.example.nsilva.miapp1;

import java.io.Serializable;

/**
 * Created by nsilva on 19/01/2018.
 */

public class Mora implements Serializable {

    private String sDNI;
    private String sCliente;
    private String sDiasAtraso;
    private String sFecCompromiso;
    private String sUlrimaGestion;
    private String sMontoComp;
    private String sComent;

    public void SetCliente(String psCliente){
        this.sCliente=psCliente;
    }

    public String GetCliente(){
        return sCliente;
    }

    public void SetDNI(String psDNI){
        this.sDNI=psDNI;
    }

    public String GetDNI(){
        return sDNI;
    }

    public void SetDiasAtraso(String psDiasAtraso){
        this.sDiasAtraso=psDiasAtraso;
    }

    public String GetDiasAtraso(){
        return sDiasAtraso;
    }

    public void SetFecCompromiso(String psFecCompromiso){
        this.sFecCompromiso=psFecCompromiso;
    }

    public String GetFecCompromiso(){
        return sFecCompromiso;
    }

    public void SetUlrimaGestion(String psUlrimaGestion){
        this.sUlrimaGestion=psUlrimaGestion;
    }

    public String GetUlrimaGestion(){
        return sUlrimaGestion;
    }

    public void SetMontoComp(String psMontoComp){
        this.sMontoComp=psMontoComp;
    }

    public String GetMontoComp(){
        return sMontoComp;
    }

    public void SetComent(String psComent){
        this.sComent=psComent;
    }

    public String GetComent(){
        return sComent;
    }

}
