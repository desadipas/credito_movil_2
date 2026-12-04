package com.example.nsilva.miapp1;


import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsAprobacionNueva;
import com.example.nsilva.miapp1.entidad.clsDesembolsoNuevo;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.dDesembolso;
import com.example.nsilva.miapp1.entidad.dSolPyme;
import com.example.nsilva.miapp1.entidad.dTasacion;
import com.example.nsilva.miapp1.entidad.dTasacionimagenes;
import com.example.nsilva.miapp1.entidad.dTransacPago;
import com.example.nsilva.miapp1.entidad.dVerificacion;
import com.example.nsilva.miapp1.entidad.dVerificacionimagenes;
import com.example.nsilva.miapp1.entidad.eAprobacion;
import com.example.nsilva.miapp1.entidad.eAprobacionimagenes;
import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;
import com.example.nsilva.miapp1.entidad.eKardexpago;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.eNegocioConsumo;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eRecordcliente;
import com.example.nsilva.miapp1.entidad.eSBSHist;
import com.example.nsilva.miapp1.entidad.eSBSHistDet;
import com.example.nsilva.miapp1.entidad.eSolicitud;
import com.example.nsilva.miapp1.entidad.eTasacion;
import com.example.nsilva.miapp1.entidad.eTasacionimagenes;
import com.example.nsilva.miapp1.entidad.eVerificacion;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionFotos;
import com.example.nsilva.miapp1.entidad.eVerificacionReferencia;
import com.example.nsilva.miapp1.ui.BandejaTasaPreferencial;
import com.example.nsilva.miapp1.ui.ConsultaDocumento;
import com.example.nsilva.miapp1.ui.RegistroHuella;
import com.example.nsilva.miapp1.ui.TasaPreferencial;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import retrofit2.Call;
import retrofit2.Callback;

public class menumain extends AppCompatActivity implements LocationListener {
    public ClaseGlobal G;
    public Double Latitud=0.0;
    public Double Longitud=0.00;
    String sValida;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;

    AppDatabas appDatabase;

    TextToSpeech t1;
    Timer timer;
    TimerTask Mitarea;
    String toSpeak;
    int nSonido=0;

    Timer timerBandejaSalidaPagos;
    TimerTask MitareaBandejaSalidaPagos;

    Timer timerBandejaSalidaSolPyme;
    TimerTask MitareaBandejaSalidaSolPyme;

    Timer timerBandejaSalidaSolConsumo;
    TimerTask MitareaBandejaSalidaSolConsumo;

    Timer timerBandejaSalidaSolempenio;
    TimerTask MitareaBandejaSalidaSolempenio;

    Timer timerBandejaVerificacion;
    TimerTask MitareaBandejaVerificacion;

    Timer timerBandejaAprobacion;
    TimerTask MitareaBandejaAprobacion;

    Timer timerBandejaDesembolsos;
    TimerTask MitareaBandejaDesembolsos;

    dTransacPago T;

