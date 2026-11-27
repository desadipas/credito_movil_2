package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class negocio2 extends AppCompatActivity implements AdapterView.OnItemSelectedListener,LocationListener {

    public ClaseGlobal G;
    public List<String> ArrZonas;
    public List<String> ArrDistritos;
    public List<String> ArrActEcon;
    public String psNuevo;
    public String sCodEval;
    public String vDoc;
    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;
    public int nIndexFoto;
    ImageView iv;

    Bitmap bitmapDN1;
    Bitmap bitmapDN2;
    Bitmap bitmapFachadaNeg;
    Bitmap bitmapFotoNeg1;
    Bitmap bitmapFotoNeg2;
    Bitmap bitmapFotoNeg3;
    Bitmap bitmapFotoNeg4;
    Bitmap bitmapOtrosDocs1;
    Bitmap bitmapOtrosDocs2;

    Uri selectedImage;
    private String mDirAbsoluto = null;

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
        setContentView(R.layout.activity_negocio2);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");

        nIndexFoto=0;

        bitmapDN1=null;
        bitmapDN2=null;
        bitmapFachadaNeg=null;
        bitmapFotoNeg1=null;
        bitmapFotoNeg2=null;
        bitmapFotoNeg3=null;
        bitmapFotoNeg4=null;
        bitmapOtrosDocs1=null;
        bitmapOtrosDocs2=null;

        ValidaUsuario("1");


        Spinner spZonas = (Spinner)findViewById(R.id.cboDist);
        spZonas.setOnItemSelectedListener(this);
        ArrDistritos=new ArrayList<>();
        CargaDistritos();
        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrDistritos);
        spZonas.setAdapter(adapter);

        CargaActividadEconomica();

       psNuevo="0";


        HabilitaPantalla(false);

        if (vDoc!=null){
            if (vDoc.length()==8) {

                LimpiaPantalla();
                HabilitaPantalla(true);
                EditText txtData = (EditText)findViewById(R.id.TxtDoc);
                txtData.setText(vDoc);
                txtData = (EditText)findViewById(R.id.TxtRazonSoc);
                txtData.requestFocus();
                psNuevo="1";

                //RecuperaNegocioData();
            }

        }

        iv = (ImageView)findViewById(R.id.ivDNI1);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=1;
                LLamarCamara();

            }
        });


        iv = (ImageView)findViewById(R.id.ivDNI2);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=2;
                LLamarCamara();

            }
        });

        iv = (ImageView)findViewById(R.id.ivfachadaNeg);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=3;
                LLamarCamara();

            }
        });


        iv = (ImageView)findViewById(R.id.ivprodNeg1);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=4;
                LLamarCamara();

            }
        });

        iv = (ImageView)findViewById(R.id.ivprodNeg2);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=5;
                LLamarCamara();

            }
        });


        iv = (ImageView)findViewById(R.id.ivprodNeg3);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=6;
                LLamarCamara();

            }
        });

        iv = (ImageView)findViewById(R.id.ivprodNeg4);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=7;
                LLamarCamara();

            }
        });


        iv = (ImageView)findViewById(R.id.ivotrosdocs1);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=8;
                LLamarCamara();

            }
        });


        iv = (ImageView)findViewById(R.id.ivotrosdocs2);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                nIndexFoto=9;
                LLamarCamara();

            }
        });

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            final AlertDialog.Builder dialog = new AlertDialog.Builder(this);
            dialog.setTitle("Habilitar Localizacion")
                    .setMessage("Su ubicación esta desactivada.\npor favor active su ubicación " +
                            "usa esta app")
                    .setPositiveButton("Configuración de ubicación", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                            Intent myIntent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                            startActivity(myIntent);
                            finish();
                        }
                    })
                    .setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                            finish();
                        }
                    });
            dialog.show();
        }

        Criteria criteria = new Criteria();
        criteria.setAccuracy(Criteria.ACCURACY_FINE);
        criteria.setAltitudeRequired(false);
        criteria.setBearingRequired(false);
        criteria.setCostAllowed(true);
        criteria.setPowerRequirement(Criteria.POWER_LOW);
        String provider = locationManager.getBestProvider(criteria, true);

        locationManager.requestLocationUpdates(provider,
                2000, 1, this);


    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Integer i;

        switch (parent.getId()){
            case R.id.cboDist:


                ArrZonas = new ArrayList<>();

                Spinner spZonas = (Spinner) findViewById(R.id.cboZona);
                CargaZonas(ArrDistritos.get(position).toString().substring(ArrDistritos.get(position).toString().length() - 12).toString());
                ArrayAdapter adapter = new ArrayAdapter<String>(this,
                        android.R.layout.simple_spinner_dropdown_item, ArrZonas);
                spZonas.setAdapter(adapter);
                break;



        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public void CargaActividadEconomica(){

        final String Metodo = "CargaActividadesEconomicas";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/CargaActividadesEconomicas";

        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            //request.addProperty("sDoc", txtDoc.getText().toString()); // Paso parametros al WS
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
            ArrActEcon=new ArrayList<>();

            Integer i;
            for (i=0;i<obj1.getPropertyCount()-1;i++){

                ArrActEcon.add( obj1.getProperty(i).toString());
            }

            Spinner spData = (Spinner)findViewById(R.id.cboActEcon);
            ArrayAdapter adapter = new ArrayAdapter<String>(this,
                    android.R.layout.simple_spinner_dropdown_item, ArrActEcon);
            spData.setAdapter(adapter);



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaDistritos(){

        final String Metodo = "CargaDistritos";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/CargaDistritos";

        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            //request.addProperty("sDoc", txtDoc.getText().toString()); // Paso parametros al WS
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

            Integer i;
            for (i=0;i<obj1.getPropertyCount()-1;i++){

                ArrDistritos.add( obj1.getProperty(i).toString());
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }
    public void RecuperaNegocioData(){
        TextView lblData = (TextView)findViewById(R.id.lblCLiente);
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



        final String Metodo = "RecuperaNegocio";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaNegocio";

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

            TextView LbltData = (TextView)findViewById(R.id.lblCLiente);
            LbltData.setText(obj1.getProperty(1).toString());

            EditText TxtData = (EditText)findViewById(R.id.TxtRazonSoc);
            TxtData.setText(obj1.getProperty(2).toString());

            TxtData = (EditText)findViewById(R.id.TxtDirNeg);
            TxtData.setText(obj1.getProperty(3).toString());

            Spinner cboDist = (Spinner)findViewById(R.id.cboDist);
            cboDist.setOnItemSelectedListener(null);

            String cCodDist;
            cCodDist=obj1.getProperty(4).toString();
            cCodDist=cCodDist.substring(0,6)+"000000";

            Integer i;
            for (i=0;i<cboDist.getCount();i++){

                if (cboDist.getItemAtPosition(i).toString().substring(cboDist.getItemAtPosition(i).toString().length()-15).trim().compareTo(cCodDist)==0) {
                    cboDist.setSelection(i);
                    break;
                }
            }

            ArrZonas=new ArrayList<>();
            Spinner spZonas = (Spinner)findViewById(R.id.cboZona);
            CargaZonas(cCodDist);
            ArrayAdapter adapter = new ArrayAdapter<String>(this,
                    android.R.layout.simple_spinner_dropdown_item, ArrZonas);
            spZonas.setAdapter(adapter);

            Spinner cboZona = (Spinner)findViewById(R.id.cboZona);
            for (i=0;i<cboZona.getCount();i++){

                if (cboZona.getItemAtPosition(i).toString().substring(cboZona.getItemAtPosition(i).toString().length()-15).trim().compareTo(obj1.getProperty(4).toString())==0) {
                    cboZona.setSelection(i);
                    break;
                }
            }

            Spinner cboActEcon = (Spinner)findViewById(R.id.cboActEcon);

            String cCodActEcon;
            cCodActEcon=obj1.getProperty(5).toString().trim();

            for (i=0;i<cboActEcon.getCount();i++){

                if (cboActEcon.getItemAtPosition(i).toString().substring(cboActEcon.getItemAtPosition(i).toString().length()-15).trim().compareTo(cCodActEcon)==0) {
                    cboActEcon.setSelection(i);
                    break;
                }
            }

            TxtData = (EditText)findViewById(R.id.TxtFecNeg);
            TxtData.setText(obj1.getProperty(6).toString());

            TxtData = (EditText)findViewById(R.id.TxtNumTrab);
            TxtData.setText(obj1.getProperty(7).toString());

            TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
            TxtData.setText(obj1.getProperty(8).toString());

            TxtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
            TxtData.setText(obj1.getProperty(9).toString());

            TxtData = (EditText)findViewById(R.id.txtRef);
            TxtData.setText(obj1.getProperty(10).toString());


            sCodEval=obj1.getProperty(0).toString();

            HabilitaPantalla(false);
            psNuevo="0";

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }
    }
    public void RecuperaNegocio(View view){
        RecuperaNegocioData();

    }

    public void CargaZonas(String psCodZonas) {

        final String Metodo = "CargaZonas";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/CargaZonas";


        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodZona", psCodZonas); // Paso parametros al WS
            //request.addProperty("sUser", G.GetUser()); // Paso parametros al WS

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

            Integer i;
            for (i = 0; i < obj1.getPropertyCount() - 1; i++) {

                ArrZonas.add(obj1.getProperty(i).toString());
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }
    }

    public void HabilitaPantalla(Boolean b){

        EditText TxtData = (EditText)findViewById(R.id.TxtRazonSoc);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtDirNeg);
        TxtData.setEnabled(b);

        Spinner spData = (Spinner)findViewById(R.id.cboDist);
        spData.setEnabled(b);

        spData = (Spinner)findViewById(R.id.cboZona);
        spData.setEnabled(b);

        spData = (Spinner)findViewById(R.id.cboActEcon);
        spData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtFecNeg);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtNumTrab);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
        TxtData.setEnabled(b);

        Button Boton = (Button) findViewById(R.id.cmdAceptar);
        Boton.setEnabled(b);

        Boton = (Button) findViewById(R.id.cmdCancelar);
        Boton.setEnabled(b);

        Boton = (Button) findViewById(R.id.cmdNuevo);
        Boton.setEnabled(!b);

        Boton = (Button) findViewById(R.id.cmdEditar);
        Boton.setEnabled(false);
        //Boton.setEnabled(!b);

        Boton = (Button) findViewById(R.id.cmdBuscar);
        Boton.setEnabled(!b);


    }

    public void LimpiaPantalla(){

        bitmapDN1=null;
        bitmapDN2=null;
        bitmapFachadaNeg=null;
        bitmapFotoNeg1=null;
        bitmapFotoNeg2=null;
        bitmapFotoNeg3=null;
        bitmapFotoNeg4=null;
        bitmapOtrosDocs1=null;
        bitmapOtrosDocs2=null;


        TextView LbltData = (TextView)findViewById(R.id.lblCLiente);
        LbltData.setText("");

        EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
        TxtData.setText("");


        TxtData = (EditText)findViewById(R.id.TxtRazonSoc);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtDirNeg);
        TxtData.setText("");

        Spinner cboDist = (Spinner)findViewById(R.id.cboDist);
        cboDist.setOnItemSelectedListener(this);

        TxtData = (EditText)findViewById(R.id.TxtFecNeg);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtNumTrab);
        TxtData.setText("0");

        TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.txtRef);
        TxtData.setText("");
    }

    public Boolean ValidaDatos(){

        EditText TxtData = (EditText)findViewById(R.id.TxtRazonSoc);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Nombre del Negocio")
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
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtDirNeg);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Direccion del Negocio")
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
            return false;

        }

        TxtData = (EditText)findViewById(R.id.txtRef);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Referencia como llegar al Negocio")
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
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtFecNeg);
        if (validarFecha(TxtData.getText().toString())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Fecha de Inicio de Negocio Invalido")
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
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtNumTrab);
        if (isNumeric(TxtData.getText().toString().trim())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Trabajadores Invalido")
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
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
        if (isNumeric(TxtData.getText().toString().trim())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Gasto Familiar Incorrecto")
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
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
        if (isNumeric(TxtData.getText().toString().trim())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Gasto Mensual del Negocio Incorrecto")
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
            return false;

        }

        if (bitmapDN1==null){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No ha tomado la foto del DNI de Frente")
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

        if (bitmapDN2==null){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No ha tomado la foto del DNI de Reverso")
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

        if (bitmapFachadaNeg==null){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No ha tomado la foto de la Fachada del Negocio")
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


        if (bitmapFotoNeg1==null){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No ha tomado la foto 1 de los productos del Negocio")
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

        if (bitmapFotoNeg2==null){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No ha tomado la foto 2 de los productos del Negocio")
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

        if (bitmapFotoNeg3==null){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No ha tomado la foto 3 de los productos del Negocio")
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

        if (bitmapFotoNeg4==null){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No ha tomado la foto 4 de los productos del Negocio")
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

    public void NuevoRegistro(View view){

        LimpiaPantalla();
        HabilitaPantalla(true);
        psNuevo="1";
        sCodEval="0";
    }

    public void EditaRegistro(View view){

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

        TextView lblData = (TextView)findViewById(R.id.lblCLiente);
        if (lblData.getText().toString().trim().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe primero Buscar el DNI")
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

        Spinner cboDist = (Spinner)findViewById(R.id.cboDist);
        cboDist.setOnItemSelectedListener(this);

        HabilitaPantalla(true);
        psNuevo="0";
    }

    public void EnviarFoto_A_BD(String sCodEval, String sFile){

        final String Metodo = "GuardarFotoNegocio";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/GuardarFotoNegocio";

        String url = G.GetURL();


        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("nImg", sFile);
            request.addProperty("sCodEval", sCodEval);

            // PropertyInfo inputArgs = new PropertyInfo();
            // inputArgs.setName("nImg");
            //inputArgs.setValue(bitmapBytes);
            //inputArgs.setType(byte.class);
            //request.addProperty(inputArgs);

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy );


            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url,25000);

            // Llamada
            transporte.call(accionSoap, sobre);

            // Resultado
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            String codmessage = obj1.getProperty(0).toString();
            String message = obj1.getProperty(1).toString();



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }


    public void GrabaDatos(View view){

        final int THUMBNAIL_SIZE = 640;
        final int THUMBNAIL_SIZE_2 = 360;

        if (ValidaDatos()==false){
            //return;
        }

        //GRABAR DATA
        final String Metodo = "RegistraNegocio";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RegistraNegocio";

        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);

            EditText txtData = (EditText)findViewById(R.id.TxtDoc);
            request.addProperty("psDoc", txtData.getText().toString().trim());

            request.addProperty("cCodEval", sCodEval);
            request.addProperty("psNuevo", psNuevo);
            txtData = (EditText)findViewById(R.id.TxtRazonSoc);
            request.addProperty("cRazonSocial", txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.TxtDirNeg);
            request.addProperty("cDirecNeg", txtData.getText().toString().trim());
            Spinner spData = (Spinner)findViewById(R.id.cboZona);
            request.addProperty("cCodZonaNeg", spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim());
            spData = (Spinner)findViewById(R.id.cboActEcon);
            request.addProperty("cCodActEcon", spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim());
            txtData = (EditText)findViewById(R.id.TxtFecNeg);
            request.addProperty("dFechaIniNeg", txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.TxtNumTrab);
            request.addProperty("nNumTrab", txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.TxtGastoMenFam);
            request.addProperty("nGastosFam", txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
            request.addProperty("nGastosMen", txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.txtRef);
            request.addProperty("cReferNeg", txtData.getText().toString().trim());
            request.addProperty("cUser", G.GetUser());
            if (Latitud==null){
                Latitud=0.0;
            }
            if (Longitud==null){
                Longitud=0.0;
            }
            request.addProperty("cLatitud", String.valueOf(Latitud));
            request.addProperty("cLong", String.valueOf(Longitud));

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

            String sRespCod;
            String sRespDet;
            sRespCod=obj1.getProperty(0).toString();
            sRespDet=obj1.getProperty(1).toString();

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(sRespDet)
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

            if (sRespCod.toString().trim().compareTo("1")==0){

                RecuperaNegocioData();
                ByteArrayOutputStream baos;
                byte bitmapBytes[];
                String uploadBuffer;

                //Registra Foto
                if (bitmapDN1 != null) {
                    baos = new ByteArrayOutputStream();
                    bitmapDN1 = Bitmap.createScaledBitmap(bitmapDN1, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapDN1.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }

                //Registra Foto
                if (bitmapDN2 != null) {

                    baos = new ByteArrayOutputStream();
                    bitmapDN2 = Bitmap.createScaledBitmap(bitmapDN2, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapDN2.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }

                //Registra Foto
                if (bitmapFachadaNeg != null) {

                    baos = new ByteArrayOutputStream();
                    bitmapFachadaNeg = Bitmap.createScaledBitmap(bitmapFachadaNeg, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapFachadaNeg.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }

                //Registra Foto
                if (bitmapFotoNeg1 != null) {
                    baos = new ByteArrayOutputStream();
                    bitmapFotoNeg1 = Bitmap.createScaledBitmap(bitmapFotoNeg1, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapFotoNeg1.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }

                //Registra Foto
                if (bitmapFotoNeg2 != null) {
                    baos = new ByteArrayOutputStream();
                    bitmapFotoNeg2 = Bitmap.createScaledBitmap(bitmapFotoNeg2, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapFotoNeg2.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }

                //Registra Foto
                if (bitmapFotoNeg3 != null) {
                    baos = new ByteArrayOutputStream();
                    bitmapFotoNeg3 = Bitmap.createScaledBitmap(bitmapFotoNeg3, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapFotoNeg3.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }

                //Registra Foto
                if (bitmapFotoNeg4 != null) {
                    baos = new ByteArrayOutputStream();
                    bitmapFotoNeg4 = Bitmap.createScaledBitmap(bitmapFotoNeg4, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapFotoNeg4.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }

                //Registra Foto
                if (bitmapOtrosDocs1 != null) {
                    baos = new ByteArrayOutputStream();
                    bitmapOtrosDocs1 = Bitmap.createScaledBitmap(bitmapOtrosDocs1, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapOtrosDocs1.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }


                //Registra Foto
                if (bitmapOtrosDocs2 != null) {
                    baos = new ByteArrayOutputStream();
                    bitmapOtrosDocs2 = Bitmap.createScaledBitmap(bitmapOtrosDocs2, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapOtrosDocs2.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(sCodEval, uploadBuffer);
                }

                this.finish();

            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void Cancelar(View view){
        LimpiaPantalla();
        psNuevo="1";
        HabilitaPantalla(false);
    }

    public void LlamaProductos(View view){

        Intent intent = new Intent(this, SubirProducto.class);
        intent.putExtra("DatosGloables", G);
        TextView TxtData = (TextView)findViewById(R.id.lblCLiente);
        intent.putExtra("Cliente", TxtData.getText().toString());
        intent.putExtra("CodEval", sCodEval);
        startActivity(intent);

    }

    public void LlamaSubirFotos(View view){
        Intent intent = new Intent(this, SubirFotos.class);
        intent.putExtra("DatosGloables", G);
        EditText txtData = (EditText)findViewById(R.id.TxtDoc);
        intent.putExtra("vDoc", txtData.getText().toString().trim());
        startActivity(intent);
        this.finish();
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


    public void LLamarCamara(){


            /*
        final int REQUEST_IMAGE_CAPTURE = 1;
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }
*/

        final int REQUEST_IMAGE_CAPTURE = 1;

        //Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        Intent takePictureIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);

        String CurrentDateAndTime = getCurrentDateAndTime();
        File file = new File(getExternalFilesDir(null),CurrentDateAndTime + ".jpg");
        selectedImage = Uri.fromFile(file);
        mDirAbsoluto = file.getAbsolutePath();

        takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, selectedImage);

        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }



    }

    public void TomarFotoDNI1(View view){

        nIndexFoto=nIndexFoto+1;
        LLamarCamara();
    }

    public void TomarFotoDNI2(View view){

        nIndexFoto=2;
        LLamarCamara();


    }

    public void TomarFotoFachadaNeg(View view){

        nIndexFoto=3;
        LLamarCamara();
    }

    public void TomarFotoprod1(View view){

        nIndexFoto=4;

        LLamarCamara();

    }
    public void TomarFotoprod2(View view){

        nIndexFoto=5;

        LLamarCamara();

    }
    public void TomarFotoprod3(View view){


        nIndexFoto=6;

        LLamarCamara();

    }
    public void TomarFotoprod4(View view){


        nIndexFoto=7;

        LLamarCamara();

    }
    public void TomarFotoOtrosDocs1(View view){


        nIndexFoto=8;

        LLamarCamara();

    }
    public void TomarFotoOtrosDocs2(View view){


        nIndexFoto=9;

        LLamarCamara();

    }

    private String getCurrentDateAndTime() {
        Calendar c = Calendar.getInstance();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd-HH-mm-­ss");
        String formattedDate = df.format(c.getTime());
        return formattedDate;
    }


    private Bitmap rotarBitmap(String Url, Bitmap bitmap) {
        try {
            ExifInterface exifInterface = new ExifInterface(Url);
            int orientacion = exifInterface.getAttributeInt(
                    ExifInterface.TAG_ORIENTATION, 1);
            Matrix matrix = new Matrix();

            if (orientacion == 6) {
                matrix.postRotate(90);
            } else if (orientacion == 3) {
                matrix.postRotate(180);
            } else if (orientacion == 8) {
                matrix.postRotate(270);
            }

            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(),
                    bitmap.getHeight(), matrix, true); // rotating bitmap
        } catch (Exception e) {

        }
        return bitmap;
    }

    public Bitmap escalarBitmap(String uri, Integer factor) {
        BitmapFactory.Options bmOptions = new BitmapFactory.Options();
        bmOptions.inJustDecodeBounds = true;
        bmOptions.inJustDecodeBounds = false;
        bmOptions.inSampleSize = factor;
        bmOptions.inPurgeable = true;
        return rotarBitmap(uri, BitmapFactory.decodeFile(uri, bmOptions));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        final int REQUEST_IMAGE_CAPTURE = 1;
        //final int THUMBNAIL_SIZE = 280;
        //final int THUMBNAIL_SIZE = 1024;
        final int THUMBNAIL_SIZE = 640;
        final int THUMBNAIL_SIZE_2 = 360;

        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 1){


                String selectedPath=selectedImage.getPath();

                Bitmap bmp = escalarBitmap(mDirAbsoluto,4);

                //DNI 1
                if (nIndexFoto==1){
                    bitmapDN1=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivDNI1);
                    iv.setImageBitmap(bmp);

                    iv = (ImageView)findViewById(R.id.ivotrosdocs2);
                    iv.getParent().requestChildFocus(iv,iv);

                }
                if (nIndexFoto==2){
                    bitmapDN2=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivDNI2);
                    iv.setImageBitmap(bmp);

                }

                if (nIndexFoto==3){
                    bitmapFachadaNeg=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivfachadaNeg);
                    iv.setImageBitmap(bmp);

                }

                if (nIndexFoto==4){
                    bitmapFotoNeg1=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivprodNeg1);
                    iv.setImageBitmap(bmp);
                }

                if (nIndexFoto==5){
                    bitmapFotoNeg2=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivprodNeg2);
                    iv.setImageBitmap(bmp);
                }

                if (nIndexFoto==6){
                    bitmapFotoNeg3=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivprodNeg3);
                    iv.setImageBitmap(bmp);
                }

                if (nIndexFoto==7){
                    bitmapFotoNeg4=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivprodNeg4);
                    iv.setImageBitmap(bmp);
                }

                if (nIndexFoto==8){
                    bitmapOtrosDocs1=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivotrosdocs1);
                    iv.setImageBitmap(bmp);
                }

                if (nIndexFoto==9){
                    bitmapOtrosDocs2=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.ivotrosdocs2);
                    iv.setImageBitmap(bmp);
                }

                //Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
                //startActivityForResult(gallery, 0);


            }

            else if (requestCode == 0)
            {




            }//onCaptureImageResult(data);
        }

 /*
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            ImageView i = (ImageView)findViewById(R.id.ReturnedImageView);
            i.setImageBitmap(imageBitmap);
        }
  */

    }


}
