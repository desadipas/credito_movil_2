package com.example.nsilva.miapp1;

import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.entidad.clsAprobacionNueva;
import com.example.nsilva.miapp1.entidad.clsDesembolsoNuevo;
import com.example.nsilva.miapp1.entidad.clsMotivoNoPago;
import com.example.nsilva.miapp1.entidad.clsPagoLoteItem;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.clsVerificacionReferencia;
import com.example.nsilva.miapp1.entidad.dDesembolso;
import com.example.nsilva.miapp1.entidad.dProspeccionEmp;
import com.example.nsilva.miapp1.entidad.dSolPyme;
import com.example.nsilva.miapp1.entidad.dTransacPago;
import com.example.nsilva.miapp1.entidad.dVerificacion;
import com.example.nsilva.miapp1.model.response.ResponseHistorial;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class inNegocio {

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

    @SerializedName("oVerificacion")
    public dVerificacion oVerificacion;

    @SerializedName("oDesembolso")
    public dDesembolso oDesembolso;

    @SerializedName("oProspeccionEmp")
    public dProspeccionEmp oProspeccionEmp;

    @SerializedName("AsignaAsesor")
    public dAsignaAsesor AsignaAsesor;

    @SerializedName("oVoucher")
    public clsvoucher oVoucher;

    public ArrayList<dAbonoDesemb> ListaAbonos;

    public Double nPrestamo;
    public int nCuotas;

    public int nProd;
    public String cCodCat;

    @SerializedName("oFirmaContrato")
    public clsFirmaContrato oFirmaContrato;

    @SerializedName("oAsistencia")
    public clsAsistencia oAsistencia;

    @SerializedName("oActLinea")
    public clsActLinea oActLinea;

    @SerializedName("nTasa")
    public Double nTasa;

    @SerializedName("oAprobacion")
    public clsAprobacionRegistro oAprobacion;

    @SerializedName("oMotivoNoPago")
    public clsMotivoNoPago oMotivoNoPago;

    @SerializedName("nCodRol")
    public int nCodRol;

    @SerializedName("oVerifCliente")
    public ArrayList<clsVerificacionCliente> oVerifCliente;

    @SerializedName("nCodMotivoNoDesembolso")
    public int nCodMotivoNoDesembolso;

    @SerializedName("oBandejaAprobacion")
    public ArrayList<clsAprobacionNueva> oBandejaAprobacion;

    @SerializedName("oBandejaDesembolsoNuevo")
    public ArrayList<clsDesembolsoNuevo> oBandejaDesembolsoNuevo;

    public String cDireccionDomicilio;
    public String cDireccionNegocio;
    public int nCambiaDireccionDomicilio;
    public int nCambiaDireccionNegocio;
    public int nResetIMEI;
    public int nAnulaCierre;
    public int nCierraOperacionesUsu;
    public String cMovil1;

    @SerializedName("sClave")
    public String sClave;

    @SerializedName("sClaveNueva")
    public String sClaveNueva;

    @SerializedName("oScore")
    public clsScore oScore;

    @SerializedName("oListaPagoLoteCreditos")
    public ArrayList<clsPagoLoteItem> oListaPagoLoteCreditos;

    @SerializedName("oVerifReferencia")
    public ArrayList<clsVerificacionReferencia> oVerifReferencia;

    @SerializedName("oTasacionRegistro")
    public clsTasacionCliente oTasacionRegistro;

    @SerializedName("oDataExperian")
    public ResponseHistorial oDataExperian;

    @SerializedName("nImg")
    public String nImg;

    @SerializedName("nCampSinInt")
    public int nCampSinInt;

    @SerializedName("nOperador")
    public int nOperador;

    @SerializedName("cMovil")
    public String cMovil;

    @SerializedName("sNroTran")
    public String sNroTran;



}
