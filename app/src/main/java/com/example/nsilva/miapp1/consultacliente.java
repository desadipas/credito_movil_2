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
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsDesembolsoNuevo;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.ui.detallesolicitud;

import java.io.IOException;
import java.util.ArrayList;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class consultacliente extends AppCompatActivity implements LocationListener {
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    public ClaseGlobal G;
    public String sDNI;
    public String sLatitudAct;
    public String sLongitudAct;
    public String sLatitud;
    public String sLongitud;
    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;
    public String sDoc="";
    EditText txtdni;

    public void LlamaVerFotos(View view){

        Intent intent = new Intent(this, VerFotos.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("nCodAge", String.valueOf( oNegResp.oRecord.Record.get(0).nCodAge).trim());
        intent.putExtra("nCodCred", String.valueOf( oNegResp.oRecord.Record.get(0).ncodcred).trim());

        startActivity(intent);



    }

    public void LlamaRutaDom(View view){

        sLatitudAct=Double.toString(Latitud);
        sLongitudAct=Double.toString(Longitud);
        sLatitud=String.valueOf( oNegResp.oRecord.nLatDom).trim();
        sLongitud=String.valueOf( oNegResp.oRecord.nLongDom).trim();

        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        startActivity(intent);

    }
    public void LlamaRutaNeg(View view){

        sLatitudAct=Double.toString(Latitud);
        sLongitudAct=Double.toString(Longitud);
        sLatitud=String.valueOf( oNegResp.oRecord.nLatNeg).trim();
        sLongitud=String.valueOf( oNegResp.oRecord.nLongNeg).trim();

        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        startActivity(intent);

    }

    private boolean isLocationEnabled() {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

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

    public void LlamaVerificacion(View view){

        if (oNegResp == null || oNegResp.oRecord == null || oNegResp.oRecord.Record == null
                || oNegResp.oRecord.Record.size() == 0) {
            Toast.makeText(this, "Consulte primero al cliente", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayList<clsDesembolsoNuevo> listData = new ArrayList<>();
        clsDesembolsoNuevo data = new clsDesembolsoNuevo();
        data.nCodCred = oNegResp.oRecord.Record.get(0).ncodcred;
        listData.add(data);

        restService = new RestService();
        CC = new inNegocio();
        CC.nSolicitud = 144;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.oBandejaDesembolsoNuevo = listData;
        CC.cDoc = sDoc;

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                if (consultacliente.this.pd != null) {
                    consultacliente.this.pd.dismiss();
                }
                if (response.nResultado == 1
                        && response.oBandejaVerificacion != null && response.oBandejaVerificacion.size() > 0
                        && response.oConsultaSolicitudes != null && response.oConsultaSolicitudes.size() > 0) {

                    response.oBandejaVerificacion.get(0).oImagenes = null;

                    Intent intent = new Intent(consultacliente.this, detallesolicitud.class);
                    intent.putExtra("DatosGlobales", G);
                    intent.putExtra("DatosSolicitud", response);
                    startActivity(intent);
                } else {
                    Toast.makeText(consultacliente.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                if (consultacliente.this.pd != null) {
                    consultacliente.this.pd.dismiss();
                }
                Toast.makeText(consultacliente.this, errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void LlamaPrecalificacion(View view){
       // Intent intent = new Intent(this, precalifnew.class);
        //Intent intent = new Intent(this, PreCalificacion.class);
        Intent intent = new Intent(this, Consultaexperian2.class);
        intent.putExtra("DatosGloables", G);
        EditText txtdni=(EditText)findViewById(R.id.txtdni);
        sDoc=txtdni.getText().toString();
        intent.putExtra("sDoc", sDoc);

        startActivity(intent);

    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consultacliente);



        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDoc = (String) getIntent().getExtras().getSerializable("sDoc");
        if(sDoc==null){
            sDoc="";
        }

        EditText txtdni=(EditText)findViewById(R.id.txtdni);
        txtdni.setText(sDoc);

        //ValidaUsuario("4");

        TextView tv = (TextView) findViewById(R.id.lbltelefono);
        tv.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                TextView tv2 = (TextView) findViewById(R.id.lbltelefono);
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + tv2.getText().toString().trim()));
                startActivity(intent);

            }
        });


        Latitud=0.0;
        Longitud=0.0;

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

    public void CargaRecordCliente(View v){



        EditText txtDNI = (EditText) findViewById(R.id.txtdni);
        sDNI=txtDNI.getText().toString().trim();

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Instancia();

        /*
        clsTarea MyProg;
        MyProg=new clsTarea();
        MyProg.execute("tarea 1");
*/


    }

    public void Instancia(){

        restService= new RestService();
        CC= new inNegocio();

        CC.sCodUsu=G.sUser;
        CC.nSolicitud=18;
        CC.sToken="";
        CC.cDoc=sDNI;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                TextView lblcliente = (TextView) findViewById(R.id.lblcliente);
                lblcliente.setText("Cliente: " + oNegResp.oRecord.cCliente);

                TextView lbltelefono = (TextView) findViewById(R.id.lbltelefono);
                lbltelefono.setText(oNegResp.oRecord.cMovil1);

                TextView lbldirecdom = (TextView) findViewById(R.id.lbldirecdom);
                lbldirecdom.setText("Direccion de Domicilio: " + oNegResp.oRecord.cDirecDom);

                TextView lblnegocio = (TextView) findViewById(R.id.lblnegocio);
                lblnegocio.setText("Direccion de Negocio: " + oNegResp.oRecord.cDirecNeg);

                TextView lblcentralnegativa = (TextView) findViewById(R.id.lblcentralnegativa);
                lblcentralnegativa.setText( oNegResp.oRecord.cCentralNegativa);

                RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstCreditos);
                ListaData.setHasFixedSize(true);
                ListaData.setLayoutManager(new LinearLayoutManager(consultacliente.this));
                ListaData.setAdapter(new clsAdapterCreditosCliente(oNegResp.oRecord.Record));

                if (consultacliente.this.pd != null) {
                    consultacliente.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                String E;
                E=t.getMessage();
                if (consultacliente.this.pd != null) {
                    consultacliente.this.pd.dismiss();
                }


            }

        });



    }

    private  class  clsTarea extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {

            Instancia();
            return null;
        }

        @Override
        protected void onPreExecute(){

            //Aqui se puede inicializar un progressbar a cero y otras variables antes que empieze la tarea;


        }

        @Override
        protected void onPostExecute(String result) {

        }

        @Override
        protected void onProgressUpdate(Integer... values) {

            //Aqui se actualiza el progreess bar para que vaya avanzando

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
