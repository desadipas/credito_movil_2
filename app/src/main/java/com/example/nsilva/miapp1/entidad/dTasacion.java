package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class dTasacion implements Serializable {

    @SerializedName("nID")
    public long nID;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("nCodFamilia")
    public long nCodFamilia;

    @SerializedName("cNomFamilia")
    public String cNomFamilia;

    @SerializedName("nCodMarca")
    public long nCodMarca;

    @SerializedName("cNomMarca")
    public String cNomMarca;

    @SerializedName( "nCodModelo")
    public long nCodModelo;

    @SerializedName("cNomModelo")
    public String cNomModelo;

    @SerializedName( "nMontoTasado")
    public double nMontoTasado;

    @SerializedName( "dFechareg")
    public Date dFechareg;

    @SerializedName("nEnviado")
    public int nEnviado;

    @SerializedName("cUser")
    public String cUser;

    @SerializedName("oImagenes")
    public ArrayList<dTasacionimagenes> oImagenes;

}
