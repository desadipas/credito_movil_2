package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class bandejaaprobaciongrupalitems extends AppCompatActivity {
    public ClaseGlobal G;
    private ProgressDialog pd = null;
    public int nIDGrupo;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    @Override
    protected void onStart() {
        super.onStart();


        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        CargaBandeja();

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandejaaprobaciongrupalitems);


        Intent intent = getIntent();
        G = (ClaseGlobal) getIntent().getExtras().getSerializable("DatosGloables");
        nIDGrupo=(int) getIntent().getExtras().getSerializable("nidgrupo");

        ValidaUsuario("3");


    }

    public void CargaBandeja() {

        restService = new RestService();
        CC = new inNegocio();

        CC.sCodUsu = G.sUser;
        CC.nSolicitud = 15;
        CC.nIdGrupo=nIDGrupo;
        CC.sToken = "";

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {
                String S;

                S = response.body().sRespuesta;
                oNegResp = response.body();


                RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstcreditos);
                ListaData.setHasFixedSize(true);
                ListaData.setLayoutManager(new LinearLayoutManager(bandejaaprobaciongrupalitems.this));
                ListaData.setAdapter(new clsAdapterListaGruposPorAprobarItems(oNegResp.oGrupoComunal.ListaSocios,G));


                if (bandejaaprobaciongrupalitems.this.pd != null) {
                    bandejaaprobaciongrupalitems.this.pd.dismiss();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E = throwable.getMessage();

                if (bandejaaprobaciongrupalitems.this.pd != null) {
                    bandejaaprobaciongrupalitems.this.pd.dismiss();
                }

                Toast.makeText(getApplicationContext(), E, Toast.LENGTH_LONG).show();
            }


        });

    }

}
