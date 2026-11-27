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

public class menusupervisor extends AppCompatActivity {
    public ClaseGlobal G;
    String sValida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menusupervisor);

        Intent intent = getIntent();
        G = (ClaseGlobal) getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("3");


}

    public void LlamaVerificacionDom(View view){
        Intent intent = new Intent(this, VerificDom.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDNI", "");

        startActivity(intent);

    }

    public void LlamaListaVerificacionDom(View view){



        //Intent intent = new Intent(this, ListaVerificacion.class);
        Intent intent = new Intent(this, bandejaverificacion.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaEntregaDineroAdmin(View view){
        Intent intent = new Intent(this, RegistraEntregaEfectivo.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaListadoSupervisor(View view){
        Intent intent = new Intent(this, ListadoSupervisor.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaCuadreCaja(View view){
        Intent intent = new Intent(this, listacuadrecaja.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void Llamabandejasolsalida(View view){
        Intent intent = new Intent(this, offVerificacionesSalida.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void Llamabandejasolenviados(View view){
        Intent intent = new Intent(this, offVerificacionesenviados.class);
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

                    Toast.makeText(getApplicationContext(), sValida, Toast.LENGTH_LONG).show();

                    if (oNegResp.sRespuesta.compareTo("0")==0 ) {
                        System.exit(0);
                    }
                    else{
                        finish();
                    }
                }else{

                    if (oNegResp.nResultado==2 ){
                        Toast.makeText(menusupervisor.this, S, Toast.LENGTH_LONG).show();
                        finish();
                    }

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

    public void LlamaBonoSupervisor(View view){
        Intent intent = new Intent(this, bonosupervisor.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaPrecalificacion(View view){
        Intent intent = new Intent(this, precalifnew.class);
        //Intent intent = new Intent(this, PreCalificacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sTipoPrecalif", "S");

        startActivity(intent);

    }

    public void LlamaSimuladorNuevo(View view){
        Intent intent = new Intent(this, simuladorlibre.class);
        //Intent intent = new Intent(this, PreCalificacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sTipoPrecalif", "S");

        startActivity(intent);

    }

    public void LlamaEntregaDinero(View view){
        Intent intent = new Intent(this, EntregaDinero.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaConsultaCliente(View view){
        Intent intent = new Intent(this, consultacliente.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

}
