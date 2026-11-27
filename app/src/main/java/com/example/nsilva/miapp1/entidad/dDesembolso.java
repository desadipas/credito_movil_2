package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class dDesembolso implements Serializable {

    @SerializedName("psCodage")
    public String psCodage;

    @SerializedName("psCodcred")
    public String psCodcred;

    @SerializedName("psCodUsu")
    public String psCodUsu;

}
