package com.example.nsilva.miapp1;


import com.example.nsilva.miapp1.database.NegocioRubrosDAO;
import com.example.nsilva.miapp1.entidad.ArticuloFamilia;
import com.example.nsilva.miapp1.entidad.ArticuloMarcas;
import com.example.nsilva.miapp1.entidad.ArticuloModelo;
import com.example.nsilva.miapp1.entidad.ClientesInactivos;
import com.example.nsilva.miapp1.entidad.EvaluacionFotos;
import com.example.nsilva.miapp1.entidad.Rubro;
import com.example.nsilva.miapp1.entidad.TarifarioAgencia;
import com.example.nsilva.miapp1.entidad.TarifarioGrupal;
import com.example.nsilva.miapp1.entidad.TarifarioMicro;
import com.example.nsilva.miapp1.entidad.clsAprobacionNueva;
import com.example.nsilva.miapp1.entidad.clsAsigAbonAsesorGrupal;
import com.example.nsilva.miapp1.entidad.clsBono;
import com.example.nsilva.miapp1.entidad.clsBonoXColocacion;
import com.example.nsilva.miapp1.entidad.clsClientePorProducto;
import com.example.nsilva.miapp1.entidad.clsDatosBonoSupvervisor;
import com.example.nsilva.miapp1.entidad.clsDesembolsoItem;
import com.example.nsilva.miapp1.entidad.clsDesembolsoNuevo;
import com.example.nsilva.miapp1.entidad.clsDesembolsos;
import com.example.nsilva.miapp1.entidad.clsEvalNegocio;
import com.example.nsilva.miapp1.entidad.clsExperian;
import com.example.nsilva.miapp1.entidad.clsItemAmpliacion;
import com.example.nsilva.miapp1.entidad.clsPagogrupalcabecera;
import com.example.nsilva.miapp1.entidad.clsPagogrupalcabeceraDetalle;
import com.example.nsilva.miapp1.entidad.clsPrecalif;
import com.example.nsilva.miapp1.entidad.clsSolicitudVacaciones;
import com.example.nsilva.miapp1.entidad.clsTasaPreferencial;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.clsproyecamortizacion;
import com.example.nsilva.miapp1.entidad.dCatalogocodigos;
import com.example.nsilva.miapp1.entidad.dEntidad;
import com.example.nsilva.miapp1.entidad.dNegocio;
import com.example.nsilva.miapp1.entidad.dPagoCredito;
import com.example.nsilva.miapp1.entidad.dPersona;
import com.example.nsilva.miapp1.entidad.dTransacPago;
import com.example.nsilva.miapp1.entidad.dUsuario;
import com.example.nsilva.miapp1.entidad.dUsuarioroles;
import com.example.nsilva.miapp1.entidad.dZonas;
import com.example.nsilva.miapp1.entidad.clsUsuariosEquipo;
import com.example.nsilva.miapp1.entidad.eNegocioEntidades;
import com.example.nsilva.miapp1.entidad.eNegocioRubros;
import com.example.nsilva.miapp1.entidad.eVarnegocio;
import com.example.nsilva.miapp1.entidad.vListaClientesPorVerificar;
import com.example.nsilva.miapp1.entidad.vListaClientesPorVerificarFotos;
import com.example.nsilva.miapp1.entidad.vListaCreditosPorDesembolsar;
import com.example.nsilva.miapp1.model.response.clsConsultaSolicitudes;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;

public class outNegocio implements Serializable {

    public int nResultado;
    public String sRespuesta;
    public Double nTasaComp;

    public String cDireccionDomicilio;
    public String cDireccionNegocio;

    public String cMovil1;

    public ArrayList<CuadreCajaUsuario> CuadreCajaUsuarios;

    public ArrayList<Agencias> ListaAgencias;

    public ArrayList<clsGrupoComunal> ListaGrupos;

    public clsGrupoComunal oGrupoComunal;

    public clsGrupoComunalSocio oSocio;

    public clsPosicionCliente oRecord;

    public ArrayList<dPagoCredito> ListaPagosCredito;

    public dUsuario oUsuario;

    public ArrayList<dUsuarioroles> oUsuarioroles;

    public ArrayList<dCatalogocodigos> oCatalogocodigos;

    public int nExisteUsuario;

    public ArrayList<EvaluacionFotos> oFotosCredito;

    public dTransacPago TranPago;

    public  ArrayList<dPersona> oPersonas;
    public  ArrayList<dNegocio> oNegocios;


    public ArrayList<dZonas> oZonas;

    public ArrayList<TarifarioAgencia> oTarifarioAgencia;
    public ArrayList<TarifarioMicro> oTarifarioMicro;
    public ArrayList<TarifarioMicro> oTarifarioMicroSemanal;
    public ArrayList<TarifarioMicro> oTarifarioMicroJuniorSemanal;

    public ArrayList<TarifarioGrupal> oTarifarioGrupal;

    public ArrayList<vListaClientesPorVerificar> oListaClientesPorVerificar;

    public ArrayList<vListaClientesPorVerificarFotos> oListaClientesPorVerificarFotos;

