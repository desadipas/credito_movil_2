package com.example.nsilva.miapp1;

import java.io.Serializable;

/**
 * Created by nsilva on 17/12/2017.
 */

public class Verificacion implements Serializable {

    private String sPrestamo;
    private String sDNI;
    private String sCliente;
    private String sVendedor;
    private String sVerificado;

    public void SetVerificado(String psVerificado){
        this.sVerificado=psVerificado;
    }

    public String GetVerificado(){
        return sVerificado;
    }

    public void SetVendedor(String psVendedor){
        this.sVendedor=psVendedor;
    }

    public String GetVendedor(){
        return sVendedor;
    }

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

    public void SetPrestamo(String psPrestamo){
        this.sPrestamo=psPrestamo;
    }

    public String GetPrestamo(){
        return sPrestamo;
    }


}
