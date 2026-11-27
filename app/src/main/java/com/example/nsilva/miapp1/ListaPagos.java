package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;

public class ListaPagos extends AppCompatActivity implements AdapterView.OnItemClickListener,LocationListener {

    public ClaseGlobal G;
    public Pagos oPago;
    public ArrayList<Pagos> ArrPagos;
    public String sCastigo;
    public LocationManager locationManager;
    public LocationListener Loclistener;
    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;
    public Double Latitud;
    public Double Longitud;
    public String sCodAgeItem;
    public String sCodCredItem;
    public  int positionItem=-1;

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
        setContentView(R.layout.activity_lista_pagos);

        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sCastigo=(String)getIntent().getStringExtra("sCastigo");

        ValidaUsuario("2");


        if (sCastigo.compareTo("0")==0) {
            CargaPagos();
        }
        else{
            CargaCastigos();
        }


        ListView ListaData = (ListView)findViewById(R.id.lstPagos);
        ListaData.setOnItemClickListener(this);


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

            //locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,120000, 1, this);

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    @Override
    protected void onStart() {
        super.onStart();


        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        if (sCastigo.compareTo("0")==0) {
            //CargaPagos();

            if (positionItem>-1) {
                CargaPagosItem();
            }
        }
        else{
            CargaCastigos();
        }


    }

