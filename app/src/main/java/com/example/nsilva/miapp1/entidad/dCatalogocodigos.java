package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dCatalogocodigos implements Serializable {
    @SerializedName("nCodigo")
    public int nCodigo;
    @SerializedName("cDescripcion")
    public String cDescripcion;
    @SerializedName("cValor")
    public String cValor;


}
