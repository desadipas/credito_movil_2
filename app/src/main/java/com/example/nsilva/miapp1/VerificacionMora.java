package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class VerificacionMora extends AppCompatActivity implements LocationListener {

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
        setContentView(R.layout.activity_verificacion_mora);

        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDNI=intent.getStringExtra("sDNI");

        ValidaUsuario("2");


        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            //return;
        }
        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
                2000, 1, this);

    }

    @Override
    protected void onStart() {
        super.onStart();

        RecuperaNegocio();
    }

    protected void onPause() {
        super.onPause();
        //1

    }
    public void RecuperaNegocio(){


        final String Metodo = "RecuperaGestionMoraPersona";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaGestionMoraPersona";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDNI", sDNI); // Paso parametros al WS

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


                return;
            }

            //CARGA DATA

            TextView lblData2= (TextView) findViewById(R.id.TxtDoc);
            lblData2.setText(obj1.getProperty(1).toString());
            lblData2= (TextView) findViewById(R.id.TxtDiasAtraso);
            lblData2.setText(obj1.getProperty(0).toString());
            lblData2= (TextView) findViewById(R.id.TxtCliente);
            lblData2.setText(obj1.getProperty(2).toString());
            sLatitud=obj1.getProperty(6).toString();
            sLongitud=obj1.getProperty(7).toString();
            sCodAge=obj1.getProperty(8).toString();
            sCodCred=obj1.getProperty(9).toString();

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
                    .setTitle("Salir de Pantalla de Gestion de Mora")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            VerificacionMora.this.finish();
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

    public static boolean validarFecha(String fecha) {
        try {
            SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
            formatoFecha.setLenient(false);
            formatoFecha.parse(fecha);
        } catch (ParseException e) {
            return false;
        }
        return true;
    }

    public boolean ValidaDatos(){


        EditText TxtData = (EditText)findViewById(R.id.txtfeccomp);
        if ( validarFecha(TxtData.getText().toString()) == false ) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Fecha de Compromiso Incorrecta")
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

            TxtData.requestFocus();
            return  false;
        }


        TxtData = (EditText)findViewById(R.id.txtMontoComp);
        if ( isNumeric(TxtData.getText().toString()) == false ) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Compromiso Incorrecto")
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

            TxtData.requestFocus();
            return  false;
        }

        return true;
    }

    public  void Cancelar(View view){

        this.finish();
    }

    public void RegistraGestionMora(View view){

        if (ValidaDatos()==false){

            return;
        }

        final String Metodo = "RegistraGestionMora";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RegistraGestionMora";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("cDNI", sDNI); // Paso parametros al WS
            EditText TxtData = (EditText)findViewById(R.id.txtfeccomp);
            request.addProperty("dFechaComp",TxtData.getText().toString()); // Paso parametros al WS
            TxtData = (EditText)findViewById(R.id.txtMontoComp);
            request.addProperty("nMontoComp", TxtData.getText().toString()); // Paso parametros al WS
            TxtData = (EditText)findViewById(R.id.TxtComentario);
            request.addProperty("cComentario", TxtData.getText().toString()); // Paso parametros al WS
            request.addProperty("cCodUsu", G.GetUser()); // Paso parametros al WS
            if (Latitud==null){
                Latitud=0.0;
            }
            if (Longitud==null){
                Longitud=0.0;
            }

            request.addProperty("psLat", String.valueOf(Latitud)); // Paso parametros al WS
            request.addProperty("psLong", String.valueOf(Longitud)); // Paso parametros al WS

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

                if (obj1.getProperty(0).toString().compareTo("1")==0){
                    this.finish();
                }

                return;


            //lblData2.setText(obj1.getProperty(1).toString());

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }
    @Override
    public void onLocationChanged(Location location) {
        Latitud=location.getLatitude();
        Longitud=location.getLongitude();

        //  String msg = "New Latitude: " + location.getLatitude()
        //          + "New Longitude: " + location.getLongitude();

        //  Toast.makeText(getBaseContext(), msg, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {
        Toast.makeText(getBaseContext(), "Gps Encendido!! ",
                Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onProviderDisabled(String provider) {
        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
        startActivity(intent);
        Toast.makeText(getBaseContext(), "Gps Esta Apagado!! ",
                Toast.LENGTH_SHORT).show();
    }

}
