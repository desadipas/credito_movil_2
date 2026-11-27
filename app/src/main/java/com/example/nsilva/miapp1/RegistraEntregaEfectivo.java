package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class RegistraEntregaEfectivo extends AppCompatActivity {
    public ClaseGlobal G;
    public List<String> ArrCobrador;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;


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
        setContentView(R.layout.activity_registra_entrega_efectivo);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        //ValidaUsuario("4");



        CargaCobradores();

    }

    public void CargaCobradores(){


        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 97;
        CC.sToken = G.GetClave();
        CC.sCodUsu = G.GetUser();
        CC.nCodAge=Integer.valueOf(G.sCodAge);

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();


                if (oNegResp.nResultado==1 ){

                    ArrCobrador=new ArrayList<>();

                    int i;
                    for (i=0;i<oNegResp.oUsuarios.size() -1;i++){

                        ArrCobrador.add(oNegResp.oUsuarios.get(i).trim());
                    }
                    Spinner spCobrador = (Spinner)findViewById(R.id.spCobrador);

                    ArrayAdapter adapterGen = new ArrayAdapter<String>(RegistraEntregaEfectivo.this,
                            android.R.layout.simple_spinner_dropdown_item, ArrCobrador);
                    spCobrador.setAdapter(adapterGen);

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
    public static boolean isNumeric(String str)
    {
        try
        {
            double d = Double.parseDouble(str);
        }
        catch(NumberFormatException nfe)
        {
            return false;
        }
        return true;
    }

    public Boolean ValidaDatos(){

        EditText TxtData = (EditText)findViewById(R.id.TxtMonto);
        if (isNumeric(TxtData.getText().toString().trim())==false) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Valor de Monto A Entregar es Incorrecto")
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
            return false;
        }

        TxtData = (EditText)findViewById(R.id.TxtMonto);

        if (Double.parseDouble(TxtData.getText().toString().trim())<=0 ){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto a Entregar debe ser mayor a Cero")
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
            return false;
        }

        return  true;
    }


    public void RegistraEntregaEfectivoBoton(View view){

        if (ValidaDatos()==false){
            return;
        }

        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 96;
        CC.sToken = G.GetClave();
        CC.sCodUsu = G.GetUser();
        CC.nCodAge=Integer.valueOf( G.sCodAge);

        EditText TxtData = (EditText)findViewById(R.id.TxtMonto);
        DecimalFormat D;
        D=new DecimalFormat("###,###.00");
        try {
            CC.nPrestamo=D.parse(TxtData.getText().toString().trim()).doubleValue();
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Spinner spData = (Spinner)findViewById(R.id.spCobrador);
        CC.cDocPersona=spData.getSelectedItem().toString().trim();

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                AlertDialog.Builder builder = new AlertDialog.Builder(RegistraEntregaEfectivo.this);
                builder.setMessage(S)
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

                if (oNegResp.nResultado==1 ){
                    RegistraEntregaEfectivo.this.finish();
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



}
