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

public class menupromotor extends AppCompatActivity {

    public ClaseGlobal G;
    String sValida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menupromotor);

        Intent intent = getIntent();
        G = (ClaseGlobal) getIntent().getExtras().getSerializable("DatosGloables");

//        ClsValidaUsuario MyProg;
//        MyProg=new ClsValidaUsuario();
//        MyProg.execute("tarea 1");


    }

    public void LlamaPrecalificacion(View view){
        Intent intent = new Intent(this, PreCalificacion.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaSimulador(View view){
        Intent intent = new Intent(this, Simulador.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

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

    public void LlamaProspectos(View view){
        Intent intent = new Intent(this, prospectos.class);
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


    private  class  ClsValidaUsuario extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {

            //aqui va el proceso a ejecutar en segundo plano
            try{

                ValidaUsuario("1");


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

    public void LlamaRegistrarEmepnio(View view){
        Intent intent = new Intent(this, solicitudempenio.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "4");

        startActivity(intent);

    }

    public void LlamaVentaInanctivos(View view){
        Intent intent = new Intent(this, offClientesinactivos.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

}
