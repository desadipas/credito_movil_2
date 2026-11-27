package com.example.nsilva.miapp1;

import java.io.Serializable;
import java.util.Date;

public class Transac implements Serializable {

    public int nNroTrans;
    public Date dFecha;
    public int nCodAge;
    public int nCodOpe;
    public int nConcepto;
    public double nMonto;
    public int nMoneda;
    public boolean bExtornado;
    public String cUser;
    public String cComentario;
    public String cNroOperBanco;
    public String iVoucher;
    public boolean bConfirmaDeposito;


}
