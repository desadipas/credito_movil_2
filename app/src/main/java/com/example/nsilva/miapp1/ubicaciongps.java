package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.List;

public class ubicaciongps extends AppCompatActivity implements LocationListener, OnMapReadyCallback, GoogleMap.OnMarkerClickListener {
    int nGpsLocal=0;
    ClaseGlobal G;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    double lat,lon;
    List<eVerificacionCliente>  oVerificacionCliente;
    AppDatabas appDatabase;
    int nTipoVerificacion;


    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;

    Button cmdmiubic;
    Button cmdubicoriginal;
    Button cmdregistragps;

    GoogleMap map;
    String direccion, nombre;

    int nCodCred;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubicaciongps);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        nCodCred = (Integer) getIntent().getExtras().getSerializable("ncodcred");
        nTipoVerificacion = (Integer) getIntent().getExtras().getSerializable("nTipoVerificacion");
        Latitud = 0.;
        Longitud = 0.;
        if( getIntent().getExtras().getSerializable("Longitud") != null ) {
            Longitud = (Double) getIntent().getExtras().getSerializable("Longitud");
        }
        if( getIntent().getExtras().getSerializable("Latitud") != null ) {
            Latitud = (Double) getIntent().getExtras().getSerializable("Latitud");
        }

        cmdmiubic = (Button)  findViewById(R.id.cmdmiubic);
        cmdubicoriginal = (Button)  findViewById(R.id.cmdubicoriginal);
        cmdregistragps= (Button)  findViewById(R.id.cmdregistragps);

        // Texto opcional del botón (ej. "Registrar Ubicación de Domicilio")
        String cTextoBoton = getIntent().getStringExtra("cTextoBoton");
        if (cTextoBoton != null) {
            cmdregistragps.setText(cTextoBoton);
        }

        cmdregistragps.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                RegistraGPSNegocio();
            }
        });


        cmdmiubic.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                nGpsLocal=1;
                ActualizaMapa();

            }
        });

        cmdubicoriginal.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                nGpsLocal=0;
                ActualizaMapa();
            }
        });


        RecuperaEvaluacion();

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
                                return;
                            }
                        })
                        .setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                return;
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

            Location L;
            L=locationManager.getLastKnownLocation(provider);


            try {
                if ( Latitud == 0. && Longitud == 0. ){ // mdipas 2024
                    Latitud = L.getLatitude();
                    Longitud = L.getLongitude();
                }
            } catch (Exception e) {
                //Toast.makeText(registrocomercio.this,e.getMessage(),Toast.LENGTH_SHORT).show();
                Latitud=0.0;
                Longitud=0.0;
            }

        } catch (Exception e) {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }

        if (nTipoVerificacion==2||nTipoVerificacion==0) {
            nGpsLocal=1;
            cmdmiubic.setVisibility(View.INVISIBLE);
            cmdubicoriginal.setVisibility(View.INVISIBLE);
        }

        ActualizaMapa();


    }


    public void RegistraGPSNegocio(){

        if (nTipoVerificacion==1) {

            List<eVerificacionCliente> oListaVerificacionCliente;
            eVerificacionCliente oVerificacionCliente;
            oVerificacionCliente = new eVerificacionCliente();

            oListaVerificacionCliente = appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
            oVerificacionCliente = oListaVerificacionCliente.get(0);
            oVerificacionCliente.nLatNeg = lat;
            oVerificacionCliente.nLongNeg = lon;
            oVerificacionCliente.nVeriGPSNeg = 1;

            appDatabase.GetVerificacionClienteDAO().insert(oVerificacionCliente);
        }

        if (nTipoVerificacion==2) {

            List<eVerificacionCliente> oListaVerificacionCliente;
            eVerificacionCliente oVerificacionCliente;
            oVerificacionCliente = new eVerificacionCliente();

            oListaVerificacionCliente = appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);
            oVerificacionCliente = oListaVerificacionCliente.get(0);
            oVerificacionCliente.nLatDom = lat;
            oVerificacionCliente.nLongDom = lon;
            oVerificacionCliente.nVeriGPSDom = 1;

            appDatabase.GetVerificacionClienteDAO().insert(oVerificacionCliente);
        }

        // mdipas 2024
        Intent returnIntent = new Intent();
        returnIntent.putExtra( "Longitud", lon );
        returnIntent.putExtra( "Latitud", lat );
        setResult( RESULT_OK, returnIntent );
        // end
        this.finish();
    }

    public void ActualizaMapa(){
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().
                findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);

    }

    public void RecuperaEvaluacion(){

        appDatabase = AppDatabas.getIntance(this);
        oVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionClienteItem(nCodCred);

    }

    @Override
    public void onLocationChanged(Location location) {
        Latitud=location.getLatitude();
        Longitud=location.getLongitude();

        /*
          String msg = "New Latitude: " + location.getLatitude()
                  + "New Longitude: " + location.getLongitude();

          Toast.makeText(getBaseContext(), msg, Toast.LENGTH_LONG).show();
          */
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

    @Override
    public boolean onMarkerClick(Marker marker) {
        return false;
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        if(nGpsLocal==1){
            MostrarUbicacion(googleMap);
        }
        else{
            MostrarUbicacionNegocio(googleMap);
        }


        googleMap.setOnMarkerClickListener(this);

        googleMap.setOnMarkerDragListener(new GoogleMap.OnMarkerDragListener() {
            @Override
            public void onMarkerDragStart(Marker marker) {

            }

            @Override
            public void onMarkerDrag(Marker marker) {

            }

            @Override
            public void onMarkerDragEnd(Marker marker) {


                Geocoder geocoder = new Geocoder(ubicaciongps.this);

                LatLng ll = marker.getPosition();
                lat = ll.latitude;
                lon = ll.longitude;

                List<Address> list = null;

                try{
                    list = geocoder.getFromLocation(lat,lon,1);

                }catch (Exception ex){
                    ex.printStackTrace();
                }

                Address add = list.get(0);

                direccion = add.getAddressLine(0);

                //Toast.makeText(ubicacion.this,direccion,Toast.LENGTH_SHORT).show();

                //txtdireccion.setText(direccion);
                LatLng latLng=null;


            }
        });
    }

    public LatLng getLocationFromAddress(Context context, String strAddress) {

        Geocoder coder = new Geocoder(context);
        List<Address> address;
        LatLng p1 = null;

        try {
            address = coder.getFromLocationName(strAddress, 5);
            if (address == null) {
                return null;
            }
            Address location = address.get(0);
            location.getLatitude();
            location.getLongitude();

            p1 = new LatLng(location.getLatitude(), location.getLongitude() );

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        return p1;
    }

    public void MostrarUbicacion(GoogleMap googleMap){

        Geocoder geocoder = new Geocoder(this);
        map = googleMap;

        googleMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);

        lat=Latitud;
        lon=Longitud;

        LatLng ubicacion=null;
        ubicacion = new LatLng(lat, lon);

        if(ubicacion==null){
            //ubicacion = new LatLng(Latitud,Longitud);
            Toast.makeText(this,"No se puede Ubicar la Direccion, Digite otra por Favor",Toast.LENGTH_SHORT).show();
            return;
        }


        CameraPosition cameraPosition = new CameraPosition.Builder()
                .target(ubicacion)
                .zoom(16)
                .bearing(10)
                .tilt(10)
                .build();

        CameraUpdate cameraUpdate = CameraUpdateFactory.newCameraPosition(cameraPosition);

        googleMap.animateCamera(cameraUpdate);

        MarkerOptions markerOptions = new MarkerOptions()
                .position(ubicacion)
                //.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE))
                //.icon(BitmapDescriptorFactory.fromResource(R.drawable.common_google_signin_btn_icon_dark))
                .draggable(true)
                .title(nombre);

        googleMap.clear();
        googleMap.addMarker(markerOptions);



    }

    public void MostrarUbicacionNegocio(GoogleMap googleMap){

        Geocoder geocoder = new Geocoder(this);
        map = googleMap;

        googleMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);

        LatLng ubicacion=null;
        lat=oVerificacionCliente.get(0).nLatNeg;
        lon=oVerificacionCliente.get(0).nLongNeg;

        ubicacion = new LatLng(lat, lon);

        if(ubicacion==null){
            //ubicacion = new LatLng(Latitud,Longitud);
            Toast.makeText(this,"No se puede Ubicar la Direccion, Digite otra por Favor",Toast.LENGTH_SHORT).show();
            return;
        }


        CameraPosition cameraPosition = new CameraPosition.Builder()
                .target(ubicacion)
                .zoom(16)
                .bearing(10)
                .tilt(10)
                .build();

        CameraUpdate cameraUpdate = CameraUpdateFactory.newCameraPosition(cameraPosition);

        googleMap.animateCamera(cameraUpdate);

        MarkerOptions markerOptions = new MarkerOptions()
                .position(ubicacion)
                //.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE))
                //.icon(BitmapDescriptorFactory.fromResource(R.drawable.common_google_signin_btn_icon_dark))
                .draggable(true)
                .title(nombre);

        googleMap.clear();
        googleMap.addMarker(markerOptions);



    }

}
