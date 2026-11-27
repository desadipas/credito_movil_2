package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class clsUsuariosEquipo implements Serializable {

    @SerializedName("cCodUsu")
    public String cCodUsu;

    @SerializedName("cRol")
    public String cRol;

}
