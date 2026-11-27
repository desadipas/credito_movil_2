package com.example.nsilva.miapp1;

import com.example.nsilva.miapp1.entidad.clsAprobacionNueva;
import com.example.nsilva.miapp1.entidad.clsDesembolsoNuevo;
import com.example.nsilva.miapp1.entidad.clsMotivoNoPago;
import com.example.nsilva.miapp1.entidad.clsPagoLoteItem;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.clsVerificacionReferencia;
import com.example.nsilva.miapp1.entidad.dDesembolso;
import com.example.nsilva.miapp1.entidad.dProspeccionEmp;
import com.example.nsilva.miapp1.entidad.dSolPyme;
import com.example.nsilva.miapp1.entidad.dTransacPago;
import com.example.nsilva.miapp1.entidad.dVerificacion;
import com.example.nsilva.miapp1.model.response.ResponseHistorial;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class inNegocio2 implements Serializable {

    @SerializedName("sToken")
    public String sToken;

    @SerializedName("nSolicitud")
    public int nSolicitud;

    @SerializedName("nCodCatalogo")
    public int nCodCatalogo;

    @SerializedName("cDocPersona")
    public String cDocPersona;

    public ArrayList<SistFormularios> ValoresPantalla;

    public SistFormularios DatosPantalla;

    @SerializedName("nCodAge")
    public int nCodAge;

    @SerializedName("sCodUsu")
    public String sCodUsu;

    @SerializedName("nIdGrupo")
    public int nIdGrupo ;

    @SerializedName("oGrupoComunal")
    public clsGrupoComunal oGrupoComunal;

    @SerializedName("oSocio")
    public  clsGrupoComunalSocio oSocio;

    @SerializedName("cDoc")
    public  String cDoc;

    @SerializedName("nLatitud")
    public  Double nLatitud;

    @SerializedName("nLongitud")
    public  Double nLongitud;


    @SerializedName("nCodcred")
    public int nCodcred;

    @SerializedName("TranPago")
    public dTransacPago TranPago;

    @SerializedName("oSolicitudPyme")
    public dSolPyme oSolicitudPyme;


}
