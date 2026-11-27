package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

public class dTasacionimagenes implements Serializable {

    @SerializedName("nIDtasacion")
    public long nIDtasacion;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cCodTipo")
    public String cCodTipo;

    @SerializedName("nImagen")
    public String nImagen;

    @SerializedName("nEnviado")
    public int nEnviado;

    @SerializedName("dFechareg")
    public Date dFechareg;


}
