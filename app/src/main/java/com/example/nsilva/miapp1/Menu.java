package com.example.nsilva.miapp1;

import android.Manifest;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.util.Timer;
import java.util.TimerTask;

public class Menu extends AppCompatActivity implements LocationListener {
    public static final String EXTRA_MESSAGE = "com.example.myfirstapp.MESSAGE";
    public ClaseGlobal G;
    public Double Latitud=0.0;
    public Double Longitud=0.00;

    TextToSpeech t1;
    Timer timer;
    TimerTask Mitarea;
    String toSpeak;
    int nSonido=0;
    public void IniciarTimer(){

        if(timer != null){
            timer.cancel();
        }
        timer = new Timer();
        Mitarea= new TimerTask() {
            @Override
            public void run() {
                ValidaChats();

                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {
                        if (toSpeak.length()>0 ){
                            Toast.makeText(getApplicationContext(), toSpeak,Toast.LENGTH_LONG).show();
                        }

                    }});
            }
        };

        //singleshot delay 1000 ms
        timer.schedule(Mitarea, 1000,5000);

    }
    public LocationManager locationManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        /*
        t1=new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if(status != TextToSpeech.ERROR) {
                    t1.setLanguage(Locale.ENGLISH);
                }
            }
        });

        */
        IniciarTimer();

        try{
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
                    60000, 1, this);

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void DetenerTimer(){

        if (timer!=null){
            timer.cancel();
            timer = null;
        }

    }

    @Override
    protected void onStart() {
        super.onStart();

        //IniciarTimer();

    }

    @Override
    protected void onPause() {
        super.onPause();

        //DetenerTimer();

    }


    public void ValidaChats(){

        final String Metodo = "ValidaChatNOLeidos";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/ValidaChatNOLeidos";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psUsuario", G.GetUser()); // Paso parametros al WS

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
            String sData;
            sData=obj1.getProperty(0).toString();

            if (sData.compareTo("0")!=0) {

                toSpeak = sData;
                //t1.speak(toSpeak, TextToSpeech.QUEUE_FLUSH, null);

                if (nSonido==0){
                    MediaPlayer mp = MediaPlayer.create(this, R.raw.callverif);
                    mp.start();
                    nSonido=1;

                }

                /*
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage(toSpeak)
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
                */

            }else{

                toSpeak="";
                nSonido=0;
            }

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }

    public void LlamaPrecalificacion(View view){
        Intent intent = new Intent(this, PreCalificacion.class);
        String message = "Hola";
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaPersona(View view){
        Intent intent = new Intent(this, Persona.class);
        String message = "Hola";
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaNegocio(View view){
        Intent intent = new Intent(this, Negocio.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaSubirFotos(View view){
        Intent intent = new Intent(this, SubirFotos.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);

    }

    public void LlamaRegistrarSolicitud(View view){
        Intent intent = new Intent(this, SolCred.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaListaPagos(View view){
        Intent intent = new Intent(this, ListaPagos.class);
        intent.putExtra("sCastigo", "0");
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaVerificacionDom(View view){
        Intent intent = new Intent(this, VerificDom.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDNI", "");

        startActivity(intent);

    }

    public void LlamaListadoSupervisor(View view){
        Intent intent = new Intent(this, ListadoSupervisor.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }


    public void LlamaAprobacionCredito(View view){
        Intent intent = new Intent(this, AprobacionCredito.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDNI", "");

        startActivity(intent);

    }

    public void LlamaBandejaDesembolsos(View view){
        Intent intent = new Intent(this, bandejadesembolso.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaListaVerificacionDom(View view){
        Intent intent = new Intent(this, ListaVerificacion.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaSimulador(View view){
        Intent intent = new Intent(this, Simulador.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaActualizarMovil(View view){
        Intent intent = new Intent(this, ActualizaMovil.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaEnvioSMS(View view){
        Intent intent = new Intent(this, EnvioSMS.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaAmpliarCredito(View view){
        Intent intent = new Intent(this, SolicAmpliacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDoc", "");
        startActivity(intent);

    }



    public void LlamaAprobarAmpliacion(View view){
        Intent intent = new Intent(this, aprobarampliacion.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }


    public void LlamaGestionMora(View view){
        Intent intent = new Intent(this, ListaMora.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sCastigo", "0");
        startActivity(intent);

    }


    public void LlamaGestionCastigo(View view){
        Intent intent = new Intent(this, ListaPagos.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sCastigo", "1");
        startActivity(intent);

    }

    public void LlamaCambioClave(View view){
        Intent intent = new Intent(this, CambioClave2.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaEfectivoParaDesembolso(View view){
        Intent intent = new Intent(this, efectivoparadesembolso.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }


    public void LlamaEntregaDinero(View view){
        Intent intent = new Intent(this, EntregaDinero.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaEntregaDineroAdmin(View view){
        Intent intent = new Intent(this, RegistraEntregaEfectivo.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaProspectos(View view){
        Intent intent = new Intent(this, prospectos.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaRealizaAmpliacion(View view){
        Intent intent = new Intent(this, ampliacion.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }


    public void LlamaChatClientes(View view){
        Intent intent = new Intent(this, ListaCabeceraChat2.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaIndicadores(View view){
        Intent intent = new Intent(this, indicadores.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaResumenCobranza(View view){
        Intent intent = new Intent(this, resumencobranza.class);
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


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            new AlertDialog.Builder(this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Salir de la Aplicacion")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            Menu.this.finish();
                        }
                    })
                    .show();

            // Si el listener devuelve true, significa que el evento esta procesado, y nadie debe hacer nada mas
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }

    public void RegistraGPS(){

        final String Metodo = "RegistraGPS";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RegistraGPS";
        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("sUser", G.GetUser()); // Paso parametros al WS
            request.addProperty("psLatitud", Double.toString(Latitud)); // Paso parametros al WS
            request.addProperty("psLongitud", Double.toString(Longitud)); // Paso parametros al WS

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

            // Resultado
            //SoapPrimitive resultado = (SoapPrimitive) sobre.getResponse();

            //TextView textView = (TextView) findViewById(R.id.textView8);
            //textView.setText(resultado.toString());

            SoapObject obj1 = (SoapObject) sobre.getResponse();



        } catch (Exception e) {
            TextView textView = (TextView) findViewById(R.id.textView8);
            textView.setText(e.getMessage());
        }


    }


    @Override
    public void onLocationChanged(Location location) {

        Latitud=location.getLatitude();
        Longitud=location.getLongitude();

        //Registra Ubicacion
        RegistraGPS();

    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {

    }

    @Override
    public void onProviderDisabled(String provider) {

        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
        startActivity(intent);
        Toast.makeText(getBaseContext(), "Gps Esta Apagado!! puede ocacionar problemas con la Aplicacion por favor encienda el GPS ",
                Toast.LENGTH_SHORT).show();


    }
}
