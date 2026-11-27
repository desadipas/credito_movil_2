package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsMotivoNoPago implements Serializable {

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("nCodCred")
    public long nCodCred;

    @SerializedName("nMotivo")
    public int nMotivo;

    @SerializedName("cUser")
    public String cUser;

    @SerializedName("nLatitud")
    public Double nLatitud;

    @SerializedName("nLongitud")
    public Double nLongitud;

    @SerializedName("sComentario")
    public String sComentario;


}
