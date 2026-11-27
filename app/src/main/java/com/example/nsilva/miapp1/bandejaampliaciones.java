package com.example.nsilva.miapp1;

import android.Manifest;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsItemAmpliacion;
import com.example.nsilva.miapp1.entidad.eAmpliaciones;

import java.util.ArrayList;
import java.util.List;

public class bandejaampliaciones extends AppCompatActivity implements LocationListener {

    ClaseGlobal G;
    AppDatabas appDatabase;
    public Double Latitud;
    public Double Longitud;
    public LocationManager locationManager;

    Switch swalfabetico;
    Switch swdistancia;

    private boolean isLocationEnabled() {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandejaampliaciones);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        swalfabetico=(Switch) findViewById(R.id.swalfabetico);
        swdistancia=(Switch) findViewById(R.id.swdistancia);

        Latitud=0.0;
        Longitud=0.0;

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
                5000, 1, this);

        try {
            Latitud=locationManager.getLastKnownLocation(provider).getLatitude();
            Longitud=locationManager.getLastKnownLocation(provider).getLongitude();

        } catch (Exception e) {
                Latitud=0.0;
                Longitud=0.0;
        }

        swdistancia.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // do something, the isChecked will be
                // true if the switch is in the On position
                if (swdistancia.isChecked()){
                    swalfabetico.setChecked(false);

                    CargaAmpliaciones();
                }

            }
        });


        swalfabetico.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // do something, the isChecked will be
                // true if the switch is in the On position
                if (swalfabetico.isChecked()){
                    swdistancia.setChecked(false);

                    CargaAmpliaciones();
                }
            }
        });

        CargaAmpliaciones();

    }


    public void CargaAmpliaciones(){
        List<eAmpliaciones> ListaAmpliaciones;
        ArrayList<clsItemAmpliacion> ListaAmpliacionesNew;
        clsItemAmpliacion oAmpliacion;

        appDatabase = AppDatabas.getIntance(this);
        ListaAmpliaciones=appDatabase.GetAmpliacionesDAO().ListaAmpliaciones();
        int i;
        ListaAmpliacionesNew=new ArrayList<clsItemAmpliacion>();
        for(i=0;i<=ListaAmpliaciones.size()-1;i++){
            oAmpliacion= new clsItemAmpliacion();
            oAmpliacion.cDNI=ListaAmpliaciones.get(i).cDNI;
            oAmpliacion.cCliente=ListaAmpliaciones.get(i).cCliente;
            oAmpliacion.cDirecNeg=ListaAmpliaciones.get(i).cDirecNeg;
            oAmpliacion.cRazonSocial=ListaAmpliaciones.get(i).cRazonSocial;
            oAmpliacion.nLatNeg=ListaAmpliaciones.get(i).nLatNeg;
            oAmpliacion.nLongNeg=ListaAmpliaciones.get(i).nLongNeg;
            oAmpliacion.nSaldoK=ListaAmpliaciones.get(i).nSaldoK;
            oAmpliacion.nPrestamo=ListaAmpliaciones.get(i).nPrestamo;
            oAmpliacion.nCuotas=ListaAmpliaciones.get(i).nCuotas;
            oAmpliacion.nCuotaPendiente=ListaAmpliaciones.get(i).nCuotaPendiente;
            oAmpliacion.nTasacomp=ListaAmpliaciones.get(i).nTasacomp;
            oAmpliacion.nExcedente=ListaAmpliaciones.get(i).nExcedente;

            oAmpliacion.nDistancia=G.Distancia(ListaAmpliaciones.get(i).nLatNeg,ListaAmpliaciones.get(i).nLongNeg,Latitud,Longitud);
            ListaAmpliacionesNew.add(oAmpliacion);
        }

        if(swalfabetico.isChecked()){
            ListaAmpliacionesNew=ListaOrdenada(2,ListaAmpliacionesNew);
        }
        if(swdistancia.isChecked()){
            ListaAmpliacionesNew=ListaOrdenada(1,ListaAmpliacionesNew);
        }

        RecyclerView lstampliaciones = (RecyclerView) findViewById(R.id.lstampliaciones);
        lstampliaciones.setHasFixedSize(true);
        lstampliaciones.setLayoutManager(new LinearLayoutManager(this));
        lstampliaciones.setAdapter(new clsAdapteritemampliaciones(ListaAmpliacionesNew,Latitud,Longitud,G,this));


    }

    public ArrayList<clsItemAmpliacion> ListaOrdenada(int nOrden, ArrayList<clsItemAmpliacion> Lista){

        ArrayList<clsItemAmpliacion> ArrResp;
        ArrResp=new ArrayList<clsItemAmpliacion>();
        clsItemAmpliacion Aux;
        Aux= new clsItemAmpliacion();

        ArrResp=Lista;

        int i,j,k;

        for (i=1;i<ArrResp.size()-1;i++){
            for (j=0;j<(ArrResp.size()-1)-i;j++) {

                //Diatancia
                if (nOrden==1) {
                    if (ArrResp.get(j).nDistancia > ArrResp.get(j + 1).nDistancia) {
                        Aux = ArrResp.get(j);
                        ArrResp.set(j, ArrResp.get(j + 1));
                        ArrResp.set(j + 1, Aux);
                    }
                }
                //Alfabetico
                if (nOrden==2) {
                    if (ArrResp.get(j).cCliente.trim().compareTo(ArrResp.get(j + 1).cCliente.trim())>0) {
                        Aux = ArrResp.get(j);
                        ArrResp.set(j, ArrResp.get(j + 1));
                        ArrResp.set(j + 1, Aux);
                    }
                }

            }
        }


        return  ArrResp;
    }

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
        Toast.makeText(getBaseContext(), "Gps Esta Apagado!! ",
                Toast.LENGTH_SHORT).show();
    }

}
