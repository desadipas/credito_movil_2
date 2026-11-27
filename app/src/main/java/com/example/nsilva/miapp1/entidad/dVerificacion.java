package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class dVerificacion implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("nCodCred")
    public long nCodCred;

    @SerializedName( "nLatDom")
    public Double nLatDom;

    @SerializedName("nLonDom")
    public Double nLonDom;

    @SerializedName("cReferencia1")
    public String cReferencia1;

    @SerializedName( "cReferencia2")
    public String cReferencia2;

    @SerializedName("cReferencia3")
    public String cReferencia3;

    @SerializedName("cComentario")
    public String cComentario;

    @SerializedName("dFechaReg")
    public Date dFechaReg;

    @SerializedName("cUser")
    public String cUser;

    @SerializedName("oImagenes")
    public ArrayList<dVerificacionimagenes> oImagenes;

}
