package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class ActualizaMovil extends AppCompatActivity {

    public ClaseGlobal G;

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
        setContentView(R.layout.activity_actualiza_movil);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        String sValida;

        ValidaUsuario("2");


    }

    public void RecuperaDataNegocio(View view){

        TextView lblData = (TextView)findViewById(R.id.LblCliente);
        lblData.setText("");

        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        if (txtDocB.getText().length()!= 8) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento debe ser de 8 digitos")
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

            txtDocB.requestFocus();
            return;
        }


        final String Metodo = "RecuperaDatosActualizaTelefonoYBanco";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaDatosActualizaTelefonoYBanco";

        String url = G.GetURL();

        try {

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", txtDoc.getText().toString()); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            //Carga Data
            if (obj1.getProperty(1) == null) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("No se encontró Datos")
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

                txtDocB.requestFocus();
                return;
            }

            //CARGA DATA


            TextView lblData2= (TextView) findViewById(R.id.LblCliente);
            lblData2.setText(obj1.getProperty(0).toString());

            EditText TxtMov = (EditText) findViewById(R.id.TxtNumeroCel);
            TxtMov.setText(obj1.getProperty(1).toString());

            TxtMov = (EditText) findViewById(R.id.TxtBanco);
            TxtMov.setText(obj1.getProperty(2).toString());

            TxtMov = (EditText) findViewById(R.id.txtNumCta);
            TxtMov.setText(obj1.getProperty(3).toString());


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void LimpiaPantalla(View view){
        TextView lblData = (TextView)findViewById(R.id.LblCliente);
        lblData.setText("");
        EditText TxtMov = (EditText) findViewById(R.id.TxtNumeroCel);
        TxtMov.setText("");
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        txtDocB.setText("");
        txtDocB.requestFocus();
    }

    public void ActualizaMovil(View view){

        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        if (txtDocB.getText().length()!= 8) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento debe ser de 8 digitos")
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

            txtDocB.requestFocus();
            return;
        }


        final String Metodo = "RegistraActualizacionTelefonoYBanco";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RegistraActualizacionTelefonoYBanco";

        String url = G.GetURL();

        try {



            SoapObject request = new SoapObject(namespace, Metodo);

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
            request.addProperty("psDoc", txtDoc.getText().toString());
            txtDoc = (EditText) findViewById(R.id.TxtNumeroCel);
            request.addProperty("psMovil", txtDoc.getText().toString());
            txtDoc = (EditText) findViewById(R.id.TxtBanco);
            request.addProperty("psNomBanco", txtDoc.getText().toString());
            txtDoc = (EditText) findViewById(R.id.txtNumCta);
            request.addProperty("psCtaAho", txtDoc.getText().toString());


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            //Carga Data
            if (obj1.getProperty(1) == null) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("No se encontró Datos")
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

                txtDocB.requestFocus();
                return;
            }

            //CARGA DATA
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage(obj1.getProperty(1).toString())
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


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }
    }

    public void EnviaSMSUltimoPago(View view){

        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        if (txtDocB.getText().length()!= 8) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento debe ser de 8 digitos")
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

            txtDocB.requestFocus();
            return;
        }


        final String Metodo = "RegistraVerificacionCelular";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RegistraVerificacionCelular";

        String url = G.GetURL();

        try {



            SoapObject request = new SoapObject(namespace, Metodo);

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
            request.addProperty("psDoc", txtDoc.getText().toString());
            request.addProperty("psCodUsu", G.GetUser());


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();


            //CARGA DATA
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(obj1.getProperty(1).toString())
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




        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }
    }
}
