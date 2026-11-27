package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class menuverificador extends AppCompatActivity {
    public ClaseGlobal G;
    String sValida;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menuverificador);

        Intent intent = getIntent();
        G = (ClaseGlobal) getIntent().getExtras().getSerializable("DatosGloables");
        //ValidaUsuario("-1");

        /*
        sValida= G.ValidaUsuarioOffLine("-1",this);

        if (sValida.compareTo("1")!=0 ){
            Toast.makeText(getApplicationContext(), sValida, Toast.LENGTH_LONG).show();
            finish();
        }

       */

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

    public void LlamaListaDesembolsosDelDia(View view){

        Intent intent = new Intent(this, bandejadesembolsadosdeldia.class);
        intent.putExtra("sCastigo", "0");
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaTomaFotoContrato(View view){
        Intent intent = new Intent(this, fotofirmacontrato.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDNI", "");

        startActivity(intent);

    }

    public void LlamaBandejaDesembolsos(View view){
        /*
        Intent intent = new Intent(this, bandejadesembolso.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);
        */
    }

    public void LlamaRealizaAmpliacion(View view){
        /*
        Intent intent = new Intent(this, ampliacion.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);
        */
    }

    public void Llamabandejasolsalida(View view){
        Intent intent = new Intent(this, offDesembolsosSalida.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void Llamabandejasolenviados(View view){
        Intent intent = new Intent(this, offDesembolsosesenviados.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaEntregaDineroAdmin(View view){
        Intent intent = new Intent(this, RegistraEntregaEfectivo.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaEntregaDinero(View view){
        Intent intent = new Intent(this, EntregaDinero.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

}
