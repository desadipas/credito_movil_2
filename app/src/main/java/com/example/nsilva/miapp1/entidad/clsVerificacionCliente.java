package com.example.nsilva.miapp1.entidad;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

import androidx.room.ColumnInfo;

public class clsVerificacionCliente implements Serializable {

    @SerializedName("nCodCred")
    public int nCodCred;

    @SerializedName("cDoc")
    public String cDoc;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("cRazonSocial")
    public String cRazonSocial;

    @SerializedName("cDirecNeg")
    public String cDirecNeg;

    @SerializedName("cReferenciaNeg")
    public String cReferenciaNeg;

    @SerializedName("nLatNeg")
    public Double nLatNeg;

    @SerializedName("nLongNeg")
    public Double nLongNeg;

    @SerializedName("cCodActEcon")
    public String cCodActEcon;

    @SerializedName("cUserSolic")
    public String cUserSolic;

    @SerializedName("nPrestampo")
    public Double nPrestampo;

    @SerializedName("nNumCuotas")
    public int nNumCuotas;

    @SerializedName("nMontoCuota")
    public Double nMontoCuota;

    @SerializedName("nResultado")
    public int nResultado;

    @SerializedName("nEstado")
    public int nEstado;

    @SerializedName("dFechaAsignacion")
    public Date dFechaAsignacion;

    @SerializedName("dHoraReintento")
    public long nHoraReintento;

    @SerializedName("cComentarioSustento")
    public String cComentarioSustento;

    @SerializedName("nVerifDom")
    public int nVerifDom;

    @SerializedName("nVerifNeg")
    public int nVerifNeg;

    @SerializedName("nCodEval")
    public int nCodEval;

    @SerializedName("cDirecDom")
    public String cDirecDom;

    @SerializedName("cMovil")
    public String cMovil;

    @SerializedName("cReferenciaDom")
    public String cReferenciaDom;

    @SerializedName("nLatDom")
    public Double nLatDom;

    @SerializedName("nLongDom")
    public Double nLongDom;

    @SerializedName("oImagenes")
    public ArrayList<clsVerificacionClienteImagenes> oImagenes;

    @SerializedName("oRecord")
    public ArrayList<clsRecordNuevo> oRecord;

    @SerializedName("oSBS")
    public ArrayList<clsSBSHist> oSBS;

    @SerializedName("oSBSDetalle")
    public ArrayList<clsSBSHistDet> oSBSDetalle;

    @SerializedName("nDistancia")
    public Double nDistancia=0.0;
    // mdipas 2024
    @SerializedName("nVerifCuali")
    public int nVerifCuali;
    @SerializedName("nVerifRefe")
    public int nVerifRefe;
    @SerializedName("nCumpleConAntNeg")
    public int nCumpleConAntNeg=0;
    @SerializedName("nEsPropietario")
    public int nEsPropietario=0;
    @SerializedName("nPoseeEmpleados")
    public int nPoseeEmpleados=0;
    @SerializedName("nNroEmpleados")
    public int nNroEmpleados=0;
    @SerializedName("nTieneRotuloVisible")
    public int nTieneRotuloVisible=0;
    @SerializedName("nNegoCuentaInfra")
    public int nNegoCuentaInfra=0;
    @SerializedName("nCuentaPermiOpe")
    public int nCuentaPermiOpe=0;
    @SerializedName("nObservaAfluCli")
    public int nObservaAfluCli=0;
    @SerializedName("nUbicaFacilAcceso")
    public int nUbicaFacilAcceso=0;
    @SerializedName("nTieneBuenaRefeZona")
    public int nTieneBuenaRefeZona=0;
    @SerializedName("nTieneProspBuenaActi")
    public int nTieneProspBuenaActi=0;
    @SerializedName("nTieneHoraAtencion")
    public int nTieneHoraAtencion=0;
    @SerializedName("cHoraInicio")
    public String cHoraInicio="";
    @SerializedName("cHoraFinal")
    public String cHoraFinal="";
    @SerializedName("nAquilaCasa")
    public int nAquilaCasa=0;
    @SerializedName("nTiempoAquila")
    public int nTiempoAquila=0;
    @SerializedName("nTieneDependientes")
    public int nTieneDependientes=0;
    @SerializedName("nNroDependientes")
    public int nNroDependientes;
    @SerializedName("nNivelDelincuencia")
    public int nNivelDelincuencia;
    @ColumnInfo(name ="cComentarioCPD")
    public String cComentarioCPD="";
    @ColumnInfo(name ="cNombreGrupo")
    public String cNombreGrupo="";

    @SerializedName("oReferencias")
    public ArrayList<clsVerificacionReferencia> oReferencias;

}
