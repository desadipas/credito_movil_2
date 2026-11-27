package com.example.nsilva.miapp1;

import java.io.Serializable;

/**
 * Created by nsilva on 26/03/2018.
 */

public class ClsCabChat implements Serializable {

    private String sFecha;
    private String sNomCliente;
    private String sNumMsj;
    private String sCodUsuCliente;
    private int nNumMsj;


    public void SetFecha(String psFecha){
        this.sFecha=psFecha;
    }

    public String GetFecha(){
        return sFecha;
    }

    public void SetCodUsuCliente(String psCodUsuCliente){
        this.sCodUsuCliente=psCodUsuCliente;
    }

    public String GetCodUsuCliente(){
        return sCodUsuCliente;
    }


    public void SetNomCliente(String psNomCliente){
        this.sNomCliente=psNomCliente;
    }

    public String GetNomCliente(){
        return sNomCliente;
    }

    public void SetNumMsj(String psNumMsj){
        this.sNumMsj=psNumMsj;
    }

    public String GetNumMsj(){
        return sNumMsj;
    }

    public void SetEntNumMsj(int pnNumMsj){
        this.nNumMsj=pnNumMsj;
    }

    public int GetEntNumMsj(){
        return nNumMsj;
    }

}
