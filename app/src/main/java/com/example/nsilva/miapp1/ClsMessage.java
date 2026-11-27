package com.example.nsilva.miapp1;

import java.io.Serializable;

/**
 * Created by nsilva on 26/03/2018.
 */

public class ClsMessage implements Serializable {


    private String sUsuario;
    private String sMensaje;
    private String sNombreCliente;

    public void SetNombreCliente(String psNombreCliente){
        this.sNombreCliente=psNombreCliente;

    }

    public String GetNombreCliente(){
        return  sNombreCliente;
    }



    public void SetUsuario(String psUsurario){
        this.sUsuario=psUsurario;

    }

    public String GetUsuario(){
        return  sUsuario;
    }


    public void SetMensaje(String psMensaje){
        this.sMensaje=psMensaje;

    }

    public String GetMensaje(){
        return  sMensaje;
    }

}
