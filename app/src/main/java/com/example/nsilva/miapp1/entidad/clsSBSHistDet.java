package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsSBSHistDet implements Serializable {

    @SerializedName("nombre")
    public String nombre;

    @SerializedName("nDeuda")
    public Double nDeuda;

    @SerializedName("clasificacion")
    public String clasificacion;


}
