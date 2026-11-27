package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class CambioClave2 extends AppCompatActivity {

    public ClaseGlobal G;
    String sValida;
    EditText TxtClaveActual;
    EditText TxtClaveNueva;
    EditText TxtConfirma;
    Button CmdGRabar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambio_clave2);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");


        TxtClaveActual=(EditText)findViewById(R.id.TxtClaveActual);
        TxtClaveNueva=(EditText)findViewById(R.id.TxtClaveNueva);
        TxtConfirma=(EditText)findViewById(R.id.TxtConfirma);
        CmdGRabar=(Button) findViewById(R.id.CmdGRabar);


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

            if (sValida.compareTo("1")!=0 ){

                Toast.makeText(getApplicationContext(), sValida, Toast.LENGTH_LONG).show();

                if (sValida.compareTo("0")==0 ) {
                    System.exit(0);
                }
                else{
                    finish();
                }
            }
        }

        @Override
        protected void onProgressUpdate(Integer... values) {

            //Aqui se actualiza el progreess bar para que vaya avanzando

        }

    }

    public Boolean ValidaDatos(){

        EditText txtData = (EditText) findViewById(R.id.TxtClaveNueva);
        EditText txtData2 = (EditText) findViewById(R.id.TxtConfirma);

        if (txtData.getText().toString().trim().compareTo(txtData2.getText().toString().trim())!=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Clave Nueva y Clave de Confirmacion son diferentes")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            txtData.requestFocus();

            return false;

        }

        return  true;
    }

    public void Cancelar(View view){

        this.finish();
    }

    public void RegistraCambioClave(View view){


        if (ValidaDatos()==false){

            return;
        }


        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 94;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.sClave=TxtClaveActual.getText().toString().trim();
        CC.sClaveNueva=TxtClaveNueva.getText().toString().trim();

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();
                Toast.makeText(CambioClave2.this,S,Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException) {


                } else {

                }
            }
        });


    }


}
