package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class vListaClientesPorVerificarFotos  implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("nCodEval")
    public int nCodEval;

    @SerializedName("nFoto")
    public String nFoto;

    // Ruta del archivo temporal donde se volcó nFoto durante la sincronización
    // (ver FotoVerificacionAdapter). No viene del API.
    public transient String cRutaTemp;

}
