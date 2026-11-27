package com.example.nsilva.miapp1;

import java.io.Serializable;

public class clsIngresoEgreso implements Serializable {

    private String sOperacion;
    private String sMonto;
    private String  cTipoOperacion;

    public void SetTipoOperacion(String psTipoOperacion){
        this.cTipoOperacion=psTipoOperacion;
    }

    public String GetTipoOperacion(){
        return cTipoOperacion;
    }


    public void SetOperacion(String psOperacion){
        this.sOperacion=psOperacion;
    }

    public String GetOperacion(){
        return sOperacion;
    }

    public void SetMonto(String psMonto){
        this.sMonto=psMonto;
    }

    public String GetMonto(){
        return sMonto;
    }



}
