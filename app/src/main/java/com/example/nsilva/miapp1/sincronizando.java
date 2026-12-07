package com.example.nsilva.miapp1;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.database.GrupoComunalRepositorio;
import com.example.nsilva.miapp1.entidad.eAmpliaciones;
import com.example.nsilva.miapp1.entidad.eArticuloFamilia;
import com.example.nsilva.miapp1.entidad.eArticuloMarcas;
import com.example.nsilva.miapp1.entidad.eArticuloModelo;
import com.example.nsilva.miapp1.entidad.eCalendarioPago;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eClientesInactivos;
import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.eNegocioEntidades;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.eNegocioRubros;
import com.example.nsilva.miapp1.entidad.ePago;
import com.example.nsilva.miapp1.entidad.ePagogrupalcabecera;
import com.example.nsilva.miapp1.entidad.ePagogrupalcabeceraDetalle;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eTarifarioAgencia;
import com.example.nsilva.miapp1.entidad.eTarifarioGrupal;
import com.example.nsilva.miapp1.entidad.eTarifarioMicro;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroJuniorSemanal;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroSemanal;
import com.example.nsilva.miapp1.entidad.eUsuario;
import com.example.nsilva.miapp1.entidad.eVerificacion;
import com.example.nsilva.miapp1.entidad.eZona;
import com.example.nsilva.miapp1.entidad.vListaClientesPorVerificarFotos;
import com.example.nsilva.miapp1.service.FotoVerificacionAdapter;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;

public class sincronizando extends AppCompatActivity {
    ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    Context context;

    ProgressBar prgcatal;
    ProgressBar prgzonas;
    ProgressBar prgdatos;
    ProgressBar prgcar;
    ProgressBar prgverif;
    ProgressBar prgdesem;
    ProgressBar prginactivos;

    TextView lblprogcat;
    TextView lblprogzonas;
    TextView lblprogdatos;
    TextView lblprgcar;
    TextView lblprgverif;
    TextView lblprgdesem;
    TextView lblprginactivos;

    TaskProgressBar MyProg;

