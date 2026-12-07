package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.Date;

import androidx.room.ColumnInfo;

public class dPersona  implements Serializable {

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("dFechaNac")
    public Date dFechaNac;

    @SerializedName("cApellidos")
    public String cApellidos;

    @SerializedName("cApeMaterno")
    public String cApeMaterno;

    @SerializedName("cApeCasado")
    public String cApeCasado;

    @SerializedName("cNombres")
    public String cNombres;

    @SerializedName("nCodEstadoCiv")
    public int nCodEstadoCiv;

    @SerializedName("cDocConyuge")
    public String cDocConyuge;

    @SerializedName("cCodGenero")
    public String cCodGenero;

    @SerializedName("cMovil1")
    public String cMovil1;

    @SerializedName("cMovil2")
    public String cMovil2;


    @SerializedName("cTelefFijo")
    public String cTelefFijo;

    @SerializedName("cDirecDom")
    public String cDirecDom;

    @SerializedName("cDistritoDom")
    public String cDistritoDom;

    @SerializedName("cZonaDom")
    public String cZonaDom;

    @SerializedName("cRefDirDom")
    public String cRefDirDom;

    @SerializedName("nNumDep")
    public int nNumDep;

    @SerializedName("cNomBanco")
    public String cNomBanco;

    @SerializedName("cNroCtaAho")
    public String cNroCtaAho;
    @SerializedName("cNroCtaAhoCCI")
    public String cNroCtaAhoCCI;
    @SerializedName("ncodBanco")
    public int ncodBanco;

    @SerializedName("nSaldoCap")
    public Double nSaldoCap;

    @SerializedName("nCodCred")
    public long nCodCred;

    @SerializedName("nMontoMaximo")
    public Double nMontoMaximo=0.0;

    @SerializedName("nPlazoMaximo")
    public int nPlazoMaximo=0;

    @SerializedName("cCategoria")
    public String cCategoria="N";

    @ColumnInfo(name = "nTipoDoc")
    public int nTipoDoc=3;

    @ColumnInfo(name = "nTipoDocConyuge")
    public int nTipoDocConyuge=3;

    @SerializedName("cApePaterno")
    public String cApePaterno;


}
