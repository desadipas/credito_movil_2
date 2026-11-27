package com.example.nsilva.miapp1;

/**
 * Created by nsilva on 22/05/2018.
 */

public class clslytsolAmp {

    private String sFechaSol;
    private String sDoc;
    private String sPrestamo;
    private String sPlazo;
    private String sAsesor;
    private String sMovil;


    public void SetMovil(String psMovil){
        this.sMovil=psMovil;
    }

    public String GetMovil(){
        return sMovil;
    }


    public void SetAsesor(String psAsesor){
        this.sAsesor=psAsesor;
    }

    public String GetAsesor(){
        return sAsesor;
    }



    public void SetPlazo(String psPlazo){
        this.sPlazo=psPlazo;
    }

    public String GetPlazo(){
        return sPlazo;
    }


    public void SetPrestamo(String psPrestamo){
        this.sPrestamo=psPrestamo;
    }

    public String GetPrestamo(){
        return sPrestamo;
    }



    public void SetDoc(String psDoc){
        this.sDoc=psDoc;
    }

    public String GetDoc(){
        return sDoc;
    }


    public void SetFechaSol(String psFecha){
        this.sFechaSol=psFecha;
    }

    public String GetFechaSol(){
        return sFechaSol;
    }


}
