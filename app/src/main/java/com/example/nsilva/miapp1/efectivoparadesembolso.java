package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class efectivoparadesembolso extends AppCompatActivity implements AdapterView.OnItemSelectedListener{
    public ClaseGlobal G;

    public List<String> ArrAsesores;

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
        setContentView(R.layout.activity_efectivoparadesembolso);



        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("4");



        CargaDesembolsadores();
        Spinner spnAsesores = (Spinner)findViewById(R.id.spnAsesores);
        ArrayAdapter adapterasesores = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrAsesores);
        spnAsesores.setAdapter(adapterasesores);

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Integer i;

        switch (parent.getId()){
            case R.id.spnAsesores:



                break;



        }
    }


    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }


    public void CargaDesembolsadores(){

        final String Metodo = "Movil2_RecuperaListadoDesembolsadores";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RecuperaListadoDesembolsadores";


        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            //request.addProperty("psCodZona", psCodZonas); // Paso parametros al WS
            //request.addProperty("sUser", G.GetUser()); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy );

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);

            SoapObject obj1 = (SoapObject) sobre.getResponse();
            ArrAsesores= new ArrayList<>();
            Integer i;
            for (i=0;i<obj1.getPropertyCount()-1;i++){

                ArrAsesores.add( obj1.getProperty(i).toString());
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void RegistraEntrega(View v){


        final String Metodo = "Movil2_RegistraEntregaEfectivo";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RegistraEntregaEfectivo";


        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            Spinner spData = (Spinner)findViewById(R.id.spnAsesores);
            request.addProperty("psCodUsu", spData.getSelectedItem().toString().trim());

            TextView txtmonto = (TextView)findViewById(R.id.txtmonto);
            request.addProperty("psMonto", txtmonto.getText().toString().trim());


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy );

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);

            SoapObject obj1 = (SoapObject) sobre.getResponse();



            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(obj1.getProperty(0).toString())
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

            Toast toast2 = Toast.makeText(getApplicationContext(), obj1.getProperty(0).toString(), Toast.LENGTH_LONG);
            toast2.show();

            toast2 = Toast.makeText(getApplicationContext(), obj1.getProperty(0).toString(), Toast.LENGTH_LONG);
            toast2.show();


            this.finish();


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }

}
