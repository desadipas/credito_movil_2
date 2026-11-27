package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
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

public class DetalleSuperv extends AppCompatActivity  {

    ImageView foto_gallery;
    public ClaseGlobal G;
    public String sCodPers;
    public String psComentario;
    public String sCodAge;
    public String sCodCred;
    public String sLatitud;
    public String sLongitud;
    public String sLatitudAct;
    public String sLongitudAct;
    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;
    public String sDNI;
    public String sImagen1;

    Uri selectedImage;
    private SharedPreferences mPrefs;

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
        setContentView(R.layout.activity_detalle_superv);


        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDNI=intent.getStringExtra("sDNI");

        ValidaUsuario("3");


        if (sDNI.trim().length()>0) {
            EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
            TxtData.setText( sDNI);

        }

        RecuperaNegocio();

    }


    public void RecuperaNegocio(){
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


        final String Metodo = "RecuperaVerificacionDatos";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaVerificacionDatos";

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

            sCodPers=obj1.getProperty(0).toString();
            //TextView lblData2= (TextView) findViewById(R.id.textView19);
            //lblData2.setText(obj1.getProperty(1).toString());

            TextView lblData2= (TextView) findViewById(R.id.LblCliente);
            lblData2.setText(obj1.getProperty(2).toString());
            psComentario=obj1.getProperty(3).toString();
            sCodAge=obj1.getProperty(4).toString();
            sCodCred=obj1.getProperty(5).toString();
            sLatitud=obj1.getProperty(6).toString();
            sLongitud=obj1.getProperty(7).toString();

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }
    }
    public void RecuperaDataNegocio(View view){

        RecuperaNegocio();

    }


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            new AlertDialog.Builder(this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Salir de Pantalla ")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            DetalleSuperv.this.finish();
                        }
                    })
                    .show();

            // Si el listener devuelve true, significa que el evento esta procesado, y nadie debe hacer nada mas
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }

    public void LlamaDetalleCredito(View view){
        Intent intent = new Intent(this, DetalleCredito.class);
        intent.putExtra("DatosGloables", G);

        intent.putExtra("nCodAge", sCodAge);
        intent.putExtra("nCodCred", sCodCred);

        startActivity(intent);

    }

    public void LlamaAMapa(View view){
        Double dLat;
        Double dLong;
        dLat=Double.valueOf(sLatitud).doubleValue();
        dLong=Double.valueOf(sLongitud).doubleValue();
        dLat=dLat-0.0001;
        sLatitudAct=dLat.toString();
        sLongitudAct=dLong.toString();

        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        startActivity(intent);


    }

    public void LlamaRuta(View view){

        sLatitudAct=Double.toString(Latitud);
        sLongitudAct=Double.toString(Longitud);

        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        startActivity(intent);

    }

    public void LlamaVerFotos(View view){

        Intent intent = new Intent(this, VerFotos.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("nCodAge", sCodAge);
        intent.putExtra("nCodCred", sCodCred);

        startActivity(intent);



    }



}
