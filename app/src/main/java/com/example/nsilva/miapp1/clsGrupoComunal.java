package com.example.nsilva.miapp1;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class clsGrupoComunal implements Serializable {

    @SerializedName("nIdGrupo")
    public int nIdGrupo;
    @SerializedName("cNombre")
    public String cNombre;
    @SerializedName("sNomAge")
    public String sNomAge;
    @SerializedName("sCodUsuCob")
    public String sCodUsuCob;
    @SerializedName("cLugarProxReunion")
    public String cLugarProxReunion;
    @SerializedName("dFechaReunion")
    public Date dFechaReunion;
    @SerializedName("nNumSocios")
    public int nNumSocios;
    @SerializedName("cNomEstado")
    public String cNomEstado;
    @SerializedName("nCodEstado")
    public int nCodEstado;
    @SerializedName("nNumCiclo")
    public int nNumCiclo;
    @SerializedName("cDNISocio")
    public String cDNISocio;
    @SerializedName("ListaSocios")
    public ArrayList<clsGrupoComunalSocio> ListaSocios;
    @SerializedName("nDiasAtraso")
    public int nDiasAtraso;
    @SerializedName("dFecVenc")
    public Date dFecVenc;
    @SerializedName("nNumCuotas")
    public int nNumCuotas;
    @SerializedName("ListaCargosSocios")
    public ArrayList<CatalogoCodigos> ListaCargosSocios;
    @SerializedName("nFormaPago")
    public int nFormaPago;


}
