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
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class PreCalificacion extends AppCompatActivity implements LocationListener {
    public static final String EXTRA_MESSAGE = "com.example.myfirstapp.MESSAGE";
    public ClaseGlobal G;
    public Double Latitud;
    public Double Longitud;
    public LocationManager locationManager;
    public List<String> ArrTiposLab;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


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
        setContentView(R.layout.activity_pre_calificacion);
        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("1");

        ArrTiposLab=new ArrayList<>();
        Spinner spZonas = (Spinner)findViewById(R.id.cboTipoprod);
        ArrTiposLab.add("MICROCREDITO");
        ArrTiposLab.add("SEMANAL");
        ArrayAdapter adapterGen = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrTiposLab);
        spZonas.setAdapter(adapterGen);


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
                    2000, 1, this);

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void LLamaDetalleDeudas (View view) {

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
        if (txtDoc.getText().length()!=8) {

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
        }
        else {
            Intent intent = new Intent(this, detalleDeuda.class);
            intent.putExtra("cDoc", txtDoc.getText().toString());
            intent.putExtra("DatosGloables", G);
            startActivity(intent);
        }
    }

    public void LlamaResultado(String sResp, String sRespMsg ){
        Intent intent = new Intent(this, PreCalificacionResultado.class);
        intent.putExtra("sResp", sResp);
        intent.putExtra("sRespMsg", sRespMsg);
        startActivity(intent);

    }

    public void LLamaResultadoPreCalif (View view) {

        //Validar Documento que sea de 8 Digitos
        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
        if (txtDoc.getText().length()!=8) {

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

        }
        else {


            restService= new RestService();
            CC= new inNegocio();

            CC.nSolicitud=68;
            CC.sToken="";
            CC.sCodUsu=G.sUser.trim();
            Spinner spTipoLab = (Spinner)findViewById(R.id.cboTipoprod);

            if(spTipoLab.getSelectedItem().toString().toUpperCase().compareTo("MICROCREDITO")==0){
                CC.nProd=3;
            }else{
                CC.nProd=6;
            }
            CC.cDoc=txtDoc.getText().toString();
            CC.nLatitud=Latitud;
            CC.nLongitud=Longitud;

            Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    outNegocio oNegResp;
                    String S;
                    DateFormat df;

                    S=response.body().sRespuesta;
                    oNegResp=response.body();

                    LlamaResultado(String.valueOf(oNegResp.nResultado),S);

                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {

                    if (t instanceof IOException){


                        Toast.makeText(getApplicationContext(),"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    }
                    else{

                        Toast.makeText(getApplicationContext(),t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    }
                }
            });

        } //fin del else

    } //fin de metodo

    @Override
    public void onLocationChanged(Location location) {
        Latitud=location.getLatitude();
        Longitud=location.getLongitude();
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