    Boolean bImportarZonas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sincronizando);

        context=this;
        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        lblprogcat= (TextView)findViewById(R.id.lblprogcat);
        lblprogzonas= (TextView)findViewById(R.id.lblprogzonas);
        lblprogdatos= (TextView)findViewById(R.id.lblprogdatos);
        lblprgcar= (TextView)findViewById(R.id.lblprgcar);
        lblprgverif= (TextView)findViewById(R.id.lblprgverif);
        lblprgdesem= (TextView)findViewById(R.id.lblprgdesem);
        lblprginactivos= (TextView)findViewById(R.id.lblprginactivos);

        prgcatal = (ProgressBar)findViewById(R.id.prgcatal);
        prgzonas = (ProgressBar)findViewById(R.id.prgzonas);
        prgdatos = (ProgressBar)findViewById(R.id.prgdatos);
        prgcar = (ProgressBar)findViewById(R.id.prgcar);
        prgverif = (ProgressBar)findViewById(R.id.prgverif);
        prgdesem = (ProgressBar)findViewById(R.id.prgdesem);
        prginactivos = (ProgressBar)findViewById(R.id.prginactivos);



    }

    boolean ValidaCierre(){

        List<eUsuario> U;
        appDatabase = AppDatabas.getIntance(this);
        U=appDatabase.GetUsuarioDAO().LIstaUsuario(G.sUser);

        Calendar calendario = Calendar.getInstance();
        int hora;
        hora =calendario.get(Calendar.HOUR_OF_DAY);

        if(hora>G.nHoraFin || hora<G.nHoraIni){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
            builder.setMessage("NO SE PUEDE SINCRONIZAR DESPUES DE LAS " + String.valueOf(G.nHoraFin) + ", NI ANTES DE " + String.valueOf(G.nHoraIni))
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            androidx.appcompat.app.AlertDialog alert = builder.create();
            alert.show();

            return  false;
        }
        if(U.size()>0) {
            if (U.get(0).nCierre == 1) {
                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
                builder.setMessage("NO SE PUEDEN SINCRONIZAR DESPUES DE HABER CERRADO SUS OPERACIONES")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                androidx.appcompat.app.AlertDialog alert = builder.create();
                alert.show();

                return false;

            }
        }
        return  true;

    }

    public void IniciaImportarDatos(){


        try{

            if (!ValidaCierre()){
                return;
            }

            appDatabase = AppDatabas.getIntance(sincronizando.this);

            int nNumOperPorSalir;
            nNumOperPorSalir=appDatabase.GetKardexpagoDAO().NumeroPagosPorSalir(G.sUser);

            if (nNumOperPorSalir>0 ){
                Toast.makeText(sincronizando.this,"No se puede Cerrar Operaciones porque Existen Pagos en la Bandeja de Salida, Por favor Revisar",Toast.LENGTH_SHORT).show();
                return;
            }

            nNumOperPorSalir=appDatabase.GetCreditosXDesembDAO().nNumbandejasalida();

            if (nNumOperPorSalir>0 ){
                Toast.makeText(sincronizando.this,"No se puede Cerrar Operaciones porque Existen Desembolsos en la Bandeja de Salida, Por favor Revisar",Toast.LENGTH_SHORT).show();
                return;
            }

                    if(bImportarZonas){
                        appDatabase.GetZonaDAO().TruncateTable();
                    }


                    this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

                    // Las fotos se vuelcan a disco durante el parseo para evitar OutOfMemoryError
                    FotoVerificacionAdapter.limpiar(sincronizando.this);
                    restService = new RestService(sincronizando.this);
                    CC = new inNegocio();

                    CC.nSolicitud = 25;
                    CC.sToken = "";
                    CC.sCodUsu = G.sUser;

                    Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
                    Response.enqueue(new Callback<outNegocio>() {
                        @Override
                        public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                            String S;
                            DateFormat df;

                            if (!response.isSuccessful() || response.body() == null) {
                                if (sincronizando.this.pd != null) {
                                    sincronizando.this.pd.dismiss();
                                }
                                FotoVerificacionAdapter.limpiar(sincronizando.this);
                                Toast.makeText(sincronizando.this, "Error del servidor al sincronizar (código " + response.code() + ")", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            S = response.body().sRespuesta;
                            oNegResp = response.body();

                            appDatabase = AppDatabas.getIntance(sincronizando.this);
                            appDatabase.GetCatalogocodigosDAO().TruncateTable();
                            appDatabase.GetPersonaDAO().TruncateTable();
                            appDatabase.GetNegocioDAO().TruncateTable();
                            appDatabase.GetNegocioconsumoDAO().TruncateTable();
                            appDatabase.GetNegocioimagenDAO().TruncateTable();
                            //appDatabase.GetZonaDAO().TruncateTable();
                            appDatabase.GetPagoDAO().TruncateTable();
                            appDatabase.GetVerificacionDAO().TruncateTable();
                            appDatabase.GetVerificacionFotosDAO().TruncateTable();
                            appDatabase.GetCreditosXDesembDAO().TruncateTable();
                            appDatabase.GetClientesInactivosDAO().TruncateTable();
                            appDatabase.GetArticuloMarcasDAO().TruncateTable();
                            appDatabase.GetArticuloModeloDAO().TruncateTable();
                            appDatabase.GetArticulofamiliaDAO().TruncateTable();
                            appDatabase.GetSolicitudDAO().Truncatetable();
                            appDatabase.GetTasacionDAO().TruncateTable();
                            appDatabase.GetTasacionimagenesDAO().TruncateTable();
                            appDatabase.GetDepositosDAO().TruncateTable();
                            appDatabase.GetKardexpagoDAO().TruncateTable();
                            appDatabase.GetTarifarioagenciaDAO().TruncateTable();
                            appDatabase.GetTarifariomicroDAO().TruncateTable();
                            appDatabase.GetTarifarioMicroSemanalDAO().TruncateTable();
                            appDatabase.GetTarifarioMicroJuniorSemanalDAO().TruncateTable();
                            appDatabase.GetTarifarioGrupalDAO().TruncateTable();
                            appDatabase.GetAmpliacionesDAO().TruncateTable();
                            appDatabase.GetRecordclienteDAO().TruncateTable();
                            appDatabase.GetPagogrupalcabDAO().TruncateTable();
                            appDatabase.GetPagogrupalcabeceraDetalleDAO().TruncateTable();
                            // mdipas diciembre
                            appDatabase.GetNegociosEntidadesDAO().TruncateTable();
                            appDatabase.GetNegociosRubrosDAO().TruncateTable();
                            // Grupos comunales offline (cabecera + socios + cargos)
                            GrupoComunalRepositorio.truncar(appDatabase);
                            //

                            if (sincronizando.this.pd != null) {
                                sincronizando.this.pd.dismiss();
                            }

                            MyProg=new TaskProgressBar();
                            MyProg.execute("tarea 1");

                        }

                        @Override
                        public void onFailure(Call<outNegocio> call, Throwable t) {

                            if (t instanceof IOException) {


                                Toast.makeText(sincronizando.this, "No hay conexion a Internet", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(sincronizando.this, String.valueOf(t.getMessage()), Toast.LENGTH_SHORT).show();
                            }
                            if (sincronizando.this.pd != null) {
                                sincronizando.this.pd.dismiss();
                            }
                            FotoVerificacionAdapter.limpiar(sincronizando.this);
                        }
                    });


    } catch (Exception e) {

            Toast.makeText(sincronizando.this, e.getMessage(), Toast.LENGTH_SHORT).show();

    }

}

    public void ImportarDatos(View v) {

        try {

            appDatabase = AppDatabas.getIntance(sincronizando.this);
            List<eZona> Z;
            Z=appDatabase.GetZonaDAO().ListaDepartamentos();
            bImportarZonas=false;
            int nDias;
            Date dFechaHoy;
            dFechaHoy=new Date();

            /*
            if (Z!=null) {
                if (Z.size()>0){
                nDias = (int) (dFechaHoy.getTime() - Z.get(0).dFechaReg.getTime()) / 86400000;
                if (nDias == 0) {
                    bImportarZonas = false;
                }
                }
            }
*/

            /*
            if (!bImportarZonas){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("En las Ultimas 24 horas ya se ha Realizado una sincronizacion de datos, tenga en cuenta que al sincronizar se perdera la informacion registrada anteriormente, verifique que no haya nada en su bandeja de Salida antes de Sincronizar, Desea Sincronizar de todas maneras?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something
                                bImportarZonas=true;
                                IniciaImportarDatos();

                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {

                                bImportarZonas=false;
                                //LlamaMenuMain();

                            }
                        })
                        .show();
            }else{
                IniciaImportarDatos();
            }

            */

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder
                    .setTitle("Atencion!!!")
                    .setMessage("Tenga en cuenta que al sincronizar se perdera la informacion registrada anteriormente, verifique que no haya nada en su bandeja de Salida antes de Sincronizar, Desea Sincronizar de todas maneras?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            //Yes button clicked, do something
                            //bImportarZonas=true;
                            bImportarZonas=false;
                            IniciaImportarDatos();

                        }
                    })
                    .setNegativeButton("No", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {

                            //bImportarZonas=false;
                            //LlamaMenuMain();

                        }
                    })
                    .show();


        } catch (Exception e) {
            String r;
            r = e.getMessage();
            r = r;
        }
    }

    public void ImportarDatosConZonas(View v) {



        try {

            appDatabase = AppDatabas.getIntance(sincronizando.this);
            List<eZona> Z;
            Z=appDatabase.GetZonaDAO().ListaDepartamentos();
            bImportarZonas=true;
            int nDias;
            Date dFechaHoy;
            dFechaHoy=new Date();

            /*
            if (Z!=null) {
                if (Z.size()>0){
                nDias = (int) (dFechaHoy.getTime() - Z.get(0).dFechaReg.getTime()) / 86400000;
                if (nDias == 0) {
                    bImportarZonas = false;
                }
                }
            }
*/

            /*
            if (!bImportarZonas){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("En las Ultimas 24 horas ya se ha Realizado una sincronizacion de datos, tenga en cuenta que al sincronizar se perdera la informacion registrada anteriormente, verifique que no haya nada en su bandeja de Salida antes de Sincronizar, Desea Sincronizar de todas maneras?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something
                                bImportarZonas=true;
                                IniciaImportarDatos();

                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {

                                bImportarZonas=false;
                                //LlamaMenuMain();

                            }
                        })
                        .show();
            }else{
                IniciaImportarDatos();
            }

            */

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Tenga en cuenta que al sincronizar se perdera la informacion registrada anteriormente, verifique que no haya nada en su bandeja de Salida antes de Sincronizar, Desea Sincronizar de todas maneras?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something
                                //bImportarZonas=true;
                                bImportarZonas=true;
                                IniciaImportarDatos();

                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {

                                //bImportarZonas=false;
                                //LlamaMenuMain();

                            }
                        })
                        .show();


        } catch (Exception e) {
            String r;
            r = e.getMessage();
            r = r;
        }
    }

    @Override
    protected void onDestroy() {
        if (pd != null && pd.isShowing()) {
            pd.dismiss();
        }
        super.onDestroy();
    }

    public void LlamaMenuMain(){

        Intent intent = new Intent(this, menumain.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);

    }

    private  class  TaskProgressBar extends AsyncTask<String, Integer, String> {

        private boolean bErrorGruposComunales = false;

        @Override
        protected String doInBackground(String... strings) {

            int i,j;
            float nTotal;
            float nCur;
            float A;
            float Cien;
            int N;
            int P;
            int nProc;
            Date dFechaHoy;
            dFechaHoy=new Date();

            appDatabase = AppDatabas.getIntance(sincronizando.this);

            //Carga Zonas
            if (bImportarZonas) {
                eZona oZona;
                N = oNegResp.oZonas.size();
                oZona = new eZona();
                for (i = 0; i <= oNegResp.oZonas.size() - 1; i++) {

                    oZona.bVisible = oNegResp.oZonas.get(i).bVisible;
                    oZona.cCodZona = oNegResp.oZonas.get(i).cCodZona;
                    oZona.cNomZona = oNegResp.oZonas.get(i).cNomZona;

                    appDatabase.GetZonaDAO().insert(oZona);

                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 4;
                    publishProgress(P, nProc);

                }
            }

            //Carga Negocio
            eNegocio oNeg;
            oNeg=new eNegocio();
            N=oNegResp.oNegocios.size();
            for (i = 0; i <= oNegResp.oNegocios.size() - 1; i++) {

                oNeg.cCodActEcon=oNegResp.oNegocios.get(i).cCodActEcon;
                oNeg.cCodDist=oNegResp.oNegocios.get(i).cCodDist;
                oNeg.cCodZona=oNegResp.oNegocios.get(i).cCodZona;
                oNeg.cDirecNeg=oNegResp.oNegocios.get(i).cDirecNeg;
                oNeg.cDoc=oNegResp.oNegocios.get(i).cDoc;
                oNeg.cRazonSocial=oNegResp.oNegocios.get(i).cRazonSocial;
                oNeg.cRefDirecNeg=oNegResp.oNegocios.get(i).cRefDirecNeg;
                oNeg.cUser="";
                oNeg.dFechaIniNeg=oNegResp.oNegocios.get(i).dFechaIniNeg;
                oNeg.dFechareg=oNegResp.oNegocios.get(i).dFechareg;
                oNeg.nGastosMensFam=oNegResp.oNegocios.get(i).nGastosMensFam;
                oNeg.nMontoVentasDiarias=oNegResp.oNegocios.get(i).nMontoVentasDiarias;
                oNeg.nNumTrab=oNegResp.oNegocios.get(i).nNumTrab;

                oNeg.nVentadialv=oNegResp.oNegocios.get(i).nVentadialv;
                oNeg.nVentadiasd=oNegResp.oNegocios.get(i).nVentadiasd;
                oNeg.nComprasSemanal=oNegResp.oNegocios.get(i).nComprasSemanal;
                oNeg.nCajaEfectivo=oNegResp.oNegocios.get(i).nCajaEfectivo;
                oNeg.nMontoInventario=oNegResp.oNegocios.get(i).nMontoInventario;
                oNeg.nGastoAlquiler=oNegResp.oNegocios.get(i).nGastoAlquiler;
                oNeg.nGastoFinanciero=oNegResp.oNegocios.get(i).nGastoFinanciero;
                oNeg.nGastoPrestamistas=oNegResp.oNegocios.get(i).nGastoPrestamistas;
                oNeg.nMontoInventario=oNegResp.oNegocios.get(i).nMontoInventario;

                // 2024
                oNeg.nMaquinYEquipos = oNegResp.oNegocios.get(i).nMaquinYEquipos;

                oNeg.nCodEval = oNegResp.oNegocios.get(i).nCodEval;

                oNeg.nMontoDBueno = oNegResp.oNegocios.get(i).nMontoDBueno;
                oNeg.nNroDBuenoSeman =  oNegResp.oNegocios.get(i).nNroDBuenoSeman;
                oNeg.nMontoDiaNormal = oNegResp.oNegocios.get(i).nMontoDiaNormal;
                oNeg.nOtrosIngresos = oNegResp.oNegocios.get(i).nOtrosIngresos;
                oNeg.cComentariosOtrosIngresos = oNegResp.oNegocios.get(i).cComentariosOtrosIngresos;
                //oNeg.nGastoAlquiler = 0.;
                oNeg.nMontoServicios = oNegResp.oNegocios.get(i).nMontoServicios;
                oNeg.nOtros = oNegResp.oNegocios.get(i).nCosOpeAlquiler;
                oNeg.nNroInformales = oNegResp.oNegocios.get(i).nNroInformales;
                oNeg.nMontoInformales = oNegResp.oNegocios.get(i).nMontoInformales;
                oNeg.nTrabajaConInformales = oNegResp.oNegocios.get(i).nTrabajaConInformales;
                oNeg.nNumHijos = oNegResp.oNegocios.get(i).nNumHijos;
                oNeg.nGasFamAlimentac = oNegResp.oNegocios.get(i).nGasFamAlimentac;
                oNeg.nGasFamTransporte = oNegResp.oNegocios.get(i).nGasFamTransporte;
                oNeg.nGasFamAlquiler = oNegResp.oNegocios.get(i).nGasFamAlquiler;
                oNeg.nGasFamServicios = oNegResp.oNegocios.get(i).nGasFamServicios;
                oNeg.cComentarios = oNegResp.oNegocios.get(i).cComentariosEval;

                oNeg.nGasFamOtros = oNegResp.oNegocios.get(i).nGasFamOtros;
                oNeg.nCosOpeTransp= oNegResp.oNegocios.get(i).nCosOpeTransp;
                oNeg.nUtilidadBrutaTotal= oNegResp.oNegocios.get(i).nUtilidadBrutaTotal;
                oNeg.nGastosNegocio= oNegResp.oNegocios.get(i).nGastosNegocio;
                oNeg.nGastosTotalFam= oNegResp.oNegocios.get(i).nGastosTotalFam;
                oNeg.nDeudasFinancieras= oNegResp.oNegocios.get(i).nDeudasFinancieras;
                oNeg.nUtilidadNetaTotal= oNegResp.oNegocios.get(i).nUtilidadNetaTotal;
                oNeg.nEndeudamientoMax= oNegResp.oNegocios.get(i).nEndeudamientoMax;
                oNeg.nAsumeCuotaDiaria= oNegResp.oNegocios.get(i).nAsumeCuotaDiaria;
                oNeg.nAsumeSemanal= oNegResp.oNegocios.get(i).nAsumeSemanal;
                oNeg.nAsumeCatorcenal= oNegResp.oNegocios.get(i).nAsumeCatorcenal;
                oNeg.nAsumeMensual= oNegResp.oNegocios.get(i).nAsumeMensual;
                oNeg.dFechaEvaluacion = oNegResp.oNegocios.get(i).dFechaEval;


                appDatabase.GetNegocioDAO().insert(oNeg);


                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Clientes Datos Basicos
            ePersona oPersona;
            N=oNegResp.oPersonas.size();
            oPersona = new ePersona();
            for (i = 0; i <= oNegResp.oPersonas.size() - 1; i++) {

                oPersona.cDoc = oNegResp.oPersonas.get(i).cDoc;
                oPersona.dFechaNac = oNegResp.oPersonas.get(i).dFechaNac;
                oPersona.cApellidos = oNegResp.oPersonas.get(i).cApellidos;
                oPersona.cApeMaterno = oNegResp.oPersonas.get(i).cApeMaterno;
                oPersona.cApeCasado = oNegResp.oPersonas.get(i).cApeCasado;
                oPersona.cNombres = oNegResp.oPersonas.get(i).cNombres;
                oPersona.nCodEstadoCiv = oNegResp.oPersonas.get(i).nCodEstadoCiv;
                oPersona.cDocConyuge = oNegResp.oPersonas.get(i).cDocConyuge;
                oPersona.cCodGenero = oNegResp.oPersonas.get(i).cCodGenero;
                oPersona.cMovil1 = oNegResp.oPersonas.get(i).cMovil1;
                oPersona.cMovil2 = oNegResp.oPersonas.get(i).cMovil2;
                oPersona.cTelefFijo = oNegResp.oPersonas.get(i).cTelefFijo;
                oPersona.cDirecDom = oNegResp.oPersonas.get(i).cDirecDom;
                oPersona.cDistritoDom = oNegResp.oPersonas.get(i).cDistritoDom;
                oPersona.cZonaDom = oNegResp.oPersonas.get(i).cZonaDom;
                oPersona.cRefDirDom = oNegResp.oPersonas.get(i).cRefDirDom;
                oPersona.cNomBanco = oNegResp.oPersonas.get(i).cNomBanco;
                oPersona.cNroCtaAho = oNegResp.oPersonas.get(i).cNroCtaAho;
                oPersona.nSaldoCap = oNegResp.oPersonas.get(i).nSaldoCap;
                oPersona.nCodCred = oNegResp.oPersonas.get(i).nCodCred;
                oPersona.cCategoria = oNegResp.oPersonas.get(i).cCategoria;
                oPersona.cNroCtaCCI = oNegResp.oPersonas.get(i).cNroCtaAhoCCI;
                oPersona.nCodBanco = oNegResp.oPersonas.get(i).ncodBanco;
                oPersona.cApePaterno = oNegResp.oPersonas.get(i).cApePaterno;

                appDatabase.GetPersonaDAO().insert(oPersona);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Pagos

                ePago oPago;
                eCalendarioPago oCalen;
                N = oNegResp.ListaPagosCredito.size();
                for (i = 0; i <= oNegResp.ListaPagosCredito.size() - 1; i++) {

                    oPago = new ePago();
                    oPago.dFechaData = dFechaHoy;
                    oPago.bPagadoHoy = false;
                    if (oNegResp.ListaPagosCredito.get(i).sAmpliacion.substring(0, 1).compareTo("S") == 0) {
                        oPago.nPorAmpliar = 1;
                    } else {
                        oPago.nPorAmpliar = 0;
                    }
                    oPago.nAmpliado = 0;
                    oPago.cCodUsuCob = oNegResp.ListaPagosCredito.get(i).cCodUsuCob;
                    oPago.cDireccionDom = oNegResp.ListaPagosCredito.get(i).cDireccionDom;
                    oPago.cDirecNeg = oNegResp.ListaPagosCredito.get(i).cDirecNeg;
                    oPago.cDoc = oNegResp.ListaPagosCredito.get(i).cDoc;
                    oPago.cMovil = oNegResp.ListaPagosCredito.get(i).cMovil;
                    oPago.cMovil2 = oNegResp.ListaPagosCredito.get(i).cMovil2;
                    oPago.cNomcliente = oNegResp.ListaPagosCredito.get(i).cNomcliente;
                    oPago.cRazonSocial = oNegResp.ListaPagosCredito.get(i).cRazonSocial;
                    oPago.cReferencia = oNegResp.ListaPagosCredito.get(i).cReferencia;
                    oPago.cZonaNegocio = oNegResp.ListaPagosCredito.get(i).cZonaNegocio;
                    oPago.cZonaPersona = oNegResp.ListaPagosCredito.get(i).cZonaPersona;
                    oPago.dFechaVenc = oNegResp.ListaPagosCredito.get(i).dFechaVenc;
                    oPago.nCodAge = oNegResp.ListaPagosCredito.get(i).nCodAge;
                    oPago.nCodCred = oNegResp.ListaPagosCredito.get(i).nCodCred;
                    oPago.nDeudaAtrasada = oNegResp.ListaPagosCredito.get(i).nDeudaAtrasada;
                    oPago.nDiasAtraso = oNegResp.ListaPagosCredito.get(i).nDiasAtraso;
                    oPago.nLatitud = oNegResp.ListaPagosCredito.get(i).nLatitud;
                    oPago.nLongitud = oNegResp.ListaPagosCredito.get(i).nLongitud;
                    oPago.nMonto = oNegResp.ListaPagosCredito.get(i).nMonto;
                    oPago.nPagopromedio = oNegResp.ListaPagosCredito.get(i).nPagopromedio;
                    oPago.nMontoCancelaCredito = oNegResp.ListaPagosCredito.get(i).nMontoCancelaCredito;
                    oPago.nMontoCancelaCuota = oNegResp.ListaPagosCredito.get(i).nMontoCancelaCuota;
                    oPago.nNroProxCuota = oNegResp.ListaPagosCredito.get(i).nNroProxCuota;
                    oPago.nPagoMinio = oNegResp.ListaPagosCredito.get(i).nPagoMinio;
                    oPago.nPrestamo = oNegResp.ListaPagosCredito.get(i).nPrestamo;
                    oPago.sAmpliacion = oNegResp.ListaPagosCredito.get(i).sAmpliacion;
                    oPago.UltFecCob = oNegResp.ListaPagosCredito.get(i).UltFecCob;

                    oPago.nCuotasTotales = oNegResp.ListaPagosCredito.get(i).nCuotasTotales;
                    oPago.nCuotasPagadas = oNegResp.ListaPagosCredito.get(i).nCuotasPagadas;
                    oPago.nCuotasPendientes = oNegResp.ListaPagosCredito.get(i).nCuotasPendientes;

                    oPago.nProd = oNegResp.ListaPagosCredito.get(i).nProd;
                    oPago.nCiclos = oNegResp.ListaPagosCredito.get(i).nCiclos;
                    oPago.cCategoria = oNegResp.ListaPagosCredito.get(i).cCategoria;
                    oPago.cCodUsuAnalista=oNegResp.ListaPagosCredito.get(i).cCodUsuAnalista;
                    oPago.nOrdenRuta=oNegResp.ListaPagosCredito.get(i).nOrdenRuta;
                    oPago.bPagadoHoy=oNegResp.ListaPagosCredito.get(i).bPagadoHoy;
                    oPago.nIDGrupo=oNegResp.ListaPagosCredito.get(i).nIDGrupo;

                    appDatabase.GetPagoDAO().insert(oPago);

                    for (j = 0; j <= oNegResp.ListaPagosCredito.get(i).getCalendario().size() - 1; j++) {
                        oCalen = new eCalendarioPago();
                        oCalen.nCapital = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nCapital;
                        oCalen.nCapPag = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nCapPag;
                        oCalen.nCodAge = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nCodAge;
                        oCalen.nCodCred = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nCodCred;
                        oCalen.nEstado = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nEstado;
                        oCalen.nIgv = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nIgv;
                        oCalen.nIgvPag = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nIgvPag;
                        oCalen.nInteres = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nInteres;
                        oCalen.nIntPag = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nIntPag;
                        oCalen.nNroCuota = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nNroCuota;
                        oCalen.dFechaVenc = oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).dFechaVenc;

                        appDatabase.GetCalendarioPagoDAO().insert(oCalen);

                    }

                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 1;
                    publishProgress(P, nProc);

                }

            //Carga Tarifario
            eTarifarioAgencia oTarifario;
            N=oNegResp.oTarifarioAgencia.size();
            oTarifario = new eTarifarioAgencia();
            for (i = 0; i <= oNegResp.oTarifarioAgencia.size() - 1; i++) {

                oTarifario.dFechaReg = dFechaHoy;
                oTarifario.nCodAge = oNegResp.oTarifarioAgencia.get(i).nCodAge;
                oTarifario.nMontoMax = oNegResp.oTarifarioAgencia.get(i).nMontoMax;
                oTarifario.nPlazoMas = oNegResp.oTarifarioAgencia.get(i).nPlazoMas;
                oTarifario.nProd = oNegResp.oTarifarioAgencia.get(i).nProd;
                oTarifario.nTasaComp = oNegResp.oTarifarioAgencia.get(i).nTasaComp;

                appDatabase.GetTarifarioagenciaDAO().insert(oTarifario);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Tarifario Categorias
            eTarifarioMicro oTarifarioMicro;
            N=oNegResp.oTarifarioMicro.size();
            oTarifarioMicro = new eTarifarioMicro();
            for (i = 0; i <= oNegResp.oTarifarioMicro.size() - 1; i++) {


                oTarifarioMicro.nCodAge = oNegResp.oTarifarioMicro.get(i).nCodAge;
                oTarifarioMicro.cCodCat = oNegResp.oTarifarioMicro.get(i).cCodCat;
                oTarifarioMicro.cDescripcion = oNegResp.oTarifarioMicro.get(i).cDescripcion;
                oTarifarioMicro.nPretamoIni = oNegResp.oTarifarioMicro.get(i).nPretamoIni;
                oTarifarioMicro.nPrestamoFin = oNegResp.oTarifarioMicro.get(i).nPrestamoFin;
                oTarifarioMicro.nTasaCompNeto = oNegResp.oTarifarioMicro.get(i).nTasaCompNeto;
                oTarifarioMicro.nTasaComp = oNegResp.oTarifarioMicro.get(i).nTasaComp;
                oTarifarioMicro.nCuotasMin = oNegResp.oTarifarioMicro.get(i).nCuotasMin;
                oTarifarioMicro.nCuotasMax = oNegResp.oTarifarioMicro.get(i).nCuotasMax;
                oTarifarioMicro.nProd = oNegResp.oTarifarioMicro.get(i).nProd;

                appDatabase.GetTarifariomicroDAO().insert(oTarifarioMicro);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Tarifario Categorias Semanal
            eTarifarioMicroSemanal oTarifarioMicroSemanal;
            N=oNegResp.oTarifarioMicroSemanal.size();
            oTarifarioMicroSemanal = new eTarifarioMicroSemanal();
            for (i = 0; i <= oNegResp.oTarifarioMicroSemanal.size() - 1; i++) {

                oTarifarioMicroSemanal.nCodAge = oNegResp.oTarifarioMicroSemanal.get(i).nCodAge;
                oTarifarioMicroSemanal.cCodCat = oNegResp.oTarifarioMicroSemanal.get(i).cCodCat;
                oTarifarioMicroSemanal.cDescripcion = oNegResp.oTarifarioMicroSemanal.get(i).cDescripcion;
                oTarifarioMicroSemanal.nPretamoIni = oNegResp.oTarifarioMicroSemanal.get(i).nPretamoIni;
                oTarifarioMicroSemanal.nPrestamoFin = oNegResp.oTarifarioMicroSemanal.get(i).nPrestamoFin;
                oTarifarioMicroSemanal.nTasaCompNeto = oNegResp.oTarifarioMicroSemanal.get(i).nTasaCompNeto;
                oTarifarioMicroSemanal.nTasaComp = oNegResp.oTarifarioMicroSemanal.get(i).nTasaComp;
                oTarifarioMicroSemanal.nCuotasMin = oNegResp.oTarifarioMicroSemanal.get(i).nCuotasMin;
                oTarifarioMicroSemanal.nCuotasMax = oNegResp.oTarifarioMicroSemanal.get(i).nCuotasMax;

                appDatabase.GetTarifarioMicroSemanalDAO().insert(oTarifarioMicroSemanal);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Tarifario Categorias Junior Semanal
            eTarifarioMicroJuniorSemanal oTarifarioMicroJuniorSemanal;
            N=oNegResp.oTarifarioMicroJuniorSemanal.size();
            oTarifarioMicroJuniorSemanal = new eTarifarioMicroJuniorSemanal();
            for (i = 0; i <= oNegResp.oTarifarioMicroJuniorSemanal.size() - 1; i++) {

                oTarifarioMicroJuniorSemanal.nCodAge = oNegResp.oTarifarioMicroJuniorSemanal.get(i).nCodAge;
                oTarifarioMicroJuniorSemanal.cCodCat = oNegResp.oTarifarioMicroJuniorSemanal.get(i).cCodCat;
                oTarifarioMicroJuniorSemanal.cDescripcion = oNegResp.oTarifarioMicroJuniorSemanal.get(i).cDescripcion;
                oTarifarioMicroJuniorSemanal.nPretamoIni = oNegResp.oTarifarioMicroJuniorSemanal.get(i).nPretamoIni;
                oTarifarioMicroJuniorSemanal.nPrestamoFin = oNegResp.oTarifarioMicroJuniorSemanal.get(i).nPrestamoFin;
                oTarifarioMicroJuniorSemanal.nTasaCompNeto = oNegResp.oTarifarioMicroJuniorSemanal.get(i).nTasaCompNeto;
                oTarifarioMicroJuniorSemanal.nTasaComp = oNegResp.oTarifarioMicroJuniorSemanal.get(i).nTasaComp;
                oTarifarioMicroJuniorSemanal.nCuotasMin = oNegResp.oTarifarioMicroJuniorSemanal.get(i).nCuotasMin;
                oTarifarioMicroJuniorSemanal.nCuotasMax = oNegResp.oTarifarioMicroJuniorSemanal.get(i).nCuotasMax;

                appDatabase.GetTarifarioMicroJuniorSemanalDAO().insert(oTarifarioMicroJuniorSemanal);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Tarifario Grupal
            eTarifarioGrupal oTarifarioGrupal;
            N=oNegResp.oTarifarioGrupal.size();
            oTarifarioGrupal = new eTarifarioGrupal();
            for (i = 0; i <= oNegResp.oTarifarioGrupal.size() - 1; i++) {


                oTarifarioGrupal.nCodAge = oNegResp.oTarifarioGrupal.get(i).nCodAge;
                oTarifarioGrupal.cCodCat = oNegResp.oTarifarioGrupal.get(i).cCodCat;
                oTarifarioGrupal.cDescripcion = oNegResp.oTarifarioGrupal.get(i).cDescripcion;
                oTarifarioGrupal.nPretamoIni = oNegResp.oTarifarioGrupal.get(i).nPretamoIni;
                oTarifarioGrupal.nPrestamoFin = oNegResp.oTarifarioGrupal.get(i).nPrestamoFin;
                oTarifarioGrupal.nTasaCompNeto = oNegResp.oTarifarioGrupal.get(i).nTasaCompNeto;
                oTarifarioGrupal.nTasaComp = oNegResp.oTarifarioGrupal.get(i).nTasaComp;

                appDatabase.GetTarifarioGrupalDAO().insert(oTarifarioGrupal);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Familias
            eArticuloFamilia ArticuloFamilia;
            N=oNegResp.oListaArticuloFamilia.size();
            ArticuloFamilia = new eArticuloFamilia();
            for (i = 0; i <= oNegResp.oListaArticuloFamilia.size() - 1; i++) {

                ArticuloFamilia.nIDFam=oNegResp.oListaArticuloFamilia.get(i).nID;
                ArticuloFamilia.cNomFamilia=oNegResp.oListaArticuloFamilia.get(i).cNomFamilia;
                ArticuloFamilia.bEliminado=oNegResp.oListaArticuloFamilia.get(i).bEliminado;

                appDatabase.GetArticulofamiliaDAO().insert(ArticuloFamilia);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Marcas
            eArticuloMarcas ArticuloMarcas;
            N=oNegResp.oListaArticuloMarcas.size();
            ArticuloMarcas = new eArticuloMarcas();
            for (i = 0; i <= oNegResp.oListaArticuloMarcas.size() - 1; i++) {

                ArticuloMarcas.nIdFamilia=oNegResp.oListaArticuloMarcas.get(i).nIdFamilia;
                ArticuloMarcas.nTipoGar=oNegResp.oListaArticuloMarcas.get(i).nTipoGar;
                ArticuloMarcas.nCodMarca=oNegResp.oListaArticuloMarcas.get(i).nCodMarca;
                ArticuloMarcas.bEliminado=oNegResp.oListaArticuloMarcas.get(i).bEliminado;
                ArticuloMarcas.nTipoGar=oNegResp.oListaArticuloMarcas.get(i).nTipoGar;
                ArticuloMarcas.cNomMarca=oNegResp.oListaArticuloMarcas.get(i).cNomMarca;

                appDatabase.GetArticuloMarcasDAO().insert(ArticuloMarcas);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Modelos
            eArticuloModelo ArticuloModelo;
            N=oNegResp.oListaArticuloModelo.size();
            ArticuloModelo = new eArticuloModelo();
            for (i = 0; i <= oNegResp.oListaArticuloModelo.size() - 1; i++) {

                ArticuloModelo.bEliminado=oNegResp.oListaArticuloModelo.get(i).bEliminado;
                ArticuloModelo.cCaracteristicas=oNegResp.oListaArticuloModelo.get(i).cCaracteristicas;
                ArticuloModelo.cDescrip=oNegResp.oListaArticuloModelo.get(i).cDescrip;
                ArticuloModelo.cNomModelo=oNegResp.oListaArticuloModelo.get(i).cNomModelo;
                ArticuloModelo.nCodMarca=oNegResp.oListaArticuloModelo.get(i).nCodMarca;
                ArticuloModelo.nCodModelo=oNegResp.oListaArticuloModelo.get(i).nCodModelo;
                ArticuloModelo.nValorXGrUni=oNegResp.oListaArticuloModelo.get(i).nValorXGrUni;


                appDatabase.GetArticuloModeloDAO().insert(ArticuloModelo);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=3;
                publishProgress(P,nProc);

            }

            //Carga Catalogocodigos
            eCatalogocodigos oCatalogocodigos;
            N=oNegResp.oCatalogocodigos.size();
            oCatalogocodigos = new eCatalogocodigos();
            for (i = 0; i <= oNegResp.oCatalogocodigos.size() - 1; i++) {

                oCatalogocodigos.cDescripcion = oNegResp.oCatalogocodigos.get(i).cDescripcion;
                oCatalogocodigos.cValor = oNegResp.oCatalogocodigos.get(i).cValor;
                oCatalogocodigos.nCodigo = oNegResp.oCatalogocodigos.get(i).nCodigo;

                appDatabase.GetCatalogocodigosDAO().insert(oCatalogocodigos);

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;
                nProc=2;
                publishProgress(P,nProc);

            }

            //Carga Verificaciones
            if (G.ValidaUsuarioOffLine("3",context).compareTo("1")==0 ) {
                eVerificacion oVerificaciones;
                N=oNegResp.oListaClientesPorVerificar.size();
                oVerificaciones = new eVerificacion();
                for (i = 0; i <= oNegResp.oListaClientesPorVerificar.size() - 1; i++) {

                    oVerificaciones=new eVerificacion();
                    oVerificaciones.cCliente = oNegResp.oListaClientesPorVerificar.get(i).cCliente;
                    oVerificaciones.cDirecDom = oNegResp.oListaClientesPorVerificar.get(i).cDirecDom;
                    oVerificaciones.cDirecNegocio = oNegResp.oListaClientesPorVerificar.get(i).cDirecNegocio;
                    oVerificaciones.cDoc = oNegResp.oListaClientesPorVerificar.get(i).cDoc;
                    oVerificaciones.cMovil1 = oNegResp.oListaClientesPorVerificar.get(i).cMovil1;
                    oVerificaciones.cMovil2 = oNegResp.oListaClientesPorVerificar.get(i).cMovil2;
                    oVerificaciones.nLatNeg = oNegResp.oListaClientesPorVerificar.get(i).nLatNeg;
                    oVerificaciones.nLonNeg = oNegResp.oListaClientesPorVerificar.get(i).nLonNeg;
                    oVerificaciones.nCodCred=oNegResp.oListaClientesPorVerificar.get(i).nCodcred;
                    oVerificaciones.nLatDom = oNegResp.oListaClientesPorVerificar.get(i).nLatDom;
                    oVerificaciones.nLonDom = oNegResp.oListaClientesPorVerificar.get(i).nLonDom;
                    oVerificaciones.nPrestamo = oNegResp.oListaClientesPorVerificar.get(i).nPrestamo;
                    oVerificaciones.cCodUsuCob = oNegResp.oListaClientesPorVerificar.get(i).cCodUsuCob;
                    oVerificaciones.nCodCred= oNegResp.oListaClientesPorVerificar.get(i).nCodcred;

                    oVerificaciones.nMontoPrestamoUltCred= oNegResp.oListaClientesPorVerificar.get(i).nMontoPrestamoUltCred;
                    oVerificaciones.nDiasAtrasoPromUltCred= oNegResp.oListaClientesPorVerificar.get(i).nDiasAtrasoPromUltCred;
                    oVerificaciones.cCategoria2= oNegResp.oListaClientesPorVerificar.get(i).cCategoria2;
                    oVerificaciones.nCuotasPagadas= oNegResp.oListaClientesPorVerificar.get(i).nCuotasPagadas;
                    oVerificaciones.nCuotasPendientes= oNegResp.oListaClientesPorVerificar.get(i).nCuotasPendientes;
                    oVerificaciones.nCalifMax= oNegResp.oListaClientesPorVerificar.get(i).nCalifMax;
                    oVerificaciones.nEstado= oNegResp.oListaClientesPorVerificar.get(i).nEstado;

                    appDatabase.GetVerificacionDAO().insert(oVerificaciones);

                    nTotal=N;
                    nCur=i;
                    Cien=100;
                    A=nCur/nTotal*Cien;
                    P= (int) A;
                    nProc=5;
                    publishProgress(P,nProc);

                }

                //Carga Verificaciones fotos
                eNegocioImagenes oVerificacionesFoto;
                N = oNegResp.oListaClientesPorVerificarFotos.size();
                oVerificaciones = new eVerificacion();
                for (i = 0; i <= oNegResp.oListaClientesPorVerificarFotos.size() - 1; i++) {

                    oVerificacionesFoto = new eNegocioImagenes();
                    oVerificacionesFoto.dFechareg = dFechaHoy;
                    oVerificacionesFoto.nEnviado = 0;
                    oVerificacionesFoto.cUser = G.sUser;
                    oVerificacionesFoto.cDoc = oNegResp.oListaClientesPorVerificarFotos.get(i).cDoc;
                    oVerificacionesFoto.cCodTipo = "1";
                    vListaClientesPorVerificarFotos oFotoResp = oNegResp.oListaClientesPorVerificarFotos.get(i);
                    if (oFotoResp.cRutaTemp != null) {
                        try {
                            oVerificacionesFoto.nImagen = FotoVerificacionAdapter.leer(oFotoResp.cRutaTemp);
                        } catch (IOException e) {
                            oVerificacionesFoto.nImagen = null;
                        }
                    } else {
                        oVerificacionesFoto.nImagen = oFotoResp.nFoto;
                    }

                    appDatabase.GetNegocioimagenDAO().insert(oVerificacionesFoto);

                    // Liberar memoria y disco de esta foto
                    oVerificacionesFoto.nImagen = null;
                    oFotoResp.nFoto = null;
                    if (oFotoResp.cRutaTemp != null) {
                        //noinspection ResultOfMethodCallIgnored
                        new File(oFotoResp.cRutaTemp).delete();
                        oFotoResp.cRutaTemp = null;
                    }

                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 5;
                    publishProgress(P, nProc);

                }
            }

            //Carga Creditos por Desembolsar
            if (G.ValidaUsuarioOffLine("-1",context).compareTo("1")==0 ) {
                eCreditosXDesemb oCredXDesemb;
                N = oNegResp.oListaClientesPorDesembolsar.size();
                oCredXDesemb = new eCreditosXDesemb();
                for (i = 0; i <= oNegResp.oListaClientesPorDesembolsar.size() - 1; i++) {

                    oCredXDesemb = new eCreditosXDesemb();
                    oCredXDesemb.nCodCred = oNegResp.oListaClientesPorDesembolsar.get(i).nCodCred;
                    oCredXDesemb.cUser=oNegResp.oListaClientesPorDesembolsar.get(i).cCodUsuDesem;
                    oCredXDesemb.nCodAge = oNegResp.oListaClientesPorDesembolsar.get(i).nCodAge;
                    oCredXDesemb.Credito = String.valueOf(oNegResp.oListaClientesPorDesembolsar.get(i).nCodAge) + "-" + String.valueOf(oNegResp.oListaClientesPorDesembolsar.get(i).nCodCred);
                    oCredXDesemb.cDoc = oNegResp.oListaClientesPorDesembolsar.get(i).cDoc;
                    oCredXDesemb.Cliente = oNegResp.oListaClientesPorDesembolsar.get(i).Cliente;
                    oCredXDesemb.nPrestamo = oNegResp.oListaClientesPorDesembolsar.get(i).nPrestamo;
                    oCredXDesemb.cCodUsuCob = oNegResp.oListaClientesPorDesembolsar.get(i).cCodUsuCob;
                    oCredXDesemb.nTasaComp = oNegResp.oListaClientesPorDesembolsar.get(i).nTasaComp;
                    oCredXDesemb.nCuotas = oNegResp.oListaClientesPorDesembolsar.get(i).nCuotas;
                    oCredXDesemb.nMontoCuota = oNegResp.oListaClientesPorDesembolsar.get(i).nMontoCuota;
                    oCredXDesemb.bAmpliado = oNegResp.oListaClientesPorDesembolsar.get(i).bAmpliado;

                    appDatabase.GetCreditosXDesembDAO().insert(oCredXDesemb);

                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 6;
                    publishProgress(P, nProc);

                }
            }
            //Carga Inactivos
            if (G.ValidaUsuarioOffLine("1",context).compareTo("1")==0 ) {
                eClientesInactivos oClientesInactivos;
                N = oNegResp.oListaClientesInactivos.size();
                oClientesInactivos = new eClientesInactivos();
                for (i = 0; i <= oNegResp.oListaClientesInactivos.size() - 1; i++) {

                    oClientesInactivos = new eClientesInactivos();
                    oClientesInactivos.cDoc = oNegResp.oListaClientesInactivos.get(i).cDoc;
                    ;
                    oClientesInactivos.cCliente = oNegResp.oListaClientesInactivos.get(i).cCliente;
                    ;
                    oClientesInactivos.cDirecDom = oNegResp.oListaClientesInactivos.get(i).cDirecDom;
                    ;
                    oClientesInactivos.cMovil1 = oNegResp.oListaClientesInactivos.get(i).cMovil1;
                    ;
                    oClientesInactivos.cMovil2 = oNegResp.oListaClientesInactivos.get(i).cMovil2;
                    oClientesInactivos.cTelfijo = oNegResp.oListaClientesInactivos.get(i).cTelfijo;
                    oClientesInactivos.cDirecNegocio = oNegResp.oListaClientesInactivos.get(i).cDirecNegocio;
                    oClientesInactivos.nLatNeg = oNegResp.oListaClientesInactivos.get(i).nLatNeg;
                    oClientesInactivos.nLonNeg = oNegResp.oListaClientesInactivos.get(i).nLonNeg;
                    oClientesInactivos.nLatDom = oNegResp.oListaClientesInactivos.get(i).nLatDom;
                    oClientesInactivos.nLonDom = oNegResp.oListaClientesInactivos.get(i).nLonDom;
                    oClientesInactivos.dUltFechaCancel = oNegResp.oListaClientesInactivos.get(i).dUltFechaCancel;
                    oClientesInactivos.nMontoUltPrestamo = oNegResp.oListaClientesInactivos.get(i).nMontoUltPrestamo;
                    oClientesInactivos.nCodAge = oNegResp.oListaClientesInactivos.get(i).nCodAge;


                    appDatabase.GetClientesInactivosDAO().insert(oClientesInactivos);

                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 7;
                    publishProgress(P, nProc);

                }

            }

            //Carga Ampliaciones
            if(oNegResp.oAmpliaciones!=null){

                eAmpliaciones oAmpliaciones;
                N = oNegResp.oAmpliaciones.size();
                oAmpliaciones = new eAmpliaciones();
                for (i = 0; i <= oNegResp.oAmpliaciones.size() - 1; i++) {

                    oAmpliaciones = new eAmpliaciones();
                    oAmpliaciones.cDNI = oNegResp.oAmpliaciones.get(i).cDNI;
                    oAmpliaciones.cCliente = oNegResp.oAmpliaciones.get(i).cCliente;
                    oAmpliaciones.nLatNeg = oNegResp.oAmpliaciones.get(i).nLatNeg;
                    oAmpliaciones.nLongNeg = oNegResp.oAmpliaciones.get(i).nLongNeg;
                    oAmpliaciones.cRazonSocial = oNegResp.oAmpliaciones.get(i).cRazonSocial;
                    oAmpliaciones.cDirecNeg = oNegResp.oAmpliaciones.get(i).cDirecNeg;
                    oAmpliaciones.nSaldoK = oNegResp.oAmpliaciones.get(i).nSaldoK;
                    oAmpliaciones.nPrestamo = oNegResp.oAmpliaciones.get(i).nPrestamo;
                    oAmpliaciones.nCuotas = oNegResp.oAmpliaciones.get(i).nCuotas;
                    oAmpliaciones.nCuotaPendiente = oNegResp.oAmpliaciones.get(i).nCuotaPendiente;
                    oAmpliaciones.nTasacomp = oNegResp.oAmpliaciones.get(i).nTasacomp;
                    oAmpliaciones.nExcedente = oNegResp.oAmpliaciones.get(i).nExcedente;

                    appDatabase.GetAmpliacionesDAO().insert(oAmpliaciones);

                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 7;
                    publishProgress(P, nProc);

                }


            }

            //Carga PagosGrupalesCabecera
            if(oNegResp.oPagoGrupalCabecera!=null){

                ePagogrupalcabecera oPagoGrupalCabecera;
                N = oNegResp.oPagoGrupalCabecera.size();
                oPagoGrupalCabecera = new ePagogrupalcabecera();
                for (i = 0; i <= oNegResp.oPagoGrupalCabecera.size() - 1; i++) {

                    oPagoGrupalCabecera = new ePagogrupalcabecera();
                    oPagoGrupalCabecera.nID = oNegResp.oPagoGrupalCabecera.get(i).nID;
                    oPagoGrupalCabecera.cNombre = oNegResp.oPagoGrupalCabecera.get(i).cNombre;
                    oPagoGrupalCabecera.dFechaVenc = oNegResp.oPagoGrupalCabecera.get(i).dFechaVenc;
                    oPagoGrupalCabecera.nNumSocios = oNegResp.oPagoGrupalCabecera.get(i).nNumSocios;
                    oPagoGrupalCabecera.nPrestamo = oNegResp.oPagoGrupalCabecera.get(i).nPrestamo;
                    oPagoGrupalCabecera.nSaldok = oNegResp.oPagoGrupalCabecera.get(i).nSaldok;
                    oPagoGrupalCabecera.nNumcuotas = oNegResp.oPagoGrupalCabecera.get(i).nNumcuotas;
                    oPagoGrupalCabecera.dFecVig = oNegResp.oPagoGrupalCabecera.get(i).dFecVig;
                    oPagoGrupalCabecera.nCuotasPagadas = oNegResp.oPagoGrupalCabecera.get(i).nCuotasPagadas;
                    oPagoGrupalCabecera.nMontoCuota = oNegResp.oPagoGrupalCabecera.get(i).nMontoCuota;
                    oPagoGrupalCabecera.nDiasAtraso = oNegResp.oPagoGrupalCabecera.get(i).nDiasAtraso;

                    appDatabase.GetPagogrupalcabDAO().insert(oPagoGrupalCabecera);

                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 7;
                    publishProgress(P, nProc);

                }


            }


            //Carga PagosGrupalesCreditosDetalle
            if(oNegResp.oPagoGrupalCabeceraDetalle!=null){

                ePagogrupalcabeceraDetalle oPagoGrupalCabeceraDetalle;
                N = oNegResp.oPagoGrupalCabeceraDetalle.size();
                oPagoGrupalCabeceraDetalle = new ePagogrupalcabeceraDetalle();
                for (i = 0; i <= oNegResp.oPagoGrupalCabeceraDetalle.size() - 1; i++) {

                    oPagoGrupalCabeceraDetalle = new ePagogrupalcabeceraDetalle();
                    oPagoGrupalCabeceraDetalle.nID = oNegResp.oPagoGrupalCabeceraDetalle.get(i).nID;
                    oPagoGrupalCabeceraDetalle.nCodCred = oNegResp.oPagoGrupalCabeceraDetalle.get(i).nCodCred;
                    oPagoGrupalCabeceraDetalle.nCodAge = oNegResp.oPagoGrupalCabeceraDetalle.get(i).nCodAge;
                    oPagoGrupalCabeceraDetalle.nMontoCuota = oNegResp.oPagoGrupalCabeceraDetalle.get(i).nMontoCuota;
                    oPagoGrupalCabeceraDetalle.cCliente = oNegResp.oPagoGrupalCabeceraDetalle.get(i).cCliente;
                    oPagoGrupalCabeceraDetalle.cDoc = oNegResp.oPagoGrupalCabeceraDetalle.get(i).cDoc;
                    oPagoGrupalCabeceraDetalle.nCuotas = oNegResp.oPagoGrupalCabeceraDetalle.get(i).nCuotas;
                    oPagoGrupalCabeceraDetalle.nCuotapendiente = oNegResp.oPagoGrupalCabeceraDetalle.get(i).nCuotapendiente;
                    oPagoGrupalCabeceraDetalle.dFecVenc = oNegResp.oPagoGrupalCabeceraDetalle.get(i).dFecVenc;
                    oPagoGrupalCabeceraDetalle.nMontoPago = oNegResp.oPagoGrupalCabeceraDetalle.get(i).nMontoCuota;
                    oPagoGrupalCabeceraDetalle.nPagoConfirmado =0;
                    appDatabase.GetPagogrupalcabeceraDetalleDAO().insert(oPagoGrupalCabeceraDetalle);

                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 7;
                    publishProgress(P, nProc);

                }


            }

            if(oNegResp.oNegociosRubros!=null){
                eNegocioRubros oRubro;
                N = oNegResp.oNegociosRubros.size();
                for (i = 0; i <= oNegResp.oNegociosRubros.size() - 1; i++) {
                    oRubro = new eNegocioRubros();
                    oRubro.nCodEval = oNegResp.oNegociosRubros.get(i).nCodEval;
                    oRubro.cDoc = "";
                    oRubro.nombre = oNegResp.oNegociosRubros.get(i).nombre;
                    oRubro.ventaDiariaDN = oNegResp.oNegociosRubros.get(i).ventaDiariaDN;
                    oRubro.ventaDiariaDB = oNegResp.oNegociosRubros.get(i).ventaDiariaDB;
                    oRubro.ventaSemanalDN = oNegResp.oNegociosRubros.get(i).ventaSemanalDN;
                    oRubro.ventaSemanalDB = oNegResp.oNegociosRubros.get(i).ventaSemanalDB;
                    oRubro.ventaMensualDN = oNegResp.oNegociosRubros.get(i).ventaMensualDN;
                    oRubro.ventaMensualDB = oNegResp.oNegociosRubros.get(i).ventaMensualDB;
                    oRubro.CostoPorcDN = oNegResp.oNegociosRubros.get(i).CostoPorcDN;
                    oRubro.CostoPorcDB = oNegResp.oNegociosRubros.get(i).CostoPorcDB;
                    oRubro.CostoDN = oNegResp.oNegociosRubros.get(i).CostoDN;
                    oRubro.CostoDB = oNegResp.oNegociosRubros.get(i).CostoDB;
                    oRubro.UtilidadPorcDN = oNegResp.oNegociosRubros.get(i).UtilidadPorcDN;
                    oRubro.UtilidadPorcDB = oNegResp.oNegociosRubros.get(i).UtilidadPorcDB;
                    oRubro.UtilidadDN = oNegResp.oNegociosRubros.get(i).UtilidadDN;
                    oRubro.UtilidadDB = oNegResp.oNegociosRubros.get(i).UtilidadDB;
                    oRubro.totalVentaMensual = oNegResp.oNegociosRubros.get(i).totalVentaMensual;
                    oRubro.totalUtilidadMensual = oNegResp.oNegociosRubros.get(i).totalUtilidadMensual;
                    appDatabase.GetNegociosRubrosDAO().insert( oRubro );
                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 7;
                    publishProgress(P, nProc);
                }
            }

            if(oNegResp.oDeudasEntidades!=null){
                eNegocioEntidades oDeudaEntidad;
                N = oNegResp.oDeudasEntidades.size();
                for (i = 0; i <= oNegResp.oDeudasEntidades.size() - 1; i++) {
                    oDeudaEntidad = new eNegocioEntidades();
                    oDeudaEntidad.nCodEval = oNegResp.oDeudasEntidades.get(i).nCodEval;
                    oDeudaEntidad.cDoc = "";
                    oDeudaEntidad.nombre = oNegResp.oDeudasEntidades.get(i).nombre;
                    oDeudaEntidad.deuda = oNegResp.oDeudasEntidades.get(i).deuda;
                    appDatabase.GetNegociosEntidadesDAO().insert( oDeudaEntidad );
                    nTotal = N;
                    nCur = i;
                    Cien = 100;
                    A = nCur / nTotal * Cien;
                    P = (int) A;
                    nProc = 7;
                    publishProgress(P, nProc);
                }
            }

            ImportarGruposComunales();

            return null;

        }

        /**
         * Descarga los grupos comunales (solicitud 6, la misma que usaba
         * gruposcomunales.RecuperaData) y los guarda en las tablas locales.
         * Corre en el hilo de fondo de la tarea, por eso la llamada es síncrona.
         */
        private void ImportarGruposComunales() {
            try {
                inNegocio oReq = new inNegocio();
                oReq.sCodUsu = G.sUser;
                oReq.nSolicitud = 6;
                oReq.sToken = "";

                retrofit2.Response<outNegocio> resp =
                        new RestService().getServiceNegocio().PostNegocio(oReq).execute();

                if (!resp.isSuccessful() || resp.body() == null) {
                    bErrorGruposComunales = true;
                    return;
                }

                GrupoComunalRepositorio.guardar(appDatabase, resp.body().ListaGrupos, G.sUser);
                publishProgress(100, 7);

            } catch (Exception e) {
                bErrorGruposComunales = true;
            }
        }

        @Override
        protected void onPreExecute(){
            prgcatal.setProgress(0);
            prgcar.setProgress(0);
            prgdatos.setProgress(0);
            prgzonas.setProgress(0);
            prgverif.setProgress(0);
            prgdesem.setProgress(0);
            prginactivos.setProgress(0);
        }

        @Override
        protected void onPostExecute(String result) {



            prgcatal.setProgress(100);
            lblprogcat.setText("" + " 100%");

            prgcar.setProgress(100);
            lblprgcar.setText("" + " 100%");

            prgdatos.setProgress(100);
            lblprogdatos.setText("" + " 100%");

            prgzonas.setProgress(100);
            lblprogzonas.setText("" + " 100%");

            prgzonas.setProgress(100);
            lblprogzonas.setText("" + " 100%");

            prgverif.setProgress(100);
            lblprgverif.setText("" + " 100%");

            prgdesem.setProgress(0);
            lblprgdesem.setText("" + " 100%");

            prginactivos.setProgress(0);
            lblprginactivos.setText("" + " 100%");

            if (bErrorGruposComunales) {
                Toast.makeText(sincronizando.this,"Sincronizacion EXITOSA, pero no se pudieron descargar los Grupos Comunales",Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(sincronizando.this,"Sincronizacion EXITOSA",Toast.LENGTH_SHORT).show();
            }

            sincronizando.this.finish();
            //LLamar a Menumain
            //LlamaMenuMain();
        }

        @Override
        protected void onProgressUpdate(Integer... values) {

            if (values[1]==1){
                prgcar.setProgress(values[0]);
                lblprgcar.setText("" + String.valueOf( values[0]) + " %");
            }
            if (values[1]==2){
                prgcatal.setProgress(values[0]);
                lblprogcat.setText("" + String.valueOf( values[0]) + " %");
            }
            if (values[1]==3){
                prgdatos.setProgress(values[0]);
                lblprogdatos.setText("" + String.valueOf( values[0]) + " %");
            }
            if (values[1]==4){
                prgzonas.setProgress(values[0]);
                lblprogzonas.setText("" + String.valueOf( values[0]) + " %");
            }
            if (values[1]==5){
                prgverif.setProgress(values[0]);
                lblprgverif.setText("" + String.valueOf( values[0]) + " %");
            }

            if (values[1]==6){
                prgdesem.setProgress(values[0]);
                lblprgdesem.setText("" + String.valueOf( values[0]) + " %");
            }
            if (values[1]==7){
                prginactivos.setProgress(values[0]);
                lblprginactivos.setText("" + String.valueOf( values[0]) + " %");
            }

        }


    }

}