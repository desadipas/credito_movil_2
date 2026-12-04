package com.example.nsilva.miapp1.service;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.dFotosNegocio;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.Rubro;
import com.example.nsilva.miapp1.entidad.dEntidad;
import com.example.nsilva.miapp1.entidad.dSolPyme;
import com.example.nsilva.miapp1.entidad.dTasacion;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.eNegocioEntidades;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.eNegocioRubros;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Envío en línea de Persona (nSolicitud 145) y Evaluación de Negocio (nSolicitud 146).
 * Los datos se leen de Room (deben estar grabados antes de llamar).
 * La validación de negocio (p. ej. que la persona exista) la hace el backend:
 * nResultado = 0 con el mensaje en sRespuesta.
 */
public class EnvioPersonaNegocio {

    public static final int SOL_PERSONA = 145;
    public static final int SOL_NEGOCIO = 146;

    public static final int ENVIADO = 1;
    public static final int RECHAZADO = 0;
    public static final int SIN_SENAL = -1;

    public interface Resultado {
        void fin(int estado, String mensaje);
    }

    public static boolean hayConexion(Context ctx) {
        try {
            ConnectivityManager cm = (ConnectivityManager) ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm == null) return false;
            NetworkInfo ni = cm.getActiveNetworkInfo();
            return ni != null && ni.isConnected();
        } catch (Exception e) {
            return false;
        }
    }

    /** Bloque "Persona" (mismo armado que solcredpyme.EnviaSolisitudOnline). */
    public static dSolPyme armaPersona(AppDatabas db, String cDoc, ClaseGlobal G) {
        dSolPyme T = new dSolPyme();
        List<ePersona> P = db.GetPersonaDAO().ListaPersona(cDoc);
        SimpleDateFormat F = new SimpleDateFormat("dd/MM/yyyy");

        T.cDoc = cDoc;
        T.cUser = G.sUser;
        T.cUserSolicitud = G.sUser;
        T.nIDSolicitud = -1;
        T.nCodEval = 0;
        T.psNuevo = "1";

        if (P.size() > 0) {
            ePersona p = P.get(0);
            T.cNombres = p.cNombres;
            T.cApellidos = p.cApellidos;
            T.cApeMaterno = p.cApeMaterno == null ? "" : p.cApeMaterno;
            T.cApeCasado = p.cApeCasado == null ? "" : p.cApeCasado;
            T.dFechaNac = p.dFechaNac == null ? "" : F.format(p.dFechaNac);
            T.cGenero = p.cCodGenero;
            T.cDireccionDom = p.cDirecDom;
            T.cReferenciaDom = p.cRefDirDom;
            T.cCodZonaDom = p.cZonaDom;
            T.cMovil1 = p.cMovil1;
            T.cDocConyuge = p.cDocConyuge;
            T.cTelFijo = p.cTelefFijo;
            T.sEstadoCiv = String.valueOf(p.nCodEstadoCiv).trim();
            T.cNivelEducac = String.valueOf(p.cNivelEducac).trim();
            T.cTipoVivienda = String.valueOf(p.cTipoVivienda).trim();
            T.cTiempoResidencia = String.valueOf(p.cTiempoResidencia).trim();
            T.cExperienActiv = String.valueOf(p.cExperienActiv).trim();
            T.nTipoDoc = p.nTipoDoc;
            T.nTipoDocConyuge = p.nTipoDocConyuge;
            T.sNumDep = String.valueOf(p.nNumDep);
            T.psNomBanco = "";
            T.psNroCuenta = p.cNroCtaAho;
            T.nCodBanco = p.nCodBanco;
            T.psNroCuentaCCI = p.cNroCtaCCI == null ? "" : p.cNroCtaCCI;
            T.psTipoTarifario = p.sTipoTarifario;
            T.psProd = p.sProd;
            T.nActualizado = p.nActualizado;
        }

        T.nActualizadoNeg = 0;
        T.oImagenes = new ArrayList<>();
        T.oNegociosRubros = new ArrayList<>();
        T.oDeudasEntidades = new ArrayList<>();
        T.oTasacion = new ArrayList<>();
        dTasacion tas = new dTasacion();
        tas.nCodFamilia = 0;
        T.oTasacion.add(tas);
        return T;
    }

    /** Bloque "Negocio" (mismo armado que solcredpyme.EnviaSolisitudOnline). */
    public static void llenaNegocio(dSolPyme T, AppDatabas db, String cDoc, ClaseGlobal G) {
        List<eNegocio> E = db.GetNegocioDAO().ListaNegocio(cDoc);
        List<eNegocioImagenes> EI = db.GetNegocioimagenDAO().ListaNegocioImagenes(cDoc);
        List<eNegocioRubros> ER = db.GetNegociosRubrosDAO().ListaNegocioRubro(cDoc);
        List<eNegocioEntidades> EE = db.GetNegociosEntidadesDAO().ListaNegocioEntidad(cDoc);
        SimpleDateFormat F = new SimpleDateFormat("dd/MM/yyyy");

        if (E.size() > 0) {
            eNegocio e = E.get(0);
            T.nCodEval = 0;
            T.cRazonSocial = e.cRazonSocial;
            T.cDirecNeg = e.cDirecNeg;
            T.cCodZonaNeg = e.cCodZona;
            T.cCodActEcon = e.cCodActEcon;
            T.dFechaIniNeg = e.dFechaIniNeg == null ? "" : F.format(e.dFechaIniNeg);
            T.nNumTrab = String.valueOf(e.nNumTrab);
            T.nGastosFam = String.valueOf(e.nGastosMensFam);
            T.nGastosMen = String.valueOf(e.nMontoVentasDiarias);
            T.cReferNeg = e.cRefDirecNeg;
            T.cUser = G.sUser;
            T.cLatitud = String.valueOf(e.nLatitud);
            T.cLong = String.valueOf(e.nLongitud);
            T.cLatDomi = String.valueOf(e.nLatitudDomi);
            T.cLongDomi = String.valueOf(e.nLongitudDomi);
            T.nActualizadoNeg = e.nActualizado;

            T.nVentadialv = e.nVentadialv;
            T.nVentadiasd = e.nVentadiasd;
            T.nComprasSemanal = e.nComprasSemanal;
            T.nCajaEfectivo = e.nCajaEfectivo;
            T.nMontoInventario = e.nMontoInventario;
            T.nGastoAlquiler = e.nGastoAlquiler;
            T.nGastoFinanciero = e.nGastoFinanciero;
            T.nGastoPrestamistas = e.nGastoPrestamistas;
            T.cComentariosEvaluacion = e.cComentarios;
            T.nGastoFamTransporte = e.nGasFamTransporte;
            T.nGasFamAlimentac = e.nGasFamAlimentac;
            T.nNumHijos = e.nNumHijos;
            T.nOtrosCostOpe = e.nOtros;
            T.nMontoServiciosCostOpe = e.nMontoServicios;
            T.nMaquinYEquipos = e.nMaquinYEquipos;
            T.nMontoDBueno = e.nMontoDBueno;
            T.nNroDBuenoSeman = e.nNroDBuenoSeman;
            T.nMontoDiaNormal = e.nMontoDiaNormal;
            T.nGastoFamServicios = e.nGasFamServicios;
            T.nGastoFamAlquiler = e.nGasFamAlquiler;
            T.nOtrosIngresos = e.nOtrosIngresos;
            T.cComentariosOtrosIngresos = e.cComentariosOtrosIngresos;
            T.nTrabajaConInformales = e.nTrabajaConInformales;
            T.nNroInformales = e.nNroInformales;
            T.nMontoInformales = e.nMontoInformales;
            T.nGasFamOtros = e.nGasFamOtros;
            T.nCosOpeTransp = e.nCosOpeTransp;
            T.nUtilidadBrutaTotal = e.nUtilidadBrutaTotal;
            T.nGastosNegocio = e.nGastosNegocio;
            T.nGastosTotalFam = e.nGastosTotalFam;
            T.nDeudasFinancieras = e.nDeudasFinancieras;
            T.nUtilidadNetaTotal = e.nUtilidadNetaTotal;
            T.nEndeudamientoMax = e.nEndeudamientoMax;
            T.nAsumeCuotaDiaria = e.nAsumeCuotaDiaria;
            T.nAsumeSemanal = e.nAsumeSemanal;
            T.nAsumeCatorcenal = e.nAsumeCatorcenal;
            T.nAsumeMensual = e.nAsumeMensual;
        } else {
            T.nActualizadoNeg = 0;
        }

        T.oImagenes = new ArrayList<>();
        for (eNegocioImagenes img : EI) {
            dFotosNegocio FN = new dFotosNegocio();
            FN.nCodFoto = Integer.valueOf(img.cCodTipo);
            FN.nImg = img.nImagen;
            T.oImagenes.add(FN);
        }

        T.oNegociosRubros = new ArrayList<>();
        for (eNegocioRubros r : ER) {
            T.oNegociosRubros.add(new Rubro(r.nombre, r.ventaDiariaDN, r.ventaDiariaDB, r.ventaSemanalDN,
                    r.ventaSemanalDB, r.ventaMensualDN, r.ventaMensualDB,
                    r.CostoPorcDN, r.CostoPorcDB, r.CostoDN, r.CostoDB,
                    r.UtilidadPorcDN, r.UtilidadPorcDB, r.UtilidadDN, r.UtilidadDB,
                    r.totalVentaMensual, r.totalUtilidadMensual));
        }

        T.oDeudasEntidades = new ArrayList<>();
        for (eNegocioEntidades en : EE) {
            T.oDeudasEntidades.add(new dEntidad(en.nombre, en.deuda));
        }
    }

    /** Registro en línea de la persona (nSolicitud 145). */
    public static void enviarPersona(Context ctx, ClaseGlobal G, final String cDoc, final Resultado cb) {
        final AppDatabas db = AppDatabas.getIntance(ctx);
        if (!hayConexion(ctx)) {
            cb.fin(SIN_SENAL, "Guardado en el celular (sin señal)");
            return;
        }
        dSolPyme T = armaPersona(db, cDoc, G);
        enviar(ctx, G, cDoc, SOL_PERSONA, T, new Resultado() {
            @Override
            public void fin(int estado, String mensaje) {
                if (estado == ENVIADO) db.GetPersonaDAO().MarcarEnviado(cDoc);
                cb.fin(estado, mensaje);
            }
        });
    }

    /** Registro en línea de la evaluación de negocio (nSolicitud 146). */
    public static void enviarNegocio(Context ctx, ClaseGlobal G, final String cDoc, final Resultado cb) {
        final AppDatabas db = AppDatabas.getIntance(ctx);
        if (!hayConexion(ctx)) {
            cb.fin(SIN_SENAL, "Guardado en el celular (sin señal)");
            return;
        }
        dSolPyme T = armaPersona(db, cDoc, G);
        llenaNegocio(T, db, cDoc, G);
        enviar(ctx, G, cDoc, SOL_NEGOCIO, T, new Resultado() {
            @Override
            public void fin(int estado, String mensaje) {
                if (estado == ENVIADO) db.GetNegocioDAO().MarcarEnviado(cDoc);
                cb.fin(estado, mensaje);
            }
        });
    }

    private static void enviar(Context ctx, ClaseGlobal G, String cDoc, int nSolicitud, dSolPyme T, final Resultado cb) {
        inNegocio CC = new inNegocio();
        CC.nSolicitud = nSolicitud;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.cDoc = cDoc;
        CC.oSolicitudPyme = T;

        new RestService().getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                if (response == null) {
                    cb.fin(SIN_SENAL, "Guardado en el celular (sin respuesta del servidor)");
                    return;
                }
                String msg = response.sRespuesta == null ? "" : response.sRespuesta;
                cb.fin(response.nResultado == 1 ? ENVIADO : RECHAZADO, msg);
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                cb.fin(SIN_SENAL, "Guardado en el celular (sin señal)");
            }
        });
    }
}
