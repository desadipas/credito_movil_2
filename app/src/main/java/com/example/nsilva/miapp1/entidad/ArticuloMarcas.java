package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class ArticuloMarcas implements Serializable {
    @SerializedName("nCodMarca")
    public long nCodMarca;
    @SerializedName("cNomMarca")
    public String cNomMarca;
    @SerializedName("nTipoGar")
    public int nTipoGar;
    @SerializedName("bEliminado")
    public boolean bEliminado;
    @SerializedName("nIdFamilia")
    public long  nIdFamilia;


}
