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


public class AnulaDesembolso extends AppCompatActivity {
    public ClaseGlobal G;
    public String sTransaccion;
    public String sAmpliacion;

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
        setContentView(R.layout.activity_anula_desembolso);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        String sValida;
        ValidaUsuario("3");



    }

    public void RecuperaDatos(View view){
        TextView TxtData;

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

            TxtData = (TextView)findViewById(R.id.txtNumTran);
            TxtData.setText("");
            sTransaccion="";
            TxtData = (TextView)findViewById(R.id.txtfecha);
            TxtData.setText("");
            TxtData = (TextView)findViewById(R.id.txtcred);
            TxtData.setText("");
            TxtData = (TextView)findViewById(R.id.txtmonto);
            TxtData.setText("");
            TxtData = (TextView)findViewById(R.id.txtcliente);
            TxtData.setText("");
            TxtData = (TextView)findViewById(R.id.txtdni);
            TxtData.setText("");
            TxtData = (TextView)findViewById(R.id.txttipodesemb);
            TxtData.setText("");
            sAmpliacion="";
            TxtData = (TextView)findViewById(R.id.txtUsuDem);
            TxtData.setText("");

            return;
        }


        final String Metodo = "RecuperaAnulaDesembolso";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaAnulaDesembolso";

        String url = G.GetURL();

        try {

            EditText txtDoc = (EditText)findViewById(R.id.TxtDoc);

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", txtDoc.getText().toString()); // Paso parametros al WS
            request.addProperty("psUser", G.sUser); // Paso parametros al WS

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

            //Carga Data
            if (obj1.getProperty(1)==null) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("No se encontró al Cliente")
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

                TxtData = (TextView)findViewById(R.id.txtNumTran);
                TxtData.setText("");
                sTransaccion="";
                TxtData = (TextView)findViewById(R.id.txtfecha);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtcred);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtmonto);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtcliente);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtdni);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txttipodesemb);
                TxtData.setText("");
                sAmpliacion="";
                TxtData = (TextView)findViewById(R.id.txtUsuDem);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtalerta);
                TxtData.setText("");


                return;
            }

            if (obj1.getProperty(0).toString().length()==0) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("No se encontró al Cliente")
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

                TxtData = (TextView)findViewById(R.id.txtNumTran);
                TxtData.setText("");
                sTransaccion="";
                TxtData = (TextView)findViewById(R.id.txtfecha);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtcred);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtmonto);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtcliente);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtdni);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txttipodesemb);
                TxtData.setText("");
                sAmpliacion="";
                TxtData = (TextView)findViewById(R.id.txtUsuDem);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtalerta);
                TxtData.setText("");


                return;
            }

            TxtData = (TextView)findViewById(R.id.txtNumTran);
            TxtData.setText("Transaccion : " + obj1.getProperty(0).toString());
            sTransaccion=obj1.getProperty(0).toString();
            TxtData = (TextView)findViewById(R.id.txtfecha);
            TxtData.setText("Fecha: " +obj1.getProperty(1).toString());
            TxtData = (TextView)findViewById(R.id.txtcred);
            TxtData.setText("Credito : " +obj1.getProperty(3).toString());
            TxtData = (TextView)findViewById(R.id.txtmonto);
            TxtData.setText("Monto : " +obj1.getProperty(4).toString());
            TxtData = (TextView)findViewById(R.id.txtcliente);
            TxtData.setText("Cliente : " +obj1.getProperty(6).toString());
            TxtData = (TextView)findViewById(R.id.txtdni);
            TxtData.setText("DNI : " +obj1.getProperty(7).toString());
            TxtData = (TextView)findViewById(R.id.txttipodesemb);
            TxtData.setText("Tipo Desembolso : " +obj1.getProperty(8).toString());
            sAmpliacion=obj1.getProperty(8).toString();
            TxtData = (TextView)findViewById(R.id.txtUsuDem);
            TxtData.setText("Usuario : " +obj1.getProperty(5).toString());

            if (TxtData.getText().toString().trim().compareTo(G.sUser)==0) {

                TxtData = (TextView)findViewById(R.id.txtalerta);
                TxtData.setText("Tenga Cuidado Usted no hizo este Desembolso");
            }
            else{
                TxtData = (TextView)findViewById(R.id.txtalerta);
                TxtData.setText("");

            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

        }

        public void SIAnulaDesembolso(){

            final String Metodo = "AnulaDesembolso";
            final String namespace = "http://tempuri.org/";
            final String accionSoap = "http://tempuri.org/AnulaDesembolso";

            String url = G.GetURL();

            try {

                SoapObject request = new SoapObject(namespace, Metodo);
                request.addProperty("nNumTran", sTransaccion.toString().trim()); // Paso parametros al WS
                request.addProperty("nAmpliacion", sAmpliacion.toString().trim()); // Paso parametros al WS
                request.addProperty("psUser", G.sUser); // Paso parametros al WS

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

                TextView TxtData;
                TxtData = (TextView)findViewById(R.id.txtNumTran);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtfecha);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtcred);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtmonto);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtcliente);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtdni);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txttipodesemb);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtUsuDem);
                TxtData.setText("");
                TxtData = (TextView)findViewById(R.id.txtalerta);
                TxtData.setText("");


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

    public void AnulaDesembolso(View view){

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

        TextView txtNumTran = (TextView)findViewById(R.id.txtNumTran);
        if (txtNumTran.getText().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Transaccion no se cargó bien")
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

        TextView TxtData = (TextView)findViewById(R.id.txtcliente);

        //Put up the Yes/No message box
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Anular el Desembolso del Cliente "+TxtData.getText().toString() +", Está Seguro que Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something

                        SIAnulaDesembolso();

                    }
                })
                .setNegativeButton("No", null)						//Do nothing on no
                .show();



    }


}
