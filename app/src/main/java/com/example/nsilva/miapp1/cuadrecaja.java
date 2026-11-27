package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.ListView;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;


public class cuadrecaja extends AppCompatActivity {
    public ClaseGlobal G;
    public CuadreCajaUsuario oCajaUsu;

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
        setContentView(R.layout.activity_cuadrecaja);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        oCajaUsu = (CuadreCajaUsuario)getIntent().getExtras().getSerializable("cajausuario");

        ValidaUsuario("3");


        RecuperaData();

    }


    public void RecuperaData(){

        if (oCajaUsu.ListaIngresosEgresos!=null){
            ListView lstIngresos = (ListView)findViewById(R.id.lstIngresos);
            lstIngresos.setAdapter(new clsListaIngresosEgresos(this,oCajaUsu.ListaIngresosEgresos,"I"));
        }
        if (oCajaUsu.ListaIngresosEgresos!=null){
            ListView lstEgresos = (ListView)findViewById(R.id.lstEgresos);
            lstEgresos.setAdapter(new clsListaIngresosEgresos(this,oCajaUsu.ListaIngresosEgresos,"E"));
        }


        TextView txtData = (TextView)findViewById(R.id.txtColaborador);
        txtData.setText(oCajaUsu.cCodUsu);

        txtData = (TextView)findViewById(R.id.txtSaldoIni);
        txtData.setText(String.valueOf( oCajaUsu.nSaldoInicial));

        txtData = (TextView)findViewById(R.id.txtingresos);
        txtData.setText(String.valueOf( oCajaUsu.nIngresos));

        txtData = (TextView)findViewById(R.id.txtegresos);
        txtData.setText(String.valueOf( oCajaUsu.nEgresos));

        txtData = (TextView)findViewById(R.id.txtsaldofinal);
        txtData.setText(String.valueOf( oCajaUsu.nSaldoFinal));

        txtData = (TextView)findViewById(R.id.txtdiferencia);
        txtData.setText(String.valueOf( oCajaUsu.nDiferencia));

        txtData = (TextView)findViewById(R.id.txtdineroCaja);
        txtData.setText(String.valueOf( oCajaUsu.nDineroEnCaja));


        txtData = (TextView)findViewById(R.id.txtmsj);
        txtData.setText(String.valueOf( oCajaUsu.sMensaje));

    }


}
