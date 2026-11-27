package com.example.nsilva.miapp1;

import java.io.Serializable;

/**
 * Created by nsilva on 25/05/2018.
 */

public class clsAprobacion implements Serializable {

    private String sCredito;
    private String sDoc;
    private String sCliente;
    private String sPrestamo;
    private String sEstado;
    private String sAsesor;
    private String sFecReg;
    private String sCodCred;
    private String sCodAge;

    public void SetCodAge(String psCodAge){
        this.sCodAge=psCodAge;
    }

    public String GetCodAge(){
        return  sCodAge;
    }

    public void SetCodCred(String psCodCred){
        this.sCodCred=psCodCred;
    }

    public String GetCodCred(){
        return  sCodCred;
    }

    public void SetFecReg(String psFecReg){
        this.sFecReg=psFecReg;
    }

    public String GetFecReg(){
        return  sFecReg;
    }

    public void SetAsesor(String psAsesor){
        this.sAsesor=psAsesor;
    }

    public String GetAsesor(){
        return  sAsesor;
    }

    public void SetEstado(String psEstado){
        this.sEstado=psEstado;
    }

    public String GetEstado(){
        return  sEstado;
    }

    public void SetPrestamo(String psPrestamo){
        this.sPrestamo=psPrestamo;
    }

    public String GetPrestamo(){
        return  sPrestamo;
    }

    public void SetCliente(String psCliente){
        this.sCliente=psCliente;
    }

    public String GetCliente(){
        return  sCliente;
    }

    public void SetDoc(String psDoc){
        this.sDoc=psDoc;
    }

    public String GetDoc(){
        return  sDoc;
    }


    public void SetCredito(String psCredito){
        this.sCredito=psCredito;
    }

    public String GetCredito(){
        return  sCredito;
    }


}
