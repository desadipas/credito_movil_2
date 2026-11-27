package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class menuoperespeciales extends AppCompatActivity {
    public ClaseGlobal G;
    String sValida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menuoperespeciales);

        Intent intent = getIntent();
        G = (ClaseGlobal) getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("-4");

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
                    if (oNegResp.nResultado==2 ){
                        Toast.makeText(menuoperespeciales.this , S, Toast.LENGTH_LONG).show();
                        finish();
                    }

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException) {

                    Toast.makeText(menuoperespeciales.this , t.getMessage(), Toast.LENGTH_LONG).show();
                    finish();

                } else {
                    Toast.makeText(menuoperespeciales.this , t.getMessage(), Toast.LENGTH_LONG).show();
                    finish();

                }
            }
        });


    }

    public void LlamaSolicitudExcepcion(View view){
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "3");

        startActivity(intent);


    }

    public void LlamaRegistrarSemanalExcepcion(View view){
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "6");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);
    }

    public void LlamaRegistrarSemanalPequenioExcepcion(View view){
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "7");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);
    }

    public void LlamaConsultaCliente(View view){
        Intent intent = new Intent(this, consultacliente.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaTomaFotoContrato(View view){
        Intent intent = new Intent(this, fotofirmacontrato.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDNI", "");

        startActivity(intent);

    }

}