    private void showAlert() {
        final AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("Habilitar Localizacion")
                .setMessage("Su ubicación esta desactivada.\npor favor active su ubicación " +
                        "usa esta app")
                .setPositiveButton("Configuración de ubicación", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                        Intent myIntent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                        startActivity(myIntent);
                    }
                })
                .setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                    }
                });
        dialog.show();
    }

    private boolean checkLocation() {
        if (!isLocationEnabled())
            showAlert();
        return isLocationEnabled();
    }

    private boolean isLocationEnabled() {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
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
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Integer i;


        try{



            switch (parent.getId()){
                case R.id.lstPagos:

                    Intent intent = new Intent(this, PagoCredito.class);
                    intent.putExtra("DatosGloables", G);

                    oPago=new Pagos();
                    oPago=ArrPagos.get(position);
                    intent.putExtra("nCodAge", oPago.GetCodAge());
                    intent.putExtra("nCodCred", oPago.GetCredito());
                    intent.putExtra("DataCredito", oPago);

                    sCodCredItem=oPago.GetCredito();
                    sCodAgeItem=oPago.GetCodAge();
                    positionItem=position;

                    startActivity(intent);


                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void CargaPagosItem(){
        int i;

        final String Metodo = "RecuperaPagosListaItem";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaPagosListaItem";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psEstado", "4"); // Paso parametros al WS
            request.addProperty("sCodAge", sCodAgeItem); // Paso parametros al WS
            request.addProperty("sCodCred", sCodCredItem); // Paso parametros al WS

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

                //******Cliente


            ArrPagos.get(positionItem).SetCliente(obj1.getProperty(0).toString());

                //******FechaVencimiento
            ArrPagos.get(positionItem).SetFecha(obj1.getProperty(1).toString());
                //******nMontoCuota
            ArrPagos.get(positionItem).SetMonto(obj1.getProperty(2).toString());
                //******nCodCred
            ArrPagos.get(positionItem).SetCredito(obj1.getProperty(3).toString());
                //******nPrestamo
            ArrPagos.get(positionItem).SetPrestamo(obj1.getProperty(4).toString());
                //cMovil1
                //oPago.SetMovil1(ObtenerCampo(6,sData));
                //cZonaPersona
                //oPago.SetZonaPersona(ObtenerCampo(7,sData));
                //cDireccionDom
                //oPago.SetZonaDireccionDom(ObtenerCampo(8,sData));
                //cZonaNegocio
                //oPago.SetZonaZonaNegocio(ObtenerCampo(9,sData));
                //cDirecNeg
                //oPago.SetDirecNeg(ObtenerCampo(10,sData));
                //nNroProxCuota
                //oPago.SetNroProxCuota(ObtenerCampo(11,sData));
                //nDeudaAtrasada
                //oPago.SetDeudaAtrasada(ObtenerCampo(12,sData));
                //nDiasAtraso
                //oPago.SetnDiasAtraso(ObtenerCampo(13,sData));
                //UltFecCob
            ArrPagos.get(positionItem).SetUltFecCob(obj1.getProperty(13).toString());
                //cReferenciaNeg
                //oPago.SetReferencia(ObtenerCampo(15,sData));
                //cRazonSocial
                //oPago.SetRazonSocial(ObtenerCampo(16,sData));
                //cMovil2
                //oPago.SetMovil2(ObtenerCampo(17,sData));
                //nCodAge
            ArrPagos.get(positionItem).SetCodAge(obj1.getProperty(17).toString());
                //MontoCancelaCuota
                //oPago.SetMontoCancelaCuota(ObtenerCampo(19,sData));
                //MontoCancelaCredito
                //oPago.SetMontoCancelaCredito(ObtenerCampo(20,sData));
                //Ampliacion
            ArrPagos.get(positionItem).SetAmpliacion(obj1.getProperty(20).toString());
                //Documento
            ArrPagos.get(positionItem).SetDocumento(obj1.getProperty(21).toString());
                //Latitud
                //oPago.SetLatitud(ObtenerCampo(23,sData));
                //Longitud
                //oPago.SetLongitud(ObtenerCampo(24,sData));


            ListView ListaData = (ListView)findViewById(R.id.lstPagos);
            ListaData.setAdapter(new ClsListaPagosAdapter(this,ArrPagos));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void CargaPagos(){
        int i;

        final String Metodo = "RecuperaPagosListaXProducto";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaPagosListaXProducto";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psEstado", "4"); // Paso parametros al WS
            request.addProperty("psUsuCob", G.GetUser()); // Paso parametros al WS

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

            ArrPagos=new ArrayList<>();

            for (i=0;i<obj1.getPropertyCount()-1;i++){
                oPago=new Pagos();
                sData=obj1.getProperty(i).toString();
                //******Cliente
                oPago.SetCliente(ObtenerCampo(1,sData));

                //******FechaVencimiento
                oPago.SetFecha(ObtenerCampo(2,sData));
                //******nMontoCuota
                oPago.SetMonto(ObtenerCampo(3,sData));
                //******nCodCred
                oPago.SetCredito(ObtenerCampo(4,sData));
                //******nPrestamo
                oPago.SetPrestamo(ObtenerCampo(5,sData));
                //cMovil1
                //oPago.SetMovil1(ObtenerCampo(6,sData));
                //cZonaPersona
                //oPago.SetZonaPersona(ObtenerCampo(7,sData));
                //cDireccionDom
                //oPago.SetZonaDireccionDom(ObtenerCampo(8,sData));
                //cZonaNegocio
                //oPago.SetZonaZonaNegocio(ObtenerCampo(9,sData));
                //cDirecNeg
                //oPago.SetDirecNeg(ObtenerCampo(10,sData));
                //nNroProxCuota
                //oPago.SetNroProxCuota(ObtenerCampo(11,sData));
                //nDeudaAtrasada
                //oPago.SetDeudaAtrasada(ObtenerCampo(12,sData));
                //nDiasAtraso
                //oPago.SetnDiasAtraso(ObtenerCampo(13,sData));
                //UltFecCob
                oPago.SetUltFecCob(ObtenerCampo(14,sData));
                //cReferenciaNeg
                //oPago.SetReferencia(ObtenerCampo(15,sData));
                //cRazonSocial
                //oPago.SetRazonSocial(ObtenerCampo(16,sData));
                //cMovil2
                //oPago.SetMovil2(ObtenerCampo(17,sData));
                //nCodAge
                oPago.SetCodAge(ObtenerCampo(18,sData));
                //MontoCancelaCuota
                //oPago.SetMontoCancelaCuota(ObtenerCampo(19,sData));
                //MontoCancelaCredito
                //oPago.SetMontoCancelaCredito(ObtenerCampo(20,sData));
                //Ampliacion
                oPago.SetAmpliacion(ObtenerCampo(21,sData));
                //Documento
                oPago.SetDocumento(ObtenerCampo(22,sData));
                //Latitud
                //oPago.SetLatitud(ObtenerCampo(23,sData));
                //Longitud
                //oPago.SetLongitud(ObtenerCampo(24,sData));

                ArrPagos.add(oPago);

            }

            ListView ListaData = (ListView)findViewById(R.id.lstPagos);
            ListaData.setAdapter(new ClsListaPagosAdapter(this,ArrPagos));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void CargaPagosApe(View v){
        int i;

        final String Metodo = "RecuperaPagosXApe";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaPagosXApe";

        String url = G.GetURL();

        try {

            EditText txtape = (EditText)findViewById(R.id.txtape);
            if (txtape.getText().toString().trim().length()==0){
                CargaPagos();
                return;
            }

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psEstado", "4"); // Paso parametros al WS
            request.addProperty("psUsuCob", G.GetUser()); // Paso parametros al WS
            request.addProperty("psApe", txtape.getText().toString().trim()); // Paso parametros al WS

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
            ArrPagos=new ArrayList<>();

            if (obj1==null){
                ListView ListaData = (ListView)findViewById(R.id.lstPagos);
                ListaData.setAdapter(new ClsListaPagosAdapter(this,ArrPagos));

                return;
            }

            for (i=0;i<obj1.getPropertyCount()-1;i++){
                oPago=new Pagos();
                sData=obj1.getProperty(i).toString();
                //Cliente
                oPago.SetCliente(ObtenerCampo(1,sData));

                //FechaVencimiento
                oPago.SetFecha(ObtenerCampo(2,sData));
                //nMontoCuota
                oPago.SetMonto(ObtenerCampo(3,sData));
                //nCodCred
                oPago.SetCredito(ObtenerCampo(4,sData));
                //nPrestamo
                oPago.SetPrestamo(ObtenerCampo(5,sData));
                //cMovil1
                oPago.SetMovil1(ObtenerCampo(6,sData));
                //cZonaPersona
                oPago.SetZonaPersona(ObtenerCampo(7,sData));
                //cDireccionDom
                oPago.SetZonaDireccionDom(ObtenerCampo(8,sData));
                //cZonaNegocio
                oPago.SetZonaZonaNegocio(ObtenerCampo(9,sData));
                //cDirecNeg
                oPago.SetDirecNeg(ObtenerCampo(10,sData));
                //nNroProxCuota
                oPago.SetNroProxCuota(ObtenerCampo(11,sData));
                //nDeudaAtrasada
                oPago.SetDeudaAtrasada(ObtenerCampo(12,sData));
                //nDiasAtraso
                oPago.SetnDiasAtraso(ObtenerCampo(13,sData));
                //UltFecCob
                oPago.SetUltFecCob(ObtenerCampo(14,sData));
                //cReferenciaNeg
                oPago.SetReferencia(ObtenerCampo(15,sData));
                //cRazonSocial
                oPago.SetRazonSocial(ObtenerCampo(16,sData));
                //cMovil2
                oPago.SetMovil2(ObtenerCampo(17,sData));
                //nCodAge
                oPago.SetCodAge(ObtenerCampo(18,sData));
                //MontoCancelaCuota
                oPago.SetMontoCancelaCuota(ObtenerCampo(19,sData));
                //MontoCancelaCredito
                oPago.SetMontoCancelaCredito(ObtenerCampo(20,sData));
                //Ampliacion
                oPago.SetAmpliacion(ObtenerCampo(21,sData));

                ArrPagos.add(oPago);

            }

            ListView ListaData = (ListView)findViewById(R.id.lstPagos);
            ListaData.setAdapter(new ClsListaPagosAdapter(this,ArrPagos));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void CargaCastigos(){
        int i;

        final String Metodo = "RecuperaCastigos";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaCastigos";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psEstado", "4"); // Paso parametros al WS
            request.addProperty("psUsuCob", G.GetUser()); // Paso parametros al WS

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
            ArrPagos=new ArrayList<>();

            for (i=0;i<obj1.getPropertyCount()-1;i++){
                oPago=new Pagos();
                sData=obj1.getProperty(i).toString();
                //Cliente
                oPago.SetCliente(ObtenerCampo(1,sData));

                //FechaVencimiento
                oPago.SetFecha(ObtenerCampo(2,sData));
                //nMontoCuota
                oPago.SetMonto(ObtenerCampo(3,sData));
                //nCodCred
                oPago.SetCredito(ObtenerCampo(4,sData));
                //nPrestamo
                oPago.SetPrestamo(ObtenerCampo(5,sData));
                //cMovil1
                oPago.SetMovil1(ObtenerCampo(6,sData));
                //cZonaPersona
                oPago.SetZonaPersona(ObtenerCampo(7,sData));
                //cDireccionDom
                oPago.SetZonaDireccionDom(ObtenerCampo(8,sData));
                //cZonaNegocio
                oPago.SetZonaZonaNegocio(ObtenerCampo(9,sData));
                //cDirecNeg
                oPago.SetDirecNeg(ObtenerCampo(10,sData));
                //nNroProxCuota
                oPago.SetNroProxCuota(ObtenerCampo(11,sData));
                //nDeudaAtrasada
                oPago.SetDeudaAtrasada(ObtenerCampo(12,sData));
                //nDiasAtraso
                oPago.SetnDiasAtraso(ObtenerCampo(13,sData));
                //UltFecCob
                oPago.SetUltFecCob(ObtenerCampo(14,sData));
                //cReferenciaNeg
                oPago.SetReferencia(ObtenerCampo(15,sData));
                //cRazonSocial
                oPago.SetRazonSocial(ObtenerCampo(16,sData));
                //cMovil2
                oPago.SetMovil2(ObtenerCampo(17,sData));
                //nCodAge
                oPago.SetCodAge(ObtenerCampo(18,sData));
                //MontoCancelaCuota
                oPago.SetMontoCancelaCuota(ObtenerCampo(19,sData));
                //MontoCancelaCredito
                oPago.SetMontoCancelaCredito(ObtenerCampo(20,sData));
                //Ampliacion
                oPago.SetAmpliacion(ObtenerCampo(21,sData));

                ArrPagos.add(oPago);

            }

            ListView ListaData = (ListView)findViewById(R.id.lstPagos);
            ListaData.setAdapter(new ClsListaPagosAdapter(this,ArrPagos));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }


    public String ObtenerCampo(int pNumCampo, String psData){
        int i;
        int nNumCampo;

        String sValor;
        sValor="";
        nNumCampo=1;

        for (i=0;i<psData.length();i++) {

            if (psData.substring(i,i+1).compareTo(";")==0){
                   if (nNumCampo==pNumCampo){
                       return sValor;
                   }
                   else{
                       sValor="";
                       nNumCampo=nNumCampo+1;
                   }
            }
            else {
                sValor = sValor.concat(psData.substring(i, i+1));
            }

        }

        return sValor;
    }


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            new AlertDialog.Builder(this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Salir de Pantalla de Pagos")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            ListaPagos.this.finish();
                        }
                    })
                    .show();

            // Si el listener devuelve true, significa que el evento esta procesado, y nadie debe hacer nada mas
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public void onLocationChanged(Location location) {

        //Latitud=location.getLatitude();
        //Longitud=location.getLongitude();

        //RegistraGPS();
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {

    }

    @Override
    public void onProviderDisabled(String provider) {

    }
}
