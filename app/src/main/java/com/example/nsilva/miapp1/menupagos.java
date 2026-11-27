package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eCalendarioPago;
import com.example.nsilva.miapp1.entidad.ePago;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class menupagos extends AppCompatActivity {
    ProgressBar Progess1;
    TextView txtProg;
    Button cmdbandejacobranza;
    TextView lblnumcred;
    TextView lblnumcredxcob;
    TextView Lblnumcredcobrados;
    TextView lblnumcredxamp;
    TextView lblnumcredampliados;

    TextView lblsaldoayer;
    TextView lblamortpromsemanal;
    TextView lblamortesperada;
    TextView lblamortactual;
    TextView lblcolocacion;


    public ClaseGlobal G;

    AppDatabas appDatabase;
    TaskProgressBar MyProg;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    String sValida;

    public void ValidaUsuario(){
        //Validar online en caso el usuario ya no exista eliminar todas las tablas

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=22;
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


                if (oNegResp.nExisteUsuario==0){
                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(menupagos.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    menupagos.this.finish();
                    Toast.makeText(menupagos.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("2",menupagos.this);
                    /*
                    if (R.compareTo("1")!=0){
                        menupagos.this.finish();
                        Toast.makeText(menupagos.this,R,Toast.LENGTH_SHORT).show();
                    }
                    */

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(menupagos.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(menupagos.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menupagos);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        Progess1 = (ProgressBar)findViewById(R.id.progressBar);
        txtProg = (TextView)findViewById(R.id.txtProgres);
        cmdbandejacobranza=(Button)findViewById(R.id.cmdlistadocobranza);
        //cmdbandejacobranza.setEnabled(false);

        lblnumcred= (TextView)findViewById(R.id.lblnumcred);
        lblnumcredxcob= (TextView)findViewById(R.id.lblnumcredxcob);
        Lblnumcredcobrados= (TextView)findViewById(R.id.Lblnumcredcobrados);
        lblnumcredxamp= (TextView)findViewById(R.id.lblnumcredxamp);
        lblnumcredampliados= (TextView)findViewById(R.id.lblnumcredampliados);


        lblsaldoayer = (TextView)findViewById(R.id.lblsaldoayer);
        lblamortpromsemanal= (TextView)findViewById(R.id.lblamortpromsemanal);
        lblamortesperada= (TextView)findViewById(R.id.lblamortesperada);
        lblamortactual= (TextView)findViewById(R.id.lblamortactual);
        lblcolocacion= (TextView)findViewById(R.id.lblcolocacion);


        Progess1.setVisibility(View.VISIBLE);
        Progess1.setMax(100);

        //validar data cobranza en caso tener de ayer eliminar tabla de pagos
        appDatabase = AppDatabas.getIntance(menupagos.this);
        List<ePago> oPagosTempo= appDatabase.GetPagoDAO().LIstaPagosMenu();
        if (oPagosTempo.size()>0){
            Date dFechaPago;
            Date dFechaHoy;
            dFechaPago=oPagosTempo.get(0).dFechaData;
            dFechaHoy= new Date();

            int nDias= (int)(dFechaHoy.getTime() - dFechaPago.getTime())/86400000;
            if(nDias!=0){

                Toast.makeText(menupagos.this,"La Informacion de los pagos es muy antigua debe Sincronizar la Informacion Nuevamente",Toast.LENGTH_SHORT).show();
                this.finish();


            }

        }

        ValidaUsuario();
    }

    public void RecuperaProyecciones(){


        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=99;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                DecimalFormat D;
                D=new DecimalFormat("#,###.##");

                lblamortactual.setText(D.format(oNegResp.oProyecamortizacion.get(0).AmortizacionActual));
                lblsaldoayer.setText(D.format(oNegResp.oProyecamortizacion.get(0).nSaldoKAyer));
                lblamortpromsemanal.setText(D.format(oNegResp.oProyecamortizacion.get(0).AmortizacionPromedio7Dias));
                lblamortesperada.setText(D.format(oNegResp.oProyecamortizacion.get(0).AmortizacionEsperada));
                lblcolocacion.setText(D.format(oNegResp.oProyecamortizacion.get(0).ColocacionNeta));


                if (menupagos.this.pd != null) {
                    menupagos.this.pd.dismiss();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(menupagos.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(menupagos.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
                if (menupagos.this.pd != null) {
                    menupagos.this.pd.dismiss();
                }
            }
        });
    }

    public void ImportaPagos(View v){

        cmdbandejacobranza.setEnabled(false);
        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=19;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                appDatabase = AppDatabas.getIntance(menupagos.this);
                appDatabase.GetPagoDAO().TruncateTable();
                appDatabase.GetCalendarioPagoDAO().TruncateTable();

                if (menupagos.this.pd != null) {
                    menupagos.this.pd.dismiss();
                }

                MyProg=new TaskProgressBar();
                MyProg.execute("tarea 1");


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(menupagos.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(menupagos.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
                if (menupagos.this.pd != null) {
                    menupagos.this.pd.dismiss();
                }
            }
        });
    }

    public void LLamaBandejaCobranza(View v){

        Intent intent = new Intent(this, offpagocredito.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("nIDGrupo", "0");
        startActivity(intent);


    }
    public void LLamaBandejaSalidaPagos(View v){

        Intent intent = new Intent(this, offbandejapagossalida.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);


    }
    public void LLamaBandejaPagosEnviados(View v){

        Intent intent = new Intent(this, offbandejapagosenviados.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);


    }
    private  class  TaskProgressBar extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {
            ePago oPago;
            eCalendarioPago oCalen;

            int i,j;
            float nTotal;
            float nCur;
            float A;
            float Cien;
            int N;
            int P;
            Date dFechaHoy;
            dFechaHoy=new Date();

            N=oNegResp.ListaPagosCredito.size();

            for (i=0;i<=oNegResp.ListaPagosCredito.size()-1;i++){

                oPago= new ePago();
                oPago.dFechaData=dFechaHoy;
                oPago.bPagadoHoy =false;
                if(oNegResp.ListaPagosCredito.get(i).sAmpliacion.substring(0,1).compareTo("S")==0){
                    oPago.nPorAmpliar=1;
                }else{
                    oPago.nPorAmpliar=0;
                }
                oPago.nAmpliado=0;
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
                oPago.nMontoCancelaCredito = oNegResp.ListaPagosCredito.get(i).nMontoCancelaCredito;
                oPago.nMontoCancelaCuota = oNegResp.ListaPagosCredito.get(i).nMontoCancelaCuota;
                oPago.nNroProxCuota = oNegResp.ListaPagosCredito.get(i).nNroProxCuota;
                oPago.nPagoMinio = oNegResp.ListaPagosCredito.get(i).nPagoMinio;
                oPago.nPrestamo = oNegResp.ListaPagosCredito.get(i).nPrestamo;
                oPago.sAmpliacion = oNegResp.ListaPagosCredito.get(i).sAmpliacion;
                oPago.UltFecCob = oNegResp.ListaPagosCredito.get(i).UltFecCob;

                appDatabase.GetPagoDAO().insert(oPago);

                for (j=0;j<=oNegResp.ListaPagosCredito.get(i).getCalendario().size()-1;j++){
                    oCalen= new eCalendarioPago();
                    oCalen.nCapital =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nCapital;
                    oCalen.nCapPag =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nCapPag;
                    oCalen.nCodAge =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nCodAge;
                    oCalen.nCodCred =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nCodCred;
                    oCalen.nEstado =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nEstado;
                    oCalen.nIgv =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nIgv;
                    oCalen.nIgvPag =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nIgvPag;
                    oCalen.nInteres =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nInteres;
                    oCalen.nIntPag =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nIntPag;
                    oCalen.nNroCuota =oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).nNroCuota;
                    oCalen.dFechaVenc=oNegResp.ListaPagosCredito.get(i).getCalendario().get(j).dFechaVenc;

                    appDatabase.GetCalendarioPagoDAO().insert(oCalen);

                }

                nTotal=N;
                nCur=i;
                Cien=100;
                A=nCur/nTotal*Cien;
                P= (int) A;

                publishProgress(P);

            }

            return null;

        }

        @Override
        protected void onPreExecute(){
                Progess1.setProgress(0);
        }

        @Override
        protected void onPostExecute(String result) {


            Progess1.setProgress(100);
            txtProg.setText("" + " 100%");


            ActualizaResumen();

            cmdbandejacobranza.setEnabled(true);
        }

        @Override
        protected void onProgressUpdate(Integer... values) {

            Progess1.setProgress(values[0]);
            txtProg.setText("" + String.valueOf( values[0]) + " %");
        }


    }

    public void ActualizaResumen(){
        appDatabase = AppDatabas.getIntance(menupagos.this);

        int nNumReg;
        nNumReg=appDatabase.GetPagoDAO().NumeroCreditostotales();
        lblnumcred.setText(String.valueOf(nNumReg));
        nNumReg=appDatabase.GetPagoDAO().NumerocreditosxCobrar();
        lblnumcredxcob.setText(String.valueOf( nNumReg));
        nNumReg=appDatabase.GetPagoDAO().Numerocreditospagados();
        Lblnumcredcobrados.setText(String.valueOf(nNumReg));
        nNumReg=appDatabase.GetPagoDAO().Numerocreditosporampliar();
        lblnumcredxamp.setText(String.valueOf(nNumReg));
        nNumReg=appDatabase.GetPagoDAO().Numerocreditosampliados();
        lblnumcredampliados.setText(String.valueOf(nNumReg));



    }

    @Override
    protected void onStart() {
        super.onStart();

        ActualizaResumen();
        RecuperaProyecciones();
    }



}
