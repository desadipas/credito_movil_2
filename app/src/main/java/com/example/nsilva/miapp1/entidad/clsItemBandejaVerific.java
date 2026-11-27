package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class clsItemBandejaVerific implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("nVerifDom")
    public int nVerifDom;

    @SerializedName("nVerifNeg")
    public int nVerifNeg;

    @SerializedName("nResultado")
    public int nResultado;

    @SerializedName("ccodusu")
    public String ccodusu;

    @SerializedName("dFecha")
    public Date dFecha;

    @SerializedName("nCodCred")
    public int nCodCred;


}
