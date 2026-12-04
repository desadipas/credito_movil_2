package com.example.nsilva.miapp1.entidad;

import com.example.nsilva.miapp1.dFotosNegocio;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class dSolPyme implements Serializable {


    @SerializedName("cDoc")
    public String cDoc;
    @SerializedName("cNombres")
    public String cNombres;
    @SerializedName("cApellidos")
    public  String  cApellidos;
    @SerializedName("cApeMaterno")
    public  String  cApeMaterno;
    @SerializedName("cApeCasado")
    public  String  cApeCasado;
    @SerializedName("dFechaNac")
    public String dFechaNac;
    @SerializedName("cGenero")
    public String cGenero;
    @SerializedName("cDireccionDom")
    public String cDireccionDom;
    @SerializedName("cReferenciaDom")
    public String cReferenciaDom;
    @SerializedName("cCodZonaDom")
    public String cCodZonaDom;
    @SerializedName("cMovil1")
    public String cMovil1;
    @SerializedName("cDocConyuge")
    public String cDocConyuge;
    @SerializedName("cTelFijo")
    public String cTelFijo;
    @SerializedName("sEstadoCiv")
    public String sEstadoCiv;

    @SerializedName("cNivelEducac")
    public String cNivelEducac;

    @SerializedName("cTipoVivienda")
    public String cTipoVivienda;

    @SerializedName("cTiempoResidencia")
    public String cTiempoResidencia;

    @SerializedName("cExperienActiv")
    public String cExperienActiv;

    @SerializedName("sNumDep")
    public String sNumDep;
    @SerializedName("psNomBanco")
    public String psNomBanco;
    @SerializedName("psNroCuenta")
    public String psNroCuenta;

    @SerializedName("psNroCuentaCCI")
    public String psNroCuentaCCI;
    @SerializedName("nCodBanco")
    public int nCodBanco;

    @SerializedName("psTipoTarifario")
    public String psTipoTarifario;
    @SerializedName("psProd")
    public String psProd;
    @SerializedName("nActualizado")
    public int nActualizado;

    @SerializedName("nExcepcion")
    public int nExcepcion;

    @SerializedName("cComentarioExcepcion")
    public String cComentarioExcepcion;
    public int nTipoDoc;// mdipas
    public int nTipoDocConyuge;


    //*************************************************
    //        'Datos de Evaluacion
    // '*************************************************
    @SerializedName("nCodEval")
    public int nCodEval;
    @SerializedName("psNuevo")
    public String psNuevo;
    @SerializedName("cRazonSocial")
    public String cRazonSocial;
    @SerializedName("cDirecNeg")
    public String cDirecNeg;
    @SerializedName("cCodZonaNeg")
    public String cCodZonaNeg;
    @SerializedName("cCodActEcon")
    public String cCodActEcon;
    @SerializedName("dFechaIniNeg")
    public String dFechaIniNeg;
    @SerializedName("nNumTrab")
    public String nNumTrab;
    @SerializedName("nGastosFam")
    public String nGastosFam;
    @SerializedName("nGastosMen")
    public String nGastosMen;
    @SerializedName("cReferNeg")
    public String cReferNeg;
    @SerializedName("cUser")
    public String cUser;
    @SerializedName("cLatitud")
    public String cLatitud;
    @SerializedName("cLong")
    public String cLong;
    @SerializedName("cLatDomi")
    public String cLatDomi;
    @SerializedName("cLongDomi")
    public String cLongDomi;
    @SerializedName("oImagenes")
    public ArrayList<dFotosNegocio> oImagenes;
    @SerializedName("nActualizadoNeg")
    public int nActualizadoNeg;

    @SerializedName("nVentadialv")
    public Double nVentadialv;
    @SerializedName("nVentadiasd")
    public Double nVentadiasd;
    @SerializedName("nComprasSemanal")
    public Double nComprasSemanal;
    @SerializedName("nCajaEfectivo")
    public Double nCajaEfectivo;
    @SerializedName("nGastoAlquiler")
    public Double nGastoAlquiler;
    @SerializedName("nGastoFinanciero")
    public Double nGastoFinanciero;
    @SerializedName("nGastoPrestamistas")
    public Double nGastoPrestamistas;
    @SerializedName("nMontoInventario")
    public Double nMontoInventario;
    // mdipas 2024
    @SerializedName("cComentarios")
    public String cComentariosEvaluacion;
    @SerializedName("nGastoFamAlquiler")
    public Double nGastoFamAlquiler;
    @SerializedName("nGastoFamTransporte")
    public Double nGastoFamTransporte;
    @SerializedName("nGastoFamAlimentacion")
    public Double nGasFamAlimentac;
    @SerializedName("nNumHijos")
    public int nNumHijos;
    @SerializedName("nOtrosCostOpe")
    public Double nOtrosCostOpe;
    @SerializedName("nMontoServiciosCostOpe")
    public Double nMontoServiciosCostOpe;
    @SerializedName("nMaquinYEquipos")
    public Double nMaquinYEquipos;
    @SerializedName("nMontoDBueno")
    public Double nMontoDBueno;
    @SerializedName("nNroDBuenoSeman")
    public int nNroDBuenoSeman;
    @SerializedName("nMontoDiaNormal")
    public Double nMontoDiaNormal;
    @SerializedName("nGastoFamServicios")
    public Double nGastoFamServicios;
    @SerializedName("nOtrosIngresos")
    public Double nOtrosIngresos;
    @SerializedName("cComentariosOtrosIngresos")
    public String cComentariosOtrosIngresos;

    @SerializedName("nTrabajaConInformales")
    public int nTrabajaConInformales;
    @SerializedName("nNroInformales")
    public int nNroInformales;
    @SerializedName("nMontoInformales")
    public Double nMontoInformales;

    //DATOS SOLICITUD DE CREDITO
    @SerializedName("nIDSolicitud")
    public long nIDSolicitud;
    public int nIDGrupo;
    public int nCodCagrgoGrupo;
    public int nCodDestinoCredito; // mdipas 2024

    @SerializedName("nPrestamo")
    public String nPrestamo;
    @SerializedName("nNumCuotas")
    public String nNumCuotas;
    @SerializedName("cCodUsuAna")
    public String cCodUsuAna;
    @SerializedName("nMontoCuota")
    public String nMontoCuota;
    @SerializedName("pnTipoPlazo")
    public String pnTipoPlazo;
    @SerializedName("psFechaPago")
    public String psFechaPago;
    @SerializedName("nAmpliado")
    public int nAmpliado;
    @SerializedName("cUserSolicitud")
    public String cUserSolicitud;
    @SerializedName("nCampCuotasSinInt")
    public int nCampCuotasSinInt;




    //******************************************
    //Datos de Evaluacion de Consumo
    //***********************************************
    @SerializedName("cNomBanco")
    public String cNomBanco;
    @SerializedName("cCtaBanco")
    public String cCtaBanco;
    @SerializedName("cNomConyuge")
    public String cNomConyuge;
    @SerializedName("cIndepDep")
    public String cIndepDep;
    @SerializedName("cNomEmpresa")
    public String cNomEmpresa;
    @SerializedName("cTelefEmpresa")
    public String cTelefEmpresa;
    @SerializedName("cDirecEmpresa")
    public String cDirecEmpresa;
    @SerializedName("cCargo")
    public String cCargo;
    @SerializedName("nSueldoBruto")
    public String nSueldoBruto;
    @SerializedName("bDesemnBanco")
    public int bDesemnBanco;

    @SerializedName("dFechaIngresoEmpresa")
    public String dFechaIngresoEmpresa;


    //TASACIONES
    @SerializedName("oTasacion")
    public ArrayList<dTasacion> oTasacion;

    // mdipas diciembre
    @SerializedName("nGasFamOtros")
    public Double nGasFamOtros;
    @SerializedName("nCosOpeTransp")
    public Double nCosOpeTransp;

    @SerializedName("nUtilidadBrutaTotal")
    public Double nUtilidadBrutaTotal;
    @SerializedName("nGastosNegocio")
    public Double nGastosNegocio ;
    @SerializedName("nGastosTotalFam")
    public Double nGastosTotalFam ;
    @SerializedName( "nDeudasFinancieras")
    public Double nDeudasFinancieras ;
    @SerializedName( "nUtilidadNetaTotal")
    public Double nUtilidadNetaTotal ;
    @SerializedName( "nEndeudamientoMax")
    public Double nEndeudamientoMax ;
    @SerializedName( "nAsumeCuotaDiaria")
    public Double nAsumeCuotaDiaria ;
    @SerializedName( "nAsumeSemanal")
    public Double nAsumeSemanal ;
    @SerializedName( "nAsumeCatorcenal")
    public Double nAsumeCatorcenal ;
    @SerializedName("nAsumeMensual")
    public Double nAsumeMensual ;

    // Lista de rubros de negocio
    @SerializedName("oNegociosRubros")
    public ArrayList<Rubro> oNegociosRubros;
    // lLista de deudas de entidades
    @SerializedName("oDeudasEntidades")
    public ArrayList<dEntidad> oDeudasEntidades;


}
