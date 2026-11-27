package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.ui.BandejaAbonarGrupal;
import com.example.nsilva.miapp1.ui.BandejaAprobacionGrupo;
import com.example.nsilva.miapp1.ui.BandejaAprobacionVacaciones;
import com.example.nsilva.miapp1.ui.BandejaAsignarAsesorGrupo;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class menuadministrador extends AppCompatActivity {
    public ClaseGlobal G;
    String sValida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menuadministrador);

        Intent intent = getIntent();
        G = (ClaseGlobal) getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("4");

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
                        Toast.makeText(menuadministrador.this , S, Toast.LENGTH_LONG).show();
                        finish();
                    }

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException) {

                    Toast.makeText(menuadministrador.this , t.getMessage(), Toast.LENGTH_LONG).show();
                    finish();

                } else {
                    Toast.makeText(menuadministrador.this , t.getMessage(), Toast.LENGTH_LONG).show();
                    finish();

                }
            }
        });


    }

    public void LlamaAprobacionCredito(View view){
        Intent intent = new Intent(this, AprobacionCredito.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDNI", "");

        startActivity(intent);

    }

    public void LlamaCambioTasa(View view) {
        Intent intent = new Intent(this, cambiotasa.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaAprobarAmpliacion(View view){
        Intent intent = new Intent(this, aprobarampliacion.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaAmpliaLinea(View view){
        Intent intent = new Intent(this, cambiolinea.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaRegsitraExcepcion(View view){
        Intent intent = new Intent(this, registraexcepcion.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaAnulaDesembolso(View view){
        Intent intent = new Intent(this, AnulaDesembolso.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaConsultaCliente(View view){
        Intent intent = new Intent(this, consultacliente.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaAsignaAsesor(View view){
        Intent intent = new Intent(this, bandejaasignacionasesor.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaAbonoParaDesembolso(View view){
        Intent intent = new Intent(this, AbonaDesembolsador.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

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

    public void LlamaActualizaDirecciones(View view){
        Intent intent = new Intent(this, actualizadirecciones.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);


    }

    public void LlamaActualizaImeiCierre(View view){
        Intent intent = new Intent(this, HabilitarCierreIMEI.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);


    }

    public void LLamaActualizaCelular(View view){
        Intent intent = new Intent(this, ActualizaCelularCliente.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaAprobacionCreditoGrupo(View view){
        Intent intent = new Intent(this, BandejaAprobacionGrupo.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaAsignaAsesorGrupo(View view){
        Intent intent = new Intent(this, BandejaAsignarAsesorGrupo.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaAbonarCreditoGrupo(View view){
        Intent intent = new Intent(this, BandejaAbonarGrupal.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaAprobacionVacaciones(View view){
        Intent intent = new Intent(this, BandejaAprobacionVacaciones.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaOperEspecAdm(View view){

        Intent intent = new Intent(this, CambiaTipoAmpliado.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);
    }

    public void LlamaBandejaKeynua(View view){

        Intent intent = new Intent(this, Bandejacredkeynua.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);
    }
}
