package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class menu2 extends AppCompatActivity {
    public ClaseGlobal G;
    String sValida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu2);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        sValida= G.ValidaUsuarioOffLine("2",this);

        /*
        if (sValida.compareTo("1")!=0 ){
            Toast.makeText(getApplicationContext(), sValida, Toast.LENGTH_LONG).show();
            finish();
        }
        */

        /*
        ClsValidaUsuario MyProg;
        MyProg=new ClsValidaUsuario();
        MyProg.execute("tarea 1");

        */
    }

    public void LlamaListaPagos(View view){

        String S;
        /*
        Intent intent = new Intent(this, ListaPagos.class);
        intent.putExtra("sCastigo", "0");
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
     */
        try{
            Intent intent = new Intent(this, menupagos.class);
            intent.putExtra("DatosGloables", G);
            startActivity(intent);

        }catch (Exception e) {
            S=e.getMessage();
            S=S;
        }


    }

    public void LlamaRegistrarSolicitud(View view){
        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "3");

        startActivity(intent);

    }

    public void LlamaRegistrarConsumo(View view){
        Intent intent = new Intent(this, SolCred.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "4");

        startActivity(intent);

    }

    public void LlamaAmpliarCredito(View view){
        Intent intent = new Intent(this, SolicAmpliacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDoc", "");
        startActivity(intent);

    }

    public void LlamaProspectos(View view){
        Intent intent = new Intent(this, prospectos.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaEntregaDinero(View view){
        Intent intent = new Intent(this, EntregaDinero.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaResumenCobranza(View view){
        Intent intent = new Intent(this, resumencobranza.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaGestionMora(View view){


        Intent intent = new Intent(this, ListaMora.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sCastigo", "0");
        startActivity(intent);

    }

    public void LlamaActualizarMovil(View view){
        Intent intent = new Intent(this, ActualizaMovil.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaGestionCastigo(View view){
        Intent intent = new Intent(this, ListaPagos.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sCastigo", "1");
        startActivity(intent);

    }

    public void LlamaIndicadores(View view){
        //Intent intent = new Intent(this, indicadores.class);
        Intent intent = new Intent(this, bonoporcobranza.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaListaGrupos(View view){
        Intent intent = new Intent(this, gruposcomunales.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaMetaDiaria(View view){
        Intent intent = new Intent(this, MetadelDia.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void ValidaUsuario(String psRol) {
        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 45;
        CC.sToken = G.GetClave();
        CC.sCodUsu = G.GetUser();
        CC.cDoc=psRol;

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();
                if (oNegResp.nResultado==0 ){

                    if (oNegResp.sRespuesta.compareTo("0")==0 ) {
                        System.exit(0);
                    }
                    else{
                        finish();
                    }
                }else{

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


    public void LLamaPagoGrupal(View view){
        Intent intent = new Intent(this, PagoGrupal.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
    }

    public void LLamaPagoGrupalLote(View view){
        Intent intent = new Intent(this, Pagogrupalcabecera.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
    }

    public void LLamaCreditosCancelados(View view){
        Intent intent = new Intent(this, BandejaCanceladosHoy.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
    }

    public void LlamaActGPSNegocio(View view){
        Intent intent = new Intent(this, actualiza_gps_neg.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    private  class  ClsValidaUsuario extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {

            //aqui va el proceso a ejecutar en segundo plano
            try{

                ValidaUsuario("2");


            } catch (Exception e) {
                Log.e("ERROR", e.getMessage());
            }


            return null;
        }

        @Override
        protected void onPreExecute(){

            //Aqui se puede inicializar un progressbar a cero y otras variables antes que empieze la tarea;


        }

        @Override
        protected void onPostExecute(String result) {

        }

        @Override
        protected void onProgressUpdate(Integer... values) {

            //Aqui se actualiza el progreess bar para que vaya avanzando

        }

    }


}