    public void IniciarTimerBandejaAprobacion(){




        if(timerBandejaAprobacion != null){
            timerBandejaAprobacion.cancel();
        }
        timerBandejaAprobacion = new Timer();
        MitareaBandejaAprobacion= new TimerTask() {
            @Override
            public void run() {

                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{
                            ValidaUsuarioAprobador();

                        } catch (Exception e) {

                            Toast.makeText(menumain.this, e.getMessage(), Toast.LENGTH_LONG).show();
                            Log.e("ERROR", e.getMessage());
                        }


                    }});
            }
        };

        //singleshot delay 10000 ms
        timerBandejaAprobacion.schedule(MitareaBandejaAprobacion, 60000,60000);



    }

    public void IniciarTimerBandejaDesembolsos(){

        if(timerBandejaDesembolsos != null){
            timerBandejaAprobacion.cancel();
        }
        timerBandejaDesembolsos = new Timer();
        MitareaBandejaDesembolsos= new TimerTask() {
            @Override
            public void run() {

                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{

                            RecuperaBandejaDesembolsos();
                            LanzaDesembolsos();

                        } catch (Exception e) {

                            Toast.makeText(menumain.this, e.getMessage(), Toast.LENGTH_LONG).show();
                            Log.e("ERROR", e.getMessage());
                        }

                    }});
            }
        };

        //singleshot delay 10000 ms
        timerBandejaDesembolsos.schedule(MitareaBandejaDesembolsos, 300000,300000);

    }

    public void ValidaUsuarioAprobador() {
        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 45;
        CC.sToken = G.GetClave();
        CC.sCodUsu = G.GetUser();
        CC.cDoc="4";

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();
                if (oNegResp.nResultado==1 ){

                    //RecuperaDatosBandejaAprobacion();
                    LanzaAprobacion();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException) {


                } else {

                }
            }
        });


    }
    public void IniciarTimerBandejaVerificacion(){


        if(timerBandejaVerificacion != null){
            timerBandejaVerificacion.cancel();
        }
        timerBandejaVerificacion = new Timer();
        MitareaBandejaVerificacion= new TimerTask() {
            @Override
            public void run() {


                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{
                            RecuperaDatosBandejaVerificacion();
                            LanzaCallVerificacion();
                        } catch (Exception e) {

                            Toast.makeText(menumain.this, e.getMessage(), Toast.LENGTH_LONG).show();
                            Log.e("ERROR", e.getMessage());
                        }


                    }});
            }
        };

        //singleshot delay 10000 ms
        timerBandejaVerificacion.schedule(MitareaBandejaVerificacion, 30000,30000);

    }

    public void RecuperaDatosBandejaAprobacion(){

        restService= new RestService();
        CC= new inNegocio();

        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(this);
        List<eAprobacion> oBDAprobaciones;
        oBDAprobaciones=appDatabase.GetAprobacionDAO().ListaAprobaciones();
        int i;
        CC.oBandejaAprobacion=new ArrayList<clsAprobacionNueva>();
        clsAprobacionNueva oAprobacion;

        /*
        for(i=0;i<=oBDAprobaciones.size()-1;i++){
            oAprobacion= new clsAprobacionNueva();
            oAprobacion.ncodcred =oBDAprobaciones.get(i).ncodcred;
            CC.oBandejaAprobacion.add(oAprobacion);
        }*/

        CC.nSolicitud=78;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.nCodAge=Integer.valueOf(G.sCodAge);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    if(oNegResp.oAprobaciones!=null){
                        if(oNegResp.oAprobaciones.size()>0){
                            appDatabase = AppDatabas.getIntance(menumain.this);
                            eAprobacion oAprobacion;
                            eAprobacionimagenes oAprobacionimagenes;
                            eRecordcliente oRecordcliente;
                            eSBSHist oSBSHist;
                            eSBSHistDet oSBSHistDet;

                            int j;
                            int k;

                            for(j=0;j<=oNegResp.oAprobaciones.size()-1;j++){
                                oAprobacion= new eAprobacion();
                                oAprobacion.cActividadEcon=oNegResp.oAprobaciones.get(j).cActividadEcon;
                                oAprobacion.cCategoria2=oNegResp.oAprobaciones.get(j).cCategoria2;
                                oAprobacion.cCliente=oNegResp.oAprobaciones.get(j).cCliente;
                                oAprobacion.ccodusu=oNegResp.oAprobaciones.get(j).ccodusu;
                                oAprobacion.cCodUsuCob=oNegResp.oAprobaciones.get(j).cCodUsuCob;
                                oAprobacion.cComentarioSustento=oNegResp.oAprobaciones.get(j).cComentarioSustento;
                                oAprobacion.cDirecccionDom=oNegResp.oAprobaciones.get(j).cDirecccionDom;
                                oAprobacion.cDireccionNeg=oNegResp.oAprobaciones.get(j).cDireccionNeg;
                                oAprobacion.cDistritoDom=oNegResp.oAprobaciones.get(j).cDistritoDom;
                                oAprobacion.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                oAprobacion.cDistritoNeg=oNegResp.oAprobaciones.get(j).cDistritoNeg;
                                oAprobacion.cEstadoCiv=oNegResp.oAprobaciones.get(j).cEstadoCiv;
                                oAprobacion.cGenero=oNegResp.oAprobaciones.get(j).cGenero;
                                oAprobacion.cMovil1=oNegResp.oAprobaciones.get(j).cMovil1;
                                oAprobacion.cRazonSocial=oNegResp.oAprobaciones.get(j).cRazonSocial;
                                oAprobacion.cResultadoCall=oNegResp.oAprobaciones.get(j).cResultadoCall;
                                oAprobacion.cResultadoVerif=oNegResp.oAprobaciones.get(j).cResultadoVerif;
                                oAprobacion.cUsuVerificador=oNegResp.oAprobaciones.get(j).cUsuVerificador;
                                oAprobacion.cTipoAprobacion=oNegResp.oAprobaciones.get(j).cTipoAprobacion;
                                oAprobacion.cZonaDom=oNegResp.oAprobaciones.get(j).cZonaDom;
                                oAprobacion.cZonaNeg=oNegResp.oAprobaciones.get(j).cZonaNeg;
                                oAprobacion.dFecha=oNegResp.oAprobaciones.get(j).dFecha;
                                oAprobacion.dFechaCall=oNegResp.oAprobaciones.get(j).dFechaCall;
                                oAprobacion.ncodcred=oNegResp.oAprobaciones.get(j).ncodcred;
                                oAprobacion.nCuotas=oNegResp.oAprobaciones.get(j).nCuotas;
                                oAprobacion.nLatitud=oNegResp.oAprobaciones.get(j).nLatitud;
                                oAprobacion.nLongitud=oNegResp.oAprobaciones.get(j).nLongitud;
                                oAprobacion.nLatNeg=oNegResp.oAprobaciones.get(j).nLatNeg;
                                oAprobacion.nLongNeg=oNegResp.oAprobaciones.get(j).nLongNeg;
                                oAprobacion.nMontoCuota=oNegResp.oAprobaciones.get(j).nMontoCuota;
                                oAprobacion.nPrestamo=oNegResp.oAprobaciones.get(j).nPrestamo;
                                oAprobacion.nPrestamoMaximo=oNegResp.oAprobaciones.get(j).nPrestamoMaximo;
                                oAprobacion.nTasaAsignada=oNegResp.oAprobaciones.get(j).nTasaAsignada;
                                oAprobacion.nVentasDiarias=oNegResp.oAprobaciones.get(j).nVentasDiarias;
                                oAprobacion.nPagoPromedio=oNegResp.oAprobaciones.get(j).nPagoPromedio;
                                oAprobacion.nMontoCuotaAnt=oNegResp.oAprobaciones.get(j).nMontoCuotaAnt;
                                oAprobacion.nPrestamoAnt=oNegResp.oAprobaciones.get(j).nPrestamoAnt;
                                oAprobacion.nProd=oNegResp.oAprobaciones.get(j).nProd;
                                oAprobacion.nCodAge=oNegResp.oAprobaciones.get(j).nCodAge;
                                oAprobacion.cProducto=oNegResp.oAprobaciones.get(j).cProducto;
                                oAprobacion.nVerificacion=oNegResp.oAprobaciones.get(j).nVerificacion;
                                oAprobacion.nExcepcion=oNegResp.oAprobaciones.get(j).nExcepcion;
                                oAprobacion.cComentarioExcepcion=oNegResp.oAprobaciones.get(j).cComentarioExcepcion;

                                appDatabase.GetAprobacionDAO().DeleteDocumento(oNegResp.oAprobaciones.get(j).cDoc);
                                appDatabase.GetAprobacionDAO().insert(oAprobacion);

                                //Carga Imagneres
                                if(oNegResp.oAprobaciones.get(j).oImagenes!=null){
                                    if(oNegResp.oAprobaciones.get(j).oImagenes.size()>0){
                                        appDatabase.GetAprobacionimagenesDAO().DeleteAprobacionimagenesDoc(oNegResp.oAprobaciones.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oAprobaciones.get(j).oImagenes.size()-1;k++){
                                            oAprobacionimagenes= new eAprobacionimagenes();
                                            oAprobacionimagenes.cTipo=oNegResp.oAprobaciones.get(j).oImagenes.get(k).cTipo;
                                            oAprobacionimagenes.iImagen=oNegResp.oAprobaciones.get(j).oImagenes.get(k).iImagen;
                                            oAprobacionimagenes.nCodCred=oNegResp.oAprobaciones.get(j).ncodcred;
                                            oAprobacionimagenes.cDoc=oNegResp.oAprobaciones.get(j).cDoc;

                                            appDatabase.GetAprobacionimagenesDAO().insert(oAprobacionimagenes);
                                        }
                                    }
                                }

                                //Carga record de cliente
                                if(oNegResp.oAprobaciones.get(j).oRecord!=null){
                                    if(oNegResp.oAprobaciones.get(j).oRecord.size()>0){
                                        appDatabase.GetRecordclienteDAO().DeleterecordclienteDoc(oNegResp.oAprobaciones.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oAprobaciones.get(j).oRecord.size()-1;k++){

                                            oRecordcliente= new eRecordcliente();
                                            oRecordcliente.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                            oRecordcliente.cEstado=oNegResp.oAprobaciones.get(j).oRecord.get(k).cEstado;
                                            oRecordcliente.dFecUltPago=oNegResp.oAprobaciones.get(j).oRecord.get(k).dFecUltPago;
                                            oRecordcliente.dFecVig=oNegResp.oAprobaciones.get(j).oRecord.get(k).dFecVig;
                                            oRecordcliente.ncodcred=oNegResp.oAprobaciones.get(j).oRecord.get(k).ncodcred;
                                            oRecordcliente.nDiasAtraso=oNegResp.oAprobaciones.get(j).oRecord.get(k).nDiasAtraso;
                                            oRecordcliente.nDiasAtrasoProm=oNegResp.oAprobaciones.get(j).oRecord.get(k).nDiasAtrasoProm;
                                            oRecordcliente.nMontoCuota=oNegResp.oAprobaciones.get(j).oRecord.get(k).nMontoCuota;
                                            oRecordcliente.nMontoPagoPromedio=oNegResp.oAprobaciones.get(j).oRecord.get(k).nMontoPagoPromedio;
                                            oRecordcliente.nPrestamo=oNegResp.oAprobaciones.get(j).oRecord.get(k).nPrestamo;

                                            appDatabase.GetRecordclienteDAO().insert(oRecordcliente);
                                        }
                                    }
                                }

                                //Carga SBS Historico
                                if(oNegResp.oAprobaciones.get(j).oSBS!=null){
                                    if(oNegResp.oAprobaciones.get(j).oSBS.size()>0){
                                        appDatabase.GetSBSHistDAO().DeleteSBSHistoricoDoc(oNegResp.oAprobaciones.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oAprobaciones.get(j).oSBS.size()-1;k++){

                                            oSBSHist= new eSBSHist();
                                            oSBSHist.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                            oSBSHist.Calif_0=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_0;
                                            oSBSHist.Calif_1=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_1;
                                            oSBSHist.Calif_2=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_2;
                                            oSBSHist.Calif_3=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_3;
                                            oSBSHist.Calif_4=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_4;
                                            oSBSHist.Can_Ents=oNegResp.oAprobaciones.get(j).oSBS.get(k).Can_Ents;
                                            oSBSHist.Fec_rep=oNegResp.oAprobaciones.get(j).oSBS.get(k).Fec_rep;

                                            appDatabase.GetSBSHistDAO().insert(oSBSHist);
                                        }
                                    }
                                }

                                //Carga SBS Historico Detalle
                                if(oNegResp.oAprobaciones.get(j).oSBSDetalle!=null){
                                    if(oNegResp.oAprobaciones.get(j).oSBSDetalle.size()>0){
                                        appDatabase.GetSBSHistDetDAO().DeleteSBSHistoricoDetDoc(oNegResp.oAprobaciones.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oAprobaciones.get(j).oSBSDetalle.size()-1;k++){

                                            oSBSHistDet= new eSBSHistDet();
                                            oSBSHistDet.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                            oSBSHistDet.clasificacion=oNegResp.oAprobaciones.get(j).oSBSDetalle.get(k).clasificacion;
                                            oSBSHistDet.nDeuda=oNegResp.oAprobaciones.get(j).oSBSDetalle.get(k).nDeuda;
                                            oSBSHistDet.nombre=oNegResp.oAprobaciones.get(j).oSBSDetalle.get(k).nombre;

                                            appDatabase.GetSBSHistDetDAO().insert(oSBSHistDet);
                                        }
                                    }
                                }

                            }

                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    public void RecuperaBandejaDesembolsos(){


        restService= new RestService();
        CC= new inNegocio();

        appDatabase = AppDatabas.getIntance(this);
        List<eCreditosXDesemb> oBDDesembolsos;
        oBDDesembolsos=appDatabase.GetCreditosXDesembDAO().LIstaCreditosPorDesembolsar(G.sUser);
        int i;
        CC.oBandejaDesembolsoNuevo=new ArrayList<clsDesembolsoNuevo>();
        clsDesembolsoNuevo oDesembolsoNuevo;
        for(i=0;i<=oBDDesembolsos.size()-1;i++){
            oDesembolsoNuevo= new clsDesembolsoNuevo();
            oDesembolsoNuevo.nCodCred=oBDDesembolsos.get(i).nCodCred;
            CC.oBandejaDesembolsoNuevo.add(oDesembolsoNuevo);
        }

        CC.nSolicitud=79;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.nCodAge=Integer.valueOf(G.sCodAge);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    if(oNegResp.oBandejaDesembolsoNuevo!=null){
                        if(oNegResp.oBandejaDesembolsoNuevo.size()>0){
                            appDatabase = AppDatabas.getIntance(menumain.this);
                            eCreditosXDesemb oCredXDesemb;

                            int j;
                            int k;

                            for(j=0;j<=oNegResp.oBandejaDesembolsoNuevo.size()-1;j++){
                                oCredXDesemb = new eCreditosXDesemb();
                                oCredXDesemb.nCodCred = oNegResp.oBandejaDesembolsoNuevo.get(j).nCodCred;
                                oCredXDesemb.cUser=oNegResp.oBandejaDesembolsoNuevo.get(j).cCodUsuDesem;
                                oCredXDesemb.nCodAge = oNegResp.oBandejaDesembolsoNuevo.get(j).nCodAge;
                                oCredXDesemb.Credito = String.valueOf(oNegResp.oBandejaDesembolsoNuevo.get(j).nCodAge) + "-" + String.valueOf(oNegResp.oBandejaDesembolsoNuevo.get(j).nCodCred);
                                oCredXDesemb.cDoc = oNegResp.oBandejaDesembolsoNuevo.get(j).cDoc;
                                oCredXDesemb.Cliente = oNegResp.oBandejaDesembolsoNuevo.get(j).Cliente;
                                oCredXDesemb.nPrestamo = oNegResp.oBandejaDesembolsoNuevo.get(j).nPrestamo;
                                oCredXDesemb.cCodUsuCob = oNegResp.oBandejaDesembolsoNuevo.get(j).cCodUsuCob;
                                oCredXDesemb.nTasaComp = oNegResp.oBandejaDesembolsoNuevo.get(j).nTasaComp;
                                oCredXDesemb.nCuotas = oNegResp.oBandejaDesembolsoNuevo.get(j).nCuotas;
                                oCredXDesemb.nMontoCuota = oNegResp.oBandejaDesembolsoNuevo.get(j).nMontoCuota;
                                oCredXDesemb.bAmpliado = oNegResp.oBandejaDesembolsoNuevo.get(j).bAmpliado;

                                appDatabase.GetCreditosXDesembDAO().DeleteCredito(oNegResp.oBandejaDesembolsoNuevo.get(j).nCodCred);

                                appDatabase.GetCreditosXDesembDAO().insert(oCredXDesemb);


                            }

                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    public void RecuperaDatosBandejaVerificacion(){

        restService= new RestService();
        CC= new inNegocio();

        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(this);
        List<eVerificacionCliente> oBDVerificacionCliente;
        oBDVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionCliente();
        int i;
        CC.oVerifCliente=new ArrayList<clsVerificacionCliente>();
        clsVerificacionCliente oVerifCliente;
        for(i=0;i<=oBDVerificacionCliente.size()-1;i++){
            oVerifCliente= new clsVerificacionCliente();
            oVerifCliente.nCodCred=oBDVerificacionCliente.get(i).nCodCred;
            CC.oVerifCliente.add(oVerifCliente);
        }

        CC.nSolicitud=69;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    if(oNegResp.oBandejaVerificacion!=null){
                        if(oNegResp.oBandejaVerificacion.size()>0){
                            appDatabase = AppDatabas.getIntance(menumain.this);
                            eVerificacionCliente oVerificacionCliente;
                            eVerificacionClienteImagenes oVerificacionClienteImagenes;
                            eRecordcliente oRecordcliente;
                            eSBSHist oSBSHist;
                            eSBSHistDet oSBSHistDet;
                            eVerificacionReferencia oReferencia;

                            int j;
                            int k;

                            for(j=0;j<=oNegResp.oBandejaVerificacion.size()-1;j++){
                                oVerificacionCliente= new eVerificacionCliente();
                                oVerificacionCliente.cDoc=oNegResp.oBandejaVerificacion.get(j).cDoc;
                                oVerificacionCliente.cCliente=oNegResp.oBandejaVerificacion.get(j).cCliente;
                                oVerificacionCliente.cUserSolic=oNegResp.oBandejaVerificacion.get(j).cUserSolic;
                                oVerificacionCliente.nCodCred=oNegResp.oBandejaVerificacion.get(j).nCodCred;
                                oVerificacionCliente.cRazonSocial=oNegResp.oBandejaVerificacion.get(j).cRazonSocial;
                                oVerificacionCliente.cDirecNeg=oNegResp.oBandejaVerificacion.get(j).cDirecNeg;
                                oVerificacionCliente.cReferenciaNeg=oNegResp.oBandejaVerificacion.get(j).cReferenciaNeg;
                                oVerificacionCliente.nLatNeg=oNegResp.oBandejaVerificacion.get(j).nLatNeg;
                                oVerificacionCliente.nLongNeg=oNegResp.oBandejaVerificacion.get(j).nLongNeg;
                                oVerificacionCliente.cCodActEcon=oNegResp.oBandejaVerificacion.get(j).cCodActEcon;
                                oVerificacionCliente.cDirecDom=oNegResp.oBandejaVerificacion.get(j).cDirecDom;
                                oVerificacionCliente.cReferenciaDom=oNegResp.oBandejaVerificacion.get(j).cReferenciaDom;
                                oVerificacionCliente.nPrestampo=oNegResp.oBandejaVerificacion.get(j).nPrestampo;
                                oVerificacionCliente.nNumCuotas=oNegResp.oBandejaVerificacion.get(j).nNumCuotas;
                                oVerificacionCliente.nMontoCuota=oNegResp.oBandejaVerificacion.get(j).nMontoCuota;
                                oVerificacionCliente.cMovil=oNegResp.oBandejaVerificacion.get(j).cMovil;

                                appDatabase.GetVerificacionClienteDAO().DeleteCreditos(oNegResp.oBandejaVerificacion.get(j).nCodCred);

                                appDatabase.GetVerificacionClienteDAO().insert(oVerificacionCliente);

                                if(oNegResp.oBandejaVerificacion.get(j).oImagenes!=null){
                                    if(oNegResp.oBandejaVerificacion.get(j).oImagenes.size()>0){
                                        appDatabase.GetVerificacionClienteImagenesDAO().DeleteCreditos(oNegResp.oBandejaVerificacion.get(j).nCodCred);

                                        for (k=0;k<=oNegResp.oBandejaVerificacion.get(j).oImagenes.size()-1;k++){
                                            oVerificacionClienteImagenes= new eVerificacionClienteImagenes();
                                            oVerificacionClienteImagenes.cTipo=oNegResp.oBandejaVerificacion.get(j).oImagenes.get(k).cTipo;
                                            oVerificacionClienteImagenes.iImagen=oNegResp.oBandejaVerificacion.get(j).oImagenes.get(k).iImagen;
                                            oVerificacionClienteImagenes.nCodCred=oNegResp.oBandejaVerificacion.get(j).nCodCred;

                                            appDatabase.GetVerificacionClienteImagenesDAO().insert(oVerificacionClienteImagenes);
                                        }
                                    }
                                }


                                //Carga record de cliente
                                if(oNegResp.oBandejaVerificacion.get(j).oRecord!=null){
                                    if(oNegResp.oBandejaVerificacion.get(j).oRecord.size()>0){
                                        appDatabase.GetRecordclienteDAO().DeleterecordclienteDoc(oNegResp.oBandejaVerificacion.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oBandejaVerificacion.get(j).oRecord.size()-1;k++){

                                            oRecordcliente= new eRecordcliente();
                                            oRecordcliente.cDoc=oNegResp.oBandejaVerificacion.get(j).cDoc;
                                            oRecordcliente.cEstado=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).cEstado;
                                            oRecordcliente.dFecUltPago=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).dFecUltPago;
                                            oRecordcliente.dFecVig=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).dFecVig;
                                            oRecordcliente.ncodcred=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).ncodcred;
                                            oRecordcliente.nDiasAtraso=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).nDiasAtraso;
                                            oRecordcliente.nDiasAtrasoProm=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).nDiasAtrasoProm;
                                            oRecordcliente.nMontoCuota=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).nMontoCuota;
                                            oRecordcliente.nMontoPagoPromedio=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).nMontoPagoPromedio;
                                            oRecordcliente.nPrestamo=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).nPrestamo;
                                            oRecordcliente.nTasaComp=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).nTasaComp;
                                            oRecordcliente.nCuotasPag=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).nCuotasPag;
                                            oRecordcliente.nCuotasPend=oNegResp.oBandejaVerificacion.get(j).oRecord.get(k).nCuotasPend;

                                            appDatabase.GetRecordclienteDAO().insert(oRecordcliente);
                                        }
                                    }
                                }

                                //Carga SBS Historico
                                if(oNegResp.oBandejaVerificacion.get(j).oSBS!=null){
                                    if(oNegResp.oBandejaVerificacion.get(j).oSBS.size()>0){
                                        appDatabase.GetSBSHistDAO().DeleteSBSHistoricoDoc(oNegResp.oBandejaVerificacion.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oBandejaVerificacion.get(j).oSBS.size()-1;k++){

                                            oSBSHist= new eSBSHist();
                                            oSBSHist.cDoc=oNegResp.oBandejaVerificacion.get(j).cDoc;
                                            oSBSHist.Calif_0=oNegResp.oBandejaVerificacion.get(j).oSBS.get(k).Calif_0;
                                            oSBSHist.Calif_1=oNegResp.oBandejaVerificacion.get(j).oSBS.get(k).Calif_1;
                                            oSBSHist.Calif_2=oNegResp.oBandejaVerificacion.get(j).oSBS.get(k).Calif_2;
                                            oSBSHist.Calif_3=oNegResp.oBandejaVerificacion.get(j).oSBS.get(k).Calif_3;
                                            oSBSHist.Calif_4=oNegResp.oBandejaVerificacion.get(j).oSBS.get(k).Calif_4;
                                            oSBSHist.Can_Ents=oNegResp.oBandejaVerificacion.get(j).oSBS.get(k).Can_Ents;
                                            oSBSHist.Fec_rep=oNegResp.oBandejaVerificacion.get(j).oSBS.get(k).Fec_rep;

                                            appDatabase.GetSBSHistDAO().insert(oSBSHist);
                                        }
                                    }
                                }

                                //Carga SBS Historico Detalle
                                if(oNegResp.oBandejaVerificacion.get(j).oSBSDetalle!=null){
                                    if(oNegResp.oBandejaVerificacion.get(j).oSBSDetalle.size()>0){
                                        appDatabase.GetSBSHistDetDAO().DeleteSBSHistoricoDetDoc(oNegResp.oBandejaVerificacion.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oBandejaVerificacion.get(j).oSBSDetalle.size()-1;k++){

                                            oSBSHistDet= new eSBSHistDet();
                                            oSBSHistDet.cDoc=oNegResp.oBandejaVerificacion.get(j).cDoc;
                                            oSBSHistDet.clasificacion=oNegResp.oBandejaVerificacion.get(j).oSBSDetalle.get(k).clasificacion;
                                            oSBSHistDet.nDeuda=oNegResp.oBandejaVerificacion.get(j).oSBSDetalle.get(k).nDeuda;
                                            oSBSHistDet.nombre=oNegResp.oBandejaVerificacion.get(j).oSBSDetalle.get(k).nombre;

                                            appDatabase.GetSBSHistDetDAO().insert(oSBSHistDet);
                                        }
                                    }
                                }

                                // mdipas 2024
                                /*
                                if(oNegResp.oBandejaVerificacion.get(j).oReferencias!=null){
                                    if(oNegResp.oBandejaVerificacion.get(j).oReferencias.size()>0){
                                        appDatabase.GetVerificacionReferenciaDAO().DeleteCreditos(oNegResp.oBandejaVerificacion.get(j).nCodCred);
                                        for (k=0;k<=oNegResp.oBandejaVerificacion.get(j).oReferencias.size()-1;k++){
                                            oReferencia= new eVerificacionReferencia();
                                            oReferencia.nCodCred=oNegResp.oBandejaVerificacion.get(j).oReferencias.get(k).nCodCred;
                                            oReferencia.cNombres=oNegResp.oBandejaVerificacion.get(j).oReferencias.get(k).cNombres;
                                            oReferencia.cTelefono=oNegResp.oBandejaVerificacion.get(j).oReferencias.get(k).cTelefono;
                                            oReferencia.nRecomienda=oNegResp.oBandejaVerificacion.get(j).oReferencias.get(k).nRecomendado;
                                            oReferencia.cRecomienda=oNegResp.oBandejaVerificacion.get(j).oReferencias.get(k).cRecomendado;
                                            appDatabase.GetVerificacionReferenciaDAO().insert( oReferencia );
                                        }
                                    }
                                }
                                */
                                //

                            }

                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
    public void LanzaCallVerificacion(){
        Calendar calendar = Calendar.getInstance();
        long nFechaHora;
        nFechaHora=calendar.getTimeInMillis();

        appDatabase = AppDatabas.getIntance(this);
        int nnNumFilas, nNumAtendiendo;
        nnNumFilas=appDatabase.GetVerificacionClienteDAO().ListaNumeroVerificPendientes(nFechaHora);
        nNumAtendiendo=appDatabase.GetVerificacionClienteDAO().ListaNumeroVerificAtendiendo();

        if(nnNumFilas>0 && nNumAtendiendo==0){
            //Intent intent = new Intent(this, callverificaciones.class);
            //intent.putExtra("DatosGloables", G);

            //startActivity(intent);

            Toast.makeText(this,"Tiene " + String.valueOf(nnNumFilas) + " Creditos Por Verificar",Toast.LENGTH_SHORT).show();
        }


    }

    public void LanzaAprobacion(){

        Calendar calendar = Calendar.getInstance();
        long nFechaHora;
        long nFechaHoraMinima;
        nFechaHora=calendar.getTimeInMillis();

        appDatabase = AppDatabas.getIntance(this);
        int nnNumFilas, nNumAtendiendo;
        nnNumFilas=appDatabase.GetAprobacionDAO().ListaNumeroAprobacionesPendientes(nFechaHora);
        nFechaHoraMinima=appDatabase.GetAprobacionDAO().MinimoTiempoPostpuestoPendientes();
        nNumAtendiendo=appDatabase.GetAprobacionDAO().ListaNumeroAprobacionesAtendiendo();

        if(nnNumFilas>0 && nNumAtendiendo==0){
            //Intent intent = new Intent(this, callaprobaciones.class);
            //intent.putExtra("DatosGloables", G);

            //startActivity(intent);

            Toast.makeText(this,"Tiene " + String.valueOf(nnNumFilas) + " Creditos Por Aprobar",Toast.LENGTH_SHORT).show();
        }


    }
    public void LanzaDesembolsos(){

        Calendar calendar = Calendar.getInstance();
        long nFechaHora;
        nFechaHora=calendar.getTimeInMillis();

        appDatabase = AppDatabas.getIntance(this);
        int nnNumFilas, nNumAtendiendo;
        nnNumFilas=appDatabase.GetCreditosXDesembDAO().ListaNumeroDesembolsosPendientes(nFechaHora);
        nNumAtendiendo=appDatabase.GetCreditosXDesembDAO().ListaNumeroDesembolsosAtendiendo();

        if(nnNumFilas>0 && nNumAtendiendo==0){
            //Intent intent = new Intent(this, calldesembolsos.class);
            //intent.putExtra("DatosGloables", G);

            //startActivity(intent);

            Toast.makeText(this,"Tiene " + String.valueOf(nnNumFilas) + " Creditos Por Desembolsar",Toast.LENGTH_SHORT).show();
        }


    }

    public void IniciarTimerBandejaSalidaSolempenio(){


        if(timerBandejaSalidaSolempenio != null){
            timerBandejaSalidaSolempenio.cancel();
        }
        timerBandejaSalidaSolempenio = new Timer();
        MitareaBandejaSalidaSolempenio= new TimerTask() {
            @Override
            public void run() {


                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{


                            EnviaSolicitudEmpenio();

                        } catch (Exception e) {

                            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
                            Log.e("ERROR", e.getMessage());
                        }


                    }});
            }
        };

        //singleshot delay 10000 ms
        timerBandejaSalidaSolempenio.schedule(MitareaBandejaSalidaSolempenio, 30000,30000);

    }

    public void IniciarTimerBandejaSalidaSolConsumo(){


        if(timerBandejaSalidaSolConsumo != null){
            timerBandejaSalidaSolConsumo.cancel();
        }
        timerBandejaSalidaSolConsumo = new Timer();
        MitareaBandejaSalidaSolConsumo= new TimerTask() {
            @Override
            public void run() {


                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{


                            EnviaSolicitudConsumo();

                        } catch (Exception e) {

                            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
                            Log.e("ERROR", e.getMessage());
                        }


                    }});
            }
        };

        //singleshot delay 10000 ms
        timerBandejaSalidaSolConsumo.schedule(MitareaBandejaSalidaSolConsumo, 30000,30000);

    }

    public void IniciarTimerBandejaSalidaSolPyme(){


        if(timerBandejaSalidaSolPyme != null){
            timerBandejaSalidaSolPyme.cancel();
        }
        timerBandejaSalidaSolPyme = new Timer();
        MitareaBandejaSalidaSolPyme= new TimerTask() {
            @Override
            public void run() {

                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{
                            List<eSolicitud> S;
                            appDatabase = AppDatabas.getIntance(menumain.this);
                            S=appDatabase.GetSolicitudDAO().ListaRegistrosporenviarTodas();
                            if(S.size()>0){
                                if(S.get(0).nProd==3){
                                    EnviaSolicitudPyme();
                                }
                                if(S.get(0).nProd==4){
                                    EnviaSolicitudConsumo();
                                }
                                if(S.get(0).nProd==5){
                                    EnviaSolicitudEmpenio();
                                }
                            }

                            List<eVerificacion> V;
                            V=appDatabase.GetVerificacionDAO().ListaVerificacionPorEnviar();
                            if(V.size()>0){
                                EnviaVerificaciones();
                            }

                            List<eCreditosXDesemb> D;
                            D=appDatabase.GetCreditosXDesembDAO().ListaDesemboslsoPorEnviar();
                            if(D.size()>0){
                                EnviaDesembolsos();
                            }
                        } catch (Exception e) {

                            Toast.makeText(menumain.this, e.getMessage(), Toast.LENGTH_LONG).show();

                        }


                    }});
            }
        };

        //singleshot delay 10000 ms
        timerBandejaSalidaSolPyme.schedule(MitareaBandejaSalidaSolPyme, 30000,30000);

    }

    public void EnviaSolicitudPyme(){

        dSolPyme T;
        T= new dSolPyme ();

        List<ePersona> P;
        List<eNegocio> E;
        List<eNegocioImagenes> EI;
        List<eSolicitud> S;

        appDatabase = AppDatabas.getIntance(menumain.this);
        S=appDatabase.GetSolicitudDAO().ListaRegistrosporenviarPyme();
        if (S.size()>0){
            P=appDatabase.GetPersonaDAO().ListaPersona(S.get(0).cDoc);
            E=appDatabase.GetNegocioDAO().ListaNegocio(S.get(0).cDoc);
            EI=appDatabase.GetNegocioimagenDAO().ListaNegocioImagenes(S.get(0).cDoc);

            //Persona
            T.cDoc=S.get(0).cDoc;
            T.cNombres=P.get(0).cNombres;
            T.cApellidos=P.get(0).cApellidos;
            T.cApeMaterno = P.get(0).cApeMaterno == null ? "" : P.get(0).cApeMaterno;
            T.cApeCasado = P.get(0).cApeCasado == null ? "" : P.get(0).cApeCasado;
            SimpleDateFormat F= new SimpleDateFormat("dd/MM/yyyy");
            T.dFechaNac = F.format(P.get(0).dFechaNac);
            T.cGenero=P.get(0).cCodGenero;
            T.cDireccionDom=P.get(0).cDirecDom;
            T.cReferenciaDom=P.get(0).cRefDirDom;
            T.cCodZonaDom=P.get(0).cZonaDom;
            T.cMovil1=P.get(0).cMovil1;
            T.cDocConyuge=P.get(0).cDocConyuge;
            T.cTelFijo=P.get(0).cTelefFijo;
            T.sEstadoCiv=String.valueOf(P.get(0).nCodEstadoCiv).trim();
            T.sNumDep=String.valueOf(P.get(0).nNumDep);
            T.psNomBanco=P.get(0).cNomBanco;
            T.psNroCuenta=P.get(0).cNroCtaAho;
            T.psTipoTarifario=P.get(0).sTipoTarifario;
            T.psProd=P.get(0).sProd;
            T.nActualizado=P.get(0).nActualizado;

            //Negocio
            T.nCodEval=0;
            T.psNuevo="1";
            if (E.size()>0) {
                T.cRazonSocial = E.get(0).cRazonSocial;
                T.cDirecNeg = E.get(0).cDirecNeg;
                T.cCodZonaNeg = E.get(0).cCodZona;
                T.cCodActEcon = E.get(0).cCodActEcon;
                T.dFechaIniNeg = F.format(E.get(0).dFechaIniNeg);
                T.nNumTrab = String.valueOf(E.get(0).nNumTrab);
                T.nGastosFam = String.valueOf(E.get(0).nGastosMensFam);
                T.nGastosMen = String.valueOf(E.get(0).nMontoVentasDiarias);
                T.cReferNeg = E.get(0).cRefDirecNeg;
                T.cUser = G.sUser;
                T.cLatitud = String.valueOf(E.get(0).nLatitud);
                T.cLong = String.valueOf(E.get(0).nLongitud);
                T.cLatDomi = String.valueOf(E.get(0).nLatitudDomi);
                T.cLongDomi = String.valueOf(E.get(0).nLongitudDomi);
                T.nActualizadoNeg = E.get(0).nActualizado;
            }else{
                T.nActualizadoNeg = 0;
            }

            int i;
            T.oImagenes= new ArrayList<dFotosNegocio>();
            dFotosNegocio FN;

            for(i=0;i<=EI.size()-1;i++){
                FN= new dFotosNegocio();
                FN.nCodFoto=1;
                FN.nImg=EI.get(i).nImagen;
                T.oImagenes.add(FN);
            }

            //Datos de Solicitud
            T.nIDSolicitud=S.get(0).nID;
            T.nPrestamo=String.valueOf(S.get(0).nPrestamo);
            T.nNumCuotas=String.valueOf(S.get(0).nNumCuotas);
            T.cCodUsuAna=String.valueOf(S.get(0).cCodUsuAna);
            T.nMontoCuota=String.valueOf(S.get(0).nMontoCuota);
            T.pnTipoPlazo=String.valueOf(S.get(0).nTipoPlazo);
            T.psFechaPago=S.get(0).sFechaPago;
            T.nAmpliado=S.get(0).nAmpliado;
            T.cUserSolicitud=G.sUser;

            restService_Pagos= new RestService();
            CC_Pagos= new inNegocio();

            CC_Pagos.nSolicitud=27;
            CC_Pagos.sToken="";
            CC_Pagos.sCodUsu=G.GetUser();
            CC_Pagos.oSolicitudPyme=T;
            CC_Pagos.cDoc=S.get(0).cDoc;

            Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
            appDatabase.GetSolicitudDAO().MarcarEnviado(CC_Pagos.cDoc,1);

            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    String S;
                    DateFormat df;

                    S=response.body().sRespuesta;
                    oNegResp_Pagos=response.body();

                    appDatabase.GetSolicitudDAO().ActualizarComoEnviado(CC_Pagos.cDoc,oNegResp_Pagos.nResultado,oNegResp_Pagos.sRespuesta);

                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {

                    //appDatabase.GetSolicitudDAO().MarcarEnviado(CC_Pagos.cDoc,0);
                    appDatabase.GetSolicitudDAO().ActualizarComoEnviado(CC_Pagos.cDoc,0,"Error, Vuelva a Enviar");
                    if (t instanceof IOException){
                        Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                        Toast.makeText(menumain.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                    }

                }
            });


        }


    }

    public void EnviaSolicitudConsumo(){

        dSolPyme T;
        T= new dSolPyme ();

        List<ePersona> P;
        List<eNegocioConsumo> E;
        List<eNegocioImagenes> EI;
        List<eSolicitud> S;

        appDatabase = AppDatabas.getIntance(menumain.this);
        S=appDatabase.GetSolicitudDAO().ListaRegistrosporenviarConsumo();
        if (S.size()>0){
            P=appDatabase.GetPersonaDAO().ListaPersona(S.get(0).cDoc);
            E=appDatabase.GetNegocioconsumoDAO().ListaEvaluacion(S.get(0).cDoc);
            EI=appDatabase.GetNegocioimagenDAO().ListaNegocioImagenes(S.get(0).cDoc);

            //Persona
            T.cDoc=S.get(0).cDoc;
            T.cNombres=P.get(0).cNombres;
            T.cApellidos=P.get(0).cApellidos;
            T.cApeMaterno = P.get(0).cApeMaterno == null ? "" : P.get(0).cApeMaterno;
            T.cApeCasado = P.get(0).cApeCasado == null ? "" : P.get(0).cApeCasado;
            SimpleDateFormat F= new SimpleDateFormat("dd/MM/yyyy");
            T.dFechaNac = F.format(P.get(0).dFechaNac);
            T.cGenero=P.get(0).cCodGenero;
            T.cDireccionDom=P.get(0).cDirecDom;
            T.cReferenciaDom=P.get(0).cRefDirDom;
            T.cCodZonaDom=P.get(0).cZonaDom;
            T.cMovil1=P.get(0).cMovil1;
            T.cDocConyuge=P.get(0).cDocConyuge;
            T.cTelFijo=P.get(0).cTelefFijo;
            T.sEstadoCiv=String.valueOf(P.get(0).nCodEstadoCiv).trim();
            T.sNumDep=String.valueOf(P.get(0).nNumDep);
            T.psNomBanco=P.get(0).cNomBanco;
            T.psNroCuenta=P.get(0).cNroCtaAho;
            T.psTipoTarifario=P.get(0).sTipoTarifario;
            T.psProd=P.get(0).sProd;
            T.nActualizado=P.get(0).nActualizado;
            //Negocio
            T.nCodEval=0;
            T.psNuevo="1";
            T.cNomBanco=E.get(0).cNomBanco;
            T.cCtaBanco=E.get(0).cCtaBanco;
            T.cNomConyuge=E.get(0).cNomConyuge;
            T.cIndepDep=E.get(0).cTipoRelaLab;
            T.cNomEmpresa=E.get(0).cNomEmp;
            T.cTelefEmpresa=E.get(0).cTelefEmp;
            T.cDirecEmpresa=E.get(0).cDirecEmp;
            T.cCargo=E.get(0).cCargo;
            T.nSueldoBruto=String.valueOf( E.get(0).nSueldoBruto);
            SimpleDateFormat FF;
            FF=new SimpleDateFormat("dd/MM/yyyy");
            T.dFechaIngresoEmpresa=FF.format(E.get(0).dFechaIngEmp);
            T.cUser=G.sUser;
            T.cLatitud=String.valueOf(E.get(0).nLatitud);
            T.cLong=String.valueOf(E.get(0).nLongitud);
            T.nActualizadoNeg=E.get(0).nActualizado;

            int i;
            T.oImagenes= new ArrayList<dFotosNegocio>();
            dFotosNegocio FN;

            for(i=0;i<=EI.size()-1;i++){
                FN= new dFotosNegocio();
                FN.nCodFoto=1;
                FN.nImg=EI.get(i).nImagen;
                T.oImagenes.add(FN);
            }

            //Datos de Solicitud
            T.nPrestamo=String.valueOf(S.get(0).nPrestamo);
            T.nNumCuotas=String.valueOf(S.get(0).nNumCuotas);
            T.cCodUsuAna=String.valueOf(S.get(0).cCodUsuAna);
            T.nMontoCuota=String.valueOf(S.get(0).nMontoCuota);
            T.pnTipoPlazo=String.valueOf(S.get(0).nTipoPlazo);
            T.psFechaPago=S.get(0).sFechaPago;


            restService_Pagos= new RestService();
            CC_Pagos= new inNegocio();

            CC_Pagos.nSolicitud=28;
            CC_Pagos.sToken="";
            CC_Pagos.sCodUsu=G.GetUser();
            CC_Pagos.oSolicitudPyme=T;
            CC_Pagos.cDoc=S.get(0).cDoc;

            Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);

            appDatabase.GetSolicitudDAO().MarcarEnviado(CC_Pagos.cDoc,1);
            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    String S;
                    DateFormat df;

                    S=response.body().sRespuesta;
                    oNegResp_Pagos=response.body();

                    appDatabase.GetSolicitudDAO().ActualizarComoEnviado(CC_Pagos.cDoc,oNegResp_Pagos.nResultado,oNegResp_Pagos.sRespuesta);

                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {

                    //appDatabase.GetSolicitudDAO().MarcarEnviado(CC_Pagos.cDoc,0);
                    appDatabase.GetSolicitudDAO().ActualizarComoEnviado(CC_Pagos.cDoc,0,"Error, Vuelva a Enviar");
                    if (t instanceof IOException){
                        Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                        Toast.makeText(menumain.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                    }

                }
            });


        }


    }

    public void EnviaSolicitudEmpenio(){

        dSolPyme T;
        T= new dSolPyme ();

        List<ePersona> P;
        List<eNegocioConsumo> E;
        List<eTasacion> TZ;
        List<eTasacionimagenes> TZI;
        List<eSolicitud> S;

        appDatabase = AppDatabas.getIntance(menumain.this);
        S=appDatabase.GetSolicitudDAO().ListaRegistrosporenviarempenio();
        if (S.size()>0){
            P=appDatabase.GetPersonaDAO().ListaPersona(S.get(0).cDoc);
            E=appDatabase.GetNegocioconsumoDAO().ListaEvaluacion(S.get(0).cDoc);


            //Persona
            T.cDoc=S.get(0).cDoc;
            T.cNombres=P.get(0).cNombres;
            T.cApellidos=P.get(0).cApellidos;
            T.cApeMaterno = P.get(0).cApeMaterno == null ? "" : P.get(0).cApeMaterno;
            T.cApeCasado = P.get(0).cApeCasado == null ? "" : P.get(0).cApeCasado;
            SimpleDateFormat F= new SimpleDateFormat("dd/MM/yyyy");
            T.dFechaNac = F.format(P.get(0).dFechaNac);
            T.cGenero=P.get(0).cCodGenero;
            T.cDireccionDom=P.get(0).cDirecDom;
            T.cReferenciaDom=P.get(0).cRefDirDom;
            T.cCodZonaDom=P.get(0).cZonaDom;
            T.cMovil1=P.get(0).cMovil1;
            T.cDocConyuge=P.get(0).cDocConyuge;
            T.cTelFijo=P.get(0).cTelefFijo;
            T.sEstadoCiv=String.valueOf(P.get(0).nCodEstadoCiv).trim();
            T.sNumDep=String.valueOf(P.get(0).nNumDep);
            T.psNomBanco=P.get(0).cNomBanco;
            T.psNroCuenta=P.get(0).cNroCtaAho;
            T.psTipoTarifario=P.get(0).sTipoTarifario;
            T.psProd=P.get(0).sProd;

            //Negocio
            T.nCodEval=0;
            T.psNuevo="1";
            T.cNomBanco=E.get(0).cNomBanco;
            T.cCtaBanco=E.get(0).cCtaBanco;
            T.cNomConyuge=E.get(0).cNomConyuge;
            T.cIndepDep=E.get(0).cTipoRelaLab;
            T.cNomEmpresa=E.get(0).cNomEmp;
            T.cTelefEmpresa=E.get(0).cTelefEmp;
            T.cDirecEmpresa=E.get(0).cDirecEmp;
            T.cCargo=E.get(0).cCargo;
            T.nSueldoBruto=String.valueOf( E.get(0).nSueldoBruto);
            SimpleDateFormat FF;
            FF=new SimpleDateFormat("dd/MM/yyyy");
            if (E.get(0).dFechaIngEmp!=null){
                T.dFechaIngresoEmpresa=FF.format(E.get(0).dFechaIngEmp);
            }
            T.cUser=G.sUser;
            T.cLatitud=String.valueOf(E.get(0).nLatitud);
            T.cLong=String.valueOf(E.get(0).nLongitud);
            T.nActualizadoNeg=E.get(0).nActualizado;

            //tasaciones
            TZ=appDatabase.GetTasacionDAO().ListaTasacion(S.get(0).cDoc);

            int i,j;

            T.oTasacion= new ArrayList<dTasacion>();
            dTasacion TZ1;
            dTasacionimagenes TZ1I;

            for(i=0;i<=TZ.size()-1;i++){
                TZ1= new dTasacion ();
                TZ1.nID=TZ.get(i).nID;
                TZ1.cDoc=TZ.get(i).cDoc;
                TZ1.nCodFamilia=TZ.get(i).nCodFamilia;
                TZ1.cNomFamilia=TZ.get(i).cNomFamilia;
                TZ1.nCodMarca=TZ.get(i).nCodMarca;
                TZ1.cNomMarca=TZ.get(i).cNomMarca;
                TZ1.nCodModelo=TZ.get(i).nCodModelo;
                TZ1.cNomModelo=TZ.get(i).cNomModelo;
                TZ1.nMontoTasado=TZ.get(i).nMontoTasado;
                TZ1.dFechareg=TZ.get(i).dFechareg;
                TZ1.nEnviado=TZ.get(i).nEnviado;
                TZ1.cUser=TZ.get(i).cUser;

                TZI=appDatabase.GetTasacionimagenesDAO().ListaTasacionImagenes(S.get(0).cDoc,TZ1.nID);
                TZ1.oImagenes=new ArrayList<dTasacionimagenes>();
                for(j=0;j<=TZI.size()-1;j++){

                    TZ1I= new dTasacionimagenes();
                    TZ1I.nIDtasacion=TZI.get(j).nIDtasacion;
                    TZ1I.cDoc=TZI.get(j).cDoc;
                    TZ1I.cCodTipo=TZI.get(j).cCodTipo;
                    TZ1I.nImagen=TZI.get(j).nImagen;
                    TZ1I.nEnviado=TZI.get(j).nEnviado;
                    TZ1I.dFechareg=TZI.get(j).dFechareg;

                    TZ1.oImagenes.add(TZ1I);
                }

                T.oTasacion.add(TZ1);

            }



            //Datos de Solicitud
            T.nPrestamo=String.valueOf(S.get(0).nPrestamo);
            T.nNumCuotas=String.valueOf(S.get(0).nNumCuotas);
            T.cCodUsuAna=String.valueOf(S.get(0).cCodUsuAna);
            T.nMontoCuota=String.valueOf(S.get(0).nMontoCuota);
            T.pnTipoPlazo=String.valueOf(S.get(0).nTipoPlazo);
            T.psFechaPago=S.get(0).sFechaPago;


            restService_Pagos= new RestService();
            CC_Pagos= new inNegocio();

            CC_Pagos.nSolicitud=29;
            CC_Pagos.sToken="";
            CC_Pagos.sCodUsu=G.GetUser();
            CC_Pagos.oSolicitudPyme=T;
            CC_Pagos.cDoc=S.get(0).cDoc;

            Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
            appDatabase.GetSolicitudDAO().MarcarEnviado(CC_Pagos.cDoc,1);
            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    String S;
                    DateFormat df;

                    S=response.body().sRespuesta;
                    oNegResp_Pagos=response.body();

                    appDatabase.GetSolicitudDAO().ActualizarComoEnviado(CC_Pagos.cDoc,oNegResp_Pagos.nResultado,oNegResp_Pagos.sRespuesta);

                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {

                    //appDatabase.GetSolicitudDAO().MarcarEnviado(CC_Pagos.cDoc,0);
                    appDatabase.GetSolicitudDAO().ActualizarComoEnviado(CC_Pagos.cDoc,0,"Error, Vuelva a Enviar");
                    if (t instanceof IOException){

                        Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                        Toast.makeText(menumain.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show(); }

                }
            });


        }


    }

    public void EnviaVerificaciones(){

        dVerificacion T;
        T= new dVerificacion();

        List<eVerificacion> V;
        List<eVerificacionFotos> VF;

        appDatabase = AppDatabas.getIntance(menumain.this);
        V=appDatabase.GetVerificacionDAO().ListaVerificacionPorEnviar();
        if (V.size()>0){

            VF=appDatabase.GetVerificacionFotosDAO().Listaverificacionfotos(V.get(0).cDoc);


            //Persona
            T.cDoc=V.get(0).cDoc;
            T.cComentario=V.get(0).cComentario;
            T.cReferencia1=V.get(0).cReferencia1;
            T.cReferencia2=V.get(0).cReferencia2;
            T.cReferencia3=V.get(0).cReferencia3;
            T.cUser=V.get(0).cUser;
            T.dFechaReg=V.get(0).dFechaReg;
            T.nCodCred=V.get(0).nCodCred;
            T.nLatDom=V.get(0).nLatDom;
            T.nLonDom=V.get(0).nLonDom;
            T.oImagenes= new ArrayList<dVerificacionimagenes>();

            int i;
            dVerificacionimagenes oVI;

            for(i=0;i<=VF.size()-1;i++){
                oVI= new dVerificacionimagenes();
                oVI.cDoc=VF.get(i).cDoc;
                oVI.nID=VF.get(i).nID;
                oVI.nImagen=VF.get(i).nImagen;

                T.oImagenes.add(oVI);

            }




            restService_Pagos= new RestService();
            CC_Pagos= new inNegocio();

            CC_Pagos.nSolicitud=30;
            CC_Pagos.sToken="";
            CC_Pagos.sCodUsu=G.GetUser();
            CC_Pagos.oVerificacion=T;
            CC_Pagos.cDoc=V.get(0).cDoc;

            Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
            appDatabase.GetVerificacionDAO().MarcarEnviado(V.get(0).cDoc,1);
            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    String S;
                    DateFormat df;

                    S=response.body().sRespuesta;
                    oNegResp_Pagos=response.body();

                    appDatabase.GetVerificacionDAO().ActualizarComoEnviado(CC_Pagos.cDoc,oNegResp_Pagos.nResultado,oNegResp_Pagos.sRespuesta);

                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {

                    //appDatabase.GetVerificacionDAO().MarcarEnviado(CC_Pagos.cDoc,0);
                    appDatabase.GetVerificacionDAO().ActualizarComoEnviado(CC_Pagos.cDoc,0,"Error, Vuelva a Enviar");
                    if (t instanceof IOException){

                        Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                        Toast.makeText(menumain.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show(); }

                }
            });


        }


    }

    public void EnviaDesembolsos(){

        dDesembolso T;
        T= new dDesembolso();

        List<eCreditosXDesemb> V;

        appDatabase = AppDatabas.getIntance(menumain.this);
        V=appDatabase.GetCreditosXDesembDAO().ListaDesemboslsoPorEnviar();

        if (V.size()>0){


            T.psCodage=String.valueOf(V.get(0).nCodAge).trim();
            T.psCodcred=String.valueOf(V.get(0).nCodCred).trim();
            T.psCodUsu=G.sUser;


            restService_Pagos= new RestService();
            CC_Pagos= new inNegocio();

            CC_Pagos.nSolicitud=31;
            CC_Pagos.sToken="";
            CC_Pagos.sCodUsu=G.GetUser();
            CC_Pagos.oDesembolso=T;
            CC_Pagos.cDoc=V.get(0).cDoc;

            Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
            appDatabase.GetCreditosXDesembDAO().MarcarEnviado(V.get(0).cDoc,1);
            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    String S;
                    DateFormat df;

                    S=response.body().sRespuesta;
                    oNegResp_Pagos=response.body();

                    appDatabase.GetCreditosXDesembDAO().ActualizarComoEnviado(CC_Pagos.cDoc,oNegResp_Pagos.nResultado,oNegResp_Pagos.sRespuesta);

                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {

                    //appDatabase.GetCreditosXDesembDAO().MarcarEnviado(CC_Pagos.cDoc,0);
                    appDatabase.GetCreditosXDesembDAO().ActualizarComoEnviado(CC_Pagos.cDoc,0,"Error, Vuelva a Enviar");
                    if (t instanceof IOException){

                        Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                        Toast.makeText(menumain.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show(); }

                }
            });


        }


    }

    public void IniciarTimerBandejaSalidaPagos(){


        if(timerBandejaSalidaPagos != null){
            timerBandejaSalidaPagos.cancel();
        }
        timerBandejaSalidaPagos = new Timer();
        MitareaBandejaSalidaPagos= new TimerTask() {
            @Override
            public void run() {


                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{


                            EnviaPagos();

                        } catch (Exception e) {

                            Toast.makeText(menumain.this, e.getMessage(), Toast.LENGTH_LONG).show();
                            Log.e("ERROR", e.getMessage());
                        }


                    }});
            }
        };

        //singleshot delay 10000 ms
        timerBandejaSalidaPagos.schedule(MitareaBandejaSalidaPagos, 20000,20000);

    }

    public void IniciarTimer(){


        if(timer != null){
            timer.cancel();
        }
        timer = new Timer();
        Mitarea= new TimerTask() {
            @Override
            public void run() {

                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        try{
                            locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

                            if (ActivityCompat.checkSelfPermission(menumain.this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(menumain.this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                                ActivityCompat.requestPermissions( menumain.this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, 1001);
                                Toast.makeText(getApplicationContext(), "Encender el GPS", Toast.LENGTH_LONG).show();
                                finish();

                            }


                            Criteria criteria = new Criteria();
                            criteria.setAccuracy(Criteria.ACCURACY_FINE);
                            criteria.setAltitudeRequired(false);
                            criteria.setBearingRequired(false);
                            criteria.setCostAllowed(true);
                            criteria.setPowerRequirement(Criteria.POWER_LOW);

                            String provider = locationManager.getBestProvider(criteria, true);

                            locationManager.requestLocationUpdates(provider,20000, 10, menumain.this);

                            Location location= locationManager.getLastKnownLocation(provider);

                            try{
                                Latitud=location.getLatitude();
                            }catch (Exception e) {
                                Latitud=0.0;
                            }
                            try{
                                Longitud=location.getLongitude();
                            }catch (Exception e) {
                                Longitud=0.0;
                            }

                            if (Latitud==0.0 && Longitud==0.0){
                                //Registra Ubicacion
                                locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,20000, 10, menumain.this);

                                location= locationManager.getLastKnownLocation(provider);

                                try{
                                    Latitud=location.getLatitude();
                                }catch (Exception e) {
                                    Latitud=0.0;
                                }
                                try{
                                    Longitud=location.getLongitude();
                                }catch (Exception e) {
                                    Longitud=0.0;
                                }

                                if (Latitud==0.0 && Longitud==0.0){
                                    locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER,20000, 10, menumain.this);

                                    location= locationManager.getLastKnownLocation(provider);

                                    try{
                                        Latitud=location.getLatitude();
                                    }catch (Exception e) {
                                        Latitud=0.0;
                                    }
                                    try{
                                        Longitud=location.getLongitude();
                                    }catch (Exception e) {
                                        Longitud=0.0;
                                    }

                                }

                            }
                            if (Latitud!=0.0 && Longitud!=0.0){
                                RegistraGPS();
                                //Toast.makeText(getApplicationContext(), "Capturó GPS", Toast.LENGTH_LONG).show();

                            }


                        } catch (Exception e) {

                            Toast.makeText(menumain.this, e.getMessage(), Toast.LENGTH_LONG).show();

                        }


                    }});
            }
        };

        //singleshot delay 1000 ms
        timer.schedule(Mitarea, 60000,60000);

    }

    public LocationManager locationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menumain);

        appDatabase = AppDatabas.getIntance(menumain.this);

        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        //Carga Base de Datos Local
        RecuperaDatosBandejaVerificacion();
        LanzaCallVerificacion();
        ValidaUsuarioAprobador();
        RecuperaBandejaDesembolsos();
        LanzaDesembolsos();
        //RecuperaDatosBandejaAprobacion();

        //INICIA TIMER DE GEOLOCALIZACION
        IniciarTimer();
        IniciarTimerBandejaSalidaPagos();
        IniciarTimerBandejaSalidaSolPyme();
        IniciarTimerBandejaVerificacion();
        //IniciarTimerBandejaAprobacion();
        IniciarTimerBandejaDesembolsos();

        //IniciarTimerBandejaSalidaSolConsumo();
        //IniciarTimerBandejaSalidaSolempenio();

        try{
            locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                final AlertDialog.Builder dialog = new AlertDialog.Builder(this);
                dialog.setTitle("Habilitar Localizacion")
                        .setMessage("Su ubicación esta desactivada.\npor favor active su ubicación " +
                                "usa esta app")
                        .setPositiveButton("Configuración de ubicación", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                Intent myIntent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                                startActivity(myIntent);
                                finish();
                            }
                        })
                        .setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                finish();
                            }
                        });
                dialog.show();
            }

            Criteria criteria = new Criteria();
            criteria.setAccuracy(Criteria.ACCURACY_FINE);
            criteria.setAltitudeRequired(false);
            criteria.setBearingRequired(false);
            criteria.setCostAllowed(true);
            criteria.setPowerRequirement(Criteria.POWER_LOW);
            String provider = locationManager.getBestProvider(criteria, true);

            locationManager.requestLocationUpdates(provider,
                    20000, 10, this);


        } catch (Exception e) {

        }

    }

    public void EjecutaCierreOperaciones(){

        appDatabase = AppDatabas.getIntance(menumain.this);

        int nNumOperPorSalir;
        nNumOperPorSalir=appDatabase.GetKardexpagoDAO().NumeroPagosPorSalir(G.sUser);

        if (nNumOperPorSalir>0 ){
            Toast.makeText(menumain.this,"No se puede Cerrar Operaciones porque Existen Pagos en la Bandeja de Salida, Por favor Revisar",Toast.LENGTH_SHORT).show();
            return;
        }

        nNumOperPorSalir=appDatabase.GetCreditosXDesembDAO().nNumbandejasalida();

        if (nNumOperPorSalir>0 ){
            Toast.makeText(menumain.this,"No se puede Cerrar Operaciones porque Existen Desembolsos en la Bandeja de Salida, Por favor Revisar",Toast.LENGTH_SHORT).show();
            return;
        }



        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=32;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();

        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                appDatabase.GetUsuarioDAO().CierreOperaciones(G.sUser);

                if (oNegResp_Pagos.nResultado==1){

                    appDatabase.GetPagoDAO().TruncateTable();
                    appDatabase.GetCalendarioPagoDAO().TruncateTable();
                    appDatabase.GetKardexpagoDAO().TruncateTable();

                }

                Toast.makeText(menumain.this,oNegResp_Pagos.sRespuesta,Toast.LENGTH_SHORT).show();

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (t instanceof IOException){
                    Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(menumain.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });


    }
    public void CierreDeOperaciones(View v){


        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Proceder a Realizar el Cierre de Operaciones, luego de este proceso no se podrá realizar Ninguna Operación, Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something

                        EjecutaCierreOperaciones();

                    }
                })
                .setNegativeButton("No", null)						//Do nothing on no
                .show();



    }

    public void LlamaSincronizar(View view){



        Intent intent = new Intent(this, sincronizando.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);


    }

    public void LlamaMenuAsesor(View view){


        Intent intent = new Intent(this, menu2.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);

    }

    public void LlamaMenuPromotor(View view){
        /*
        Intent intent = new Intent(this, menupromotor.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
        */
        Intent intent = new Intent(this, menusolicitud.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);


    }

    public void LlamaMenuSupervisor(View view){
        Intent intent = new Intent(this, menusupervisor.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);

    }

    public void LlamaVerificador(View view){
        Intent intent = new Intent(this, menuverificador.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);

    }

    public void LlamaMenuAdministrador(View view){
        Intent intent = new Intent(this, menuadministrador.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
    }

    public void LlamaMenuGerencia(View view){
        Intent intent = new Intent(this, menugerencia.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
    }

    public void LlamaOperacionesEspeciales(View view){
        Intent intent = new Intent(this, menuoperespeciales.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
    }

    public void LlamaCambioClave(View view){
        Intent intent = new Intent(this, CambioClave2.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaMarcadoAsistencia(View view){
        Intent intent = new Intent(this, marcadoasistencia.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);


        //Intent intent = new Intent(this, DemoPrint.class);
        //startActivity(intent);

    }

    public void LlamaChatClientes(View view){
        Intent intent = new Intent(this, ListaCabeceraChat2.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void DetenerTimer(){

        if (timer!=null){
            timer.cancel();
            timer = null;
        }

    }

    @Override
    protected void onStart() {
        super.onStart();

        //IniciarTimer();

    }

    @Override
    protected void onPause() {
        super.onPause();

        //DetenerTimer();

    }


    public void ValidaChats(){

        /*

        final String Metodo = "ValidaChatNOLeidos";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/ValidaChatNOLeidos";


        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psUsuario", G.GetUser()); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            //CARGA DATA
            String sData;
            sData=obj1.getProperty(0).toString();

            if (sData.compareTo("0")!=0) {

                toSpeak = sData;
                //t1.speak(toSpeak, TextToSpeech.QUEUE_FLUSH, null);

                if (nSonido==0){
                    MediaPlayer mp = MediaPlayer.create(this, R.raw.msjnuevo);
                    mp.start();
                    nSonido=1;

                }


            }else{

                toSpeak="";
                nSonido=0;
            }

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        */
    }


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            new AlertDialog.Builder(this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Salir de la Aplicacion")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            menumain.this.finish();
                        }
                    })
                    .show();

            // Si el listener devuelve true, significa que el evento esta procesado, y nadie debe hacer nada mas
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }

    public void RegistraGPS(){


        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=21;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.nLatitud=Latitud;
        CC.nLongitud=Longitud;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){


                    Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();

                }

            }
        });

    }

    public void EnviaPagos(){


        T= new dTransacPago();

        List<eKardexpago> K;

        appDatabase = AppDatabas.getIntance(menumain.this);
        K=appDatabase.GetKardexpagoDAO().LIstaPagoporenviar(G.sUser.toUpperCase());

        if (K.size()>0){
            T.nId=K.get(0).nID;
            T.cUser=G.sUser;
            T.psMetLiquid="GMIC";
            T.sCodAge=String.valueOf(K.get(0).nCodAge).trim();
            T.sCodCred=String.valueOf(K.get(0).nCodCred).trim();
            T.sLat=String.valueOf(K.get(0).nLatitud).trim();
            T.sLong=String.valueOf(K.get(0).nLongitud).trim();
            T.sMontoPago=String.valueOf(K.get(0).nMonto).trim();

            restService_Pagos= new RestService();
            CC_Pagos= new inNegocio();

            CC_Pagos.nSolicitud=24;
            CC_Pagos.sToken="";
            CC_Pagos.sCodUsu=G.GetUser();
            CC_Pagos.TranPago=T;

            Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);

            appDatabase.GetKardexpagoDAO().UpdatePago(Integer.valueOf(T.sCodCred), T.nId, 1, "Procesando",0);

            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    String S;
                    DateFormat df;

                    S=response.body().sRespuesta;
                    oNegResp_Pagos=response.body();

                    if (oNegResp_Pagos.nResultado==1) {
                        appDatabase.GetKardexpagoDAO().UpdatePago(Integer.valueOf(oNegResp_Pagos.TranPago.sCodCred), oNegResp_Pagos.TranPago.nId, 1, oNegResp_Pagos.sRespuesta,1);
                    }else{
                        appDatabase.GetKardexpagoDAO().UpdatePago(Integer.valueOf(oNegResp_Pagos.TranPago.sCodCred), oNegResp_Pagos.TranPago.nId, 1, oNegResp_Pagos.sRespuesta,-1);
                    }
                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {

                    appDatabase = AppDatabas.getIntance(menumain.this);
                    if (t instanceof IOException){

                        appDatabase.GetKardexpagoDAO().UpdatePago(Integer.valueOf(T.sCodCred), T.nId, 0, "No hay conexion a Internet",-1);
                        Toast.makeText(menumain.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    }
                    else{

                        appDatabase.GetKardexpagoDAO().UpdatePago(Integer.valueOf(T.sCodCred), T.nId, 0, t.getMessage(),-1);

                        Toast.makeText(menumain.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    }

                }
            });
        }

    }


    @Override
    public void onLocationChanged(Location location) {
        //Toast.makeText(getApplicationContext(), "Capturó Evento GPS", Toast.LENGTH_LONG).show();
        Latitud=location.getLatitude();
        Longitud=location.getLongitude();

        //Registra Ubicacion
        RegistraGPS();

    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {

    }

    @Override
    public void onProviderDisabled(String provider) {

        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
        startActivity(intent);
        Toast.makeText(getBaseContext(), "Gps Esta Apagado!! la Aplicacion se CERRARÁ, puede ocacionar problemas con la Aplicacion por favor encienda el GPS ",
                Toast.LENGTH_SHORT).show();

        System.exit(0);


    }

    public void LlamaConsultaDocumento(View view){
        Intent intent = new Intent(this, ConsultaDocumento.class);
        intent.putExtra("DatosGlobales", G);
        intent.putExtra("sdoc", "");
        intent.putExtra("bConsultaParam", false);
        startActivity(intent);
    }

    public void LlamaConsultaCliente(View view){
        Intent intent = new Intent(this, consultacliente.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaRegistroHuella(View view){
        Intent intent = new Intent(this, RegistroHuella.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }
}
