package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsVerificacionClienteImagenes implements Serializable {

    @SerializedName("nID")
    public int nID;

    @SerializedName("nCodEval")
    public int nCodCred;

    @SerializedName("cTipo")
    public String cTipo;

    @SerializedName("iImagen")
    public String iImagen;


}