    public ArrayList<vListaCreditosPorDesembolsar>  oListaClientesPorDesembolsar;

    public ArrayList<ClientesInactivos>  oListaClientesInactivos;

    public ArrayList<ArticuloFamilia>  oListaArticuloFamilia;
    public ArrayList<ArticuloMarcas>  oListaArticuloMarcas;
    public ArrayList<ArticuloModelo>  oListaArticuloModelo;

    public ArrayList<dAsignaAsesor> ListaCreditosXAsignar;

    public ArrayList<dAbonoDesemb> ListaAbonos;
    public ArrayList<String> ListaDesembolsadoresAbonar;

    public clsResumenCobranza oResumenCobranza;

    public ArrayList<clsBonoXCobranza> oBonosXCobranza;
    public clsfirmacontratodata oFirmaContratoData;

    public clsDatosActLinea oDatosActLinea;

    public ArrayList<clsCreditosAAprobar> oCreditosAAprobar;

    public clsDatosAprobacion oDatosAprobacion;

    public ArrayList<clsCatalogocodigos> oCatalogocodigos_2;

    public ArrayList<String> oFotosVerificacion;
    public ArrayList<clsItemAmpliacion> oAmpliaciones;
    public ArrayList<clsBonoXColocacion> oBonosXColocacion;

    public ArrayList<clsproyecamortizacion> oProyecamortizacion;
    public ArrayList<clsVerificacionCliente> oBandejaVerificacion;


    public ArrayList<String> oFotosEvaluacion;

    public clsEvalNegocio oEvalNegocio;

    public ArrayList<clsDesembolsos> oDesembolsos;
    public clsDesembolsoItem oDesembolsoItem;
    public clsClientePorProducto oClientePorProducto;

    public ArrayList<clsAprobacionNueva> oAprobaciones;
    public ArrayList<clsUsuariosEquipo> oUsuariosEquipo;


    @SerializedName("oBandejaDesembolsoNuevo")
    public ArrayList<clsDesembolsoNuevo> oBandejaDesembolsoNuevo;

    @SerializedName("oDatosBonoSupvervisor")
    public clsDatosBonoSupvervisor oDatosBonoSupvervisor;

    @SerializedName("oPreCalif")
    public clsPrecalif oPreCalif;

    @SerializedName("nPorcComision")
    public Double nPorcComision;

    @SerializedName("nIncreMora")
    public Double nIncreMora;

    @SerializedName("nMoraAnt")
    public Double nMoraAnt;

    @SerializedName("nMorahoy")
    public Double nMorahoy;

    @SerializedName("nSaldoFinMes")
    public Double nSaldoFinMes;

    @SerializedName("nSaldoHoy")
    public Double nSaldoHoy;

    @SerializedName("nSaldoVencidoFinMes")
    public Double nSaldoVencidoFinMes;

    @SerializedName("nSaldoVencidoHoy")
    public Double nSaldoVencidoHoy;

    @SerializedName("cCliente")
    public String cCliente;

    @SerializedName("nCodCred")
    public long nCodCred;

    @SerializedName("oScore")
    public clsScore oScore;

    @SerializedName("oUsuarios")
    public ArrayList<String> oUsuarios;

    @SerializedName("nDisponible")
    public Double nDisponible;

    @SerializedName("oProductos")
    public ArrayList<clsProductos> oProductos;

    @SerializedName("oPagoGrupalCabecera")
    public ArrayList<clsPagogrupalcabecera> oPagoGrupalCabecera;

    @SerializedName("oPagoGrupalCabeceraDetalle")
    public ArrayList<clsPagogrupalcabeceraDetalle> oPagoGrupalCabeceraDetalle;

    @SerializedName("oConsultaSolicitudes")
    public ArrayList<clsConsultaSolicitudes> oConsultaSolicitudes;

    @SerializedName("oRespuestasTasacion")
    public ArrayList<clsTasacionCliente> oRespuesTasacionClientes;

    @SerializedName("oConsultaBonos")
    public ArrayList<clsBono> oConsultaBonos;

    @SerializedName("oTasaPreferencial")
    public ArrayList<clsTasaPreferencial> oTasaPreferencial;

    @SerializedName("oAsigAbonAsesorGrupal")
    public ArrayList<clsAsigAbonAsesorGrupal> oAsigAbonAsesorGrupal;

    @SerializedName("oVarnegocio")
    public ArrayList<eVarnegocio> oListaVarnegocio;

    @SerializedName("oSolicitudesVacaciones")
    public ArrayList<clsSolicitudVacaciones> oListaSolicitudesVac;

    // Lista de rubros de negocio
    @SerializedName("oNegociosRubros")
    public ArrayList<Rubro> oNegociosRubros;
    // lLista de deudas de entidades
    @SerializedName("oDeudasEntidades")
    public ArrayList<dEntidad> oDeudasEntidades;

    @SerializedName("oCredKeynua")
    public ArrayList<clsCredKeynua> oCredKeynua;

    public ArrayList<clsCanceladosHoy> oBandejaCancelados;

    public ArrayList<clsExperian> oBandejaExperian;
}



