package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class EvaluacionFotos implements Serializable {

    @SerializedName("nCodEval")
    public int nCodEval;

    @SerializedName("nCodFoto")
    public int nCodFoto;

    @SerializedName("nFoto")
    public String nFoto;

    @SerializedName("bNoVisible")
    public boolean bNoVisible;


}
