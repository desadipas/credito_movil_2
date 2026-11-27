package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class desembolsodeldiadetalle extends AppCompatActivity implements LocationListener {
    public ClaseGlobal G;
    public Pagos oPago;
    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;
    public String sCodCred;
    public String sCodAge;
    public String sDoc;
    public String sLatitudAct;
    public String sLongitudAct;
    public String sLatitud;
    public String sLongitud;
    public List<String> ArrMotivos;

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

    public void CargaMotivosNOPago(){

        List<eCatalogocodigos>  oCatalogo;
        AppDatabas appDatabase;
        appDatabase = AppDatabas.getIntance(desembolsodeldiadetalle.this);
        oCatalogo=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1027,"1027");
        int i;
        ArrMotivos=new ArrayList<>();

        for(i=0;i<=oCatalogo.size()-1;i++){
            ArrMotivos.add(String.format("%1$-100s",oCatalogo.get(i).cDescripcion) + oCatalogo.get(i).cValor);
        }


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_desembolsodeldiadetalle);

        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        sCodAge=intent.getStringExtra("nCodAge");
        sCodCred=intent.getStringExtra("nCodCred");

        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        //oPago = (Pagos) getIntent().getExtras().getSerializable("DataCredito");

        CargaPago();
        //CargaData();

        Spinner spMotivos = (Spinner)findViewById(R.id.spMotNOPago);
        CargaMotivosNOPago();
        ArrayAdapter adapterGen = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrMotivos);
        spMotivos.setAdapter(adapterGen);

        //Toast.makeText(getBaseContext(), "Cliente: " + oPago.GetCliente(), Toast.LENGTH_LONG).show();

        try{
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
            if (!isLocationEnabled()){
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

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    private boolean isLocationEnabled() {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    public void CargaData(){

        sDoc=oPago.GetDocumento();
        TextView LblData = (TextView)findViewById(R.id.LblCliente);
        LblData.setText(oPago.GetCliente());
        LblData = (TextView)findViewById(R.id.LblMovil);
        LblData.setText(oPago.GetMovil1());
        LblData = (TextView)findViewById(R.id.LblMovil2);
        LblData.setText(oPago.GetMovil2());
        LblData = (TextView)findViewById(R.id.LblZonaCli);
        LblData.setText(oPago.GetZonaPersona());
        LblData = (TextView)findViewById(R.id.LblDirecDom);
        LblData.setText(oPago.GetDireccionDom());
        LblData = (TextView)findViewById(R.id.LblZonaNeg);
        LblData.setText(oPago.GetZonaNegocio());
        LblData = (TextView)findViewById(R.id.LblDirecNeg);
        LblData.setText(oPago.GetDirecNeg());
        LblData = (TextView)findViewById(R.id.LblPrestamo);
        LblData.setText(oPago.GetPrestamo());
        LblData = (TextView)findViewById(R.id.LblCodCred);
        LblData.setText(oPago.GetCredito());
        LblData = (TextView)findViewById(R.id.LblNumCuota);
        LblData.setText(oPago.GetNroProxCuota());
        LblData = (TextView)findViewById(R.id.LblMontoCuota);
        LblData.setText(oPago.GetMonto());
        LblData = (TextView)findViewById(R.id.LblFecVenc);
        LblData.setText(oPago.GetFecha());
        LblData = (TextView)findViewById(R.id.LblDeudaAtrasada);
        LblData.setText(oPago.GetDeudaAtrasada());
        LblData = (TextView)findViewById(R.id.LblDiasAtr);
        LblData.setText(oPago.GetDiasAtraso());
        LblData = (TextView)findViewById(R.id.LblRefencia);
        LblData.setText(oPago.GetReferencia());
        LblData = (TextView)findViewById(R.id.LblRazonSocial);
        LblData.setText(oPago.GetRazonSocial());
        LblData = (TextView)findViewById(R.id.LblMontoCancelaCuota);
        LblData.setText(oPago.GetMontoCancelaCuota());
        LblData = (TextView)findViewById(R.id.LblMontoCancelaCredito);
        LblData.setText(oPago.GetMontoCancelaCredito());
        LblData = (TextView)findViewById(R.id.LblPagoMinimo);
        LblData.setText(oPago.GetPagoMinio());
        sLatitud=oPago.GetLatitud();
        sLongitud=oPago.GetLongitud();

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

    public void CargaPago(){



        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 76;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.nCodAge=Integer.valueOf(sCodAge);
        CC.nCodcred=Integer.valueOf(sCodCred);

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


                    oPago=new Pagos();
                    oPago.SetCliente(oNegResp.oClientePorProducto.cCliente);

                    oPago.SetFecha(oNegResp.oClientePorProducto.sFechaVencimiento);
                    oPago.SetMonto(String.valueOf(oNegResp.oClientePorProducto.nMontoCuota));
                    oPago.SetCredito(String.valueOf(oNegResp.oClientePorProducto.nCodCred));
                    oPago.SetPrestamo(String.valueOf(oNegResp.oClientePorProducto.nPrestamo));
                    oPago.SetMovil1(oNegResp.oClientePorProducto.cMovil1);
                    oPago.SetZonaPersona(oNegResp.oClientePorProducto.cZonaPersona);
                    oPago.SetZonaDireccionDom(oNegResp.oClientePorProducto.cDireccionDom);
                    oPago.SetZonaZonaNegocio(oNegResp.oClientePorProducto.cZonaNegocio);
                    oPago.SetDirecNeg(oNegResp.oClientePorProducto.cDirecNeg);
                    oPago.SetNroProxCuota(String.valueOf(oNegResp.oClientePorProducto.nNroProxCuota));
                    oPago.SetDeudaAtrasada(String.valueOf(oNegResp.oClientePorProducto.nDeudaAtrasada));
                    oPago.SetnDiasAtraso(String.valueOf(oNegResp.oClientePorProducto.nDiasAtraso));
                    SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy");
                    oPago.SetUltFecCob(F.format(oNegResp.oClientePorProducto.UltFecCob));
                    oPago.SetReferencia(oNegResp.oClientePorProducto.cReferenciaNeg);
                    oPago.SetRazonSocial(oNegResp.oClientePorProducto.cRazonSocial);
                    oPago.SetMovil2(oNegResp.oClientePorProducto.cMovil2);
                    oPago.SetCodAge(String.valueOf(oNegResp.oClientePorProducto.nCodAge));
                    oPago.SetMontoCancelaCuota(String.valueOf(oNegResp.oClientePorProducto.MontoCancelaCuota));
                    oPago.SetMontoCancelaCredito(String.valueOf(oNegResp.oClientePorProducto.MontoCancelaCredito));
                    oPago.SetAmpliacion(oNegResp.oClientePorProducto.Ampliacion);
                    oPago.SetDocumento(oNegResp.oClientePorProducto.cDoc);
                    oPago.SetLatitud(String.valueOf(oNegResp.oClientePorProducto.nLatitud));
                    oPago.SetLongitud(String.valueOf(oNegResp.oClientePorProducto.nLongitud));
                    oPago.SetPagoMinio(String.valueOf(oNegResp.oClientePorProducto.nPagoMinimo));

                    CargaData();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                AlertDialog.Builder builder = new AlertDialog.Builder(desembolsodeldiadetalle.this);
                builder.setMessage(t.getMessage())
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                System.exit(0);
                            }
                        });
                AlertDialog alert = builder.create();
                alert.show();


                if (t instanceof IOException) {


                } else {

                }
            }
        });

    }

    public void LlamaVerFotos(View view){

        Intent intent = new Intent(this, VerFotos.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("nCodAge", sCodAge);
        intent.putExtra("nCodCred", sCodCred);

        startActivity(intent);



    }

    public Boolean ValidaDatos(){

        EditText TxtData = (EditText)findViewById(R.id.TxtPago);

        if (isNumeric(TxtData.getText().toString())==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Pago Incorrecto")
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

        if (Double.parseDouble(TxtData.getText().toString())<=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Pago Incorrecto")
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

    public void cierraPantalla(){
        this.finish();

    }

    public void EjecutaAmpliacion(){


                this.finish();

    }

    public void RegistraMotivoNOPago(){


        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 77;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.nCodAge=Integer.valueOf(oPago.GetCodAge());
        CC.nCodcred=Integer.valueOf(oPago.GetCredito());
        Spinner  spData = (Spinner)findViewById(R.id.spMotNOPago);
        CC.nCodMotivoNoDesembolso=Integer.valueOf(spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-12).trim());
        if (Latitud==null){
            Latitud=0.0;
        }
        if (Longitud==null){
            Longitud=0.0;
        }
        CC.nLatitud=Latitud;
        CC.nLongitud=Longitud;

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

                    AlertDialog.Builder builder = new AlertDialog.Builder(desembolsodeldiadetalle.this);
                    builder.setMessage("Proceso Realizado de Manera Correcta")
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                    cierraPantalla();
                                    return;
                                }
                            });
                    AlertDialog alert = builder.create();
                    alert.show();

                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(desembolsodeldiadetalle.this);
                    builder.setMessage(S)
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                    return;
                                }
                            });
                    AlertDialog alert = builder.create();
                    alert.show();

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

    public void Pagar(View view){

                Spinner  spData = (Spinner)findViewById(R.id.spMotNOPago);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Registrar el Resultado del Desembolso : " + spData.getSelectedItem().toString().substring(0,50).trim())
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something

                        RegistraMotivoNOPago();

                    }
                })
                .setNegativeButton("No", null)						//Do nothing on no
                .show();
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
