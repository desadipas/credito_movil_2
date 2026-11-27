package com.example.nsilva.miapp1;

import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eAprobacion;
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

public class ubicaciongpsmostrar extends AppCompatActivity implements  OnMapReadyCallback, GoogleMap.OnMarkerClickListener {
    GoogleMap map;
    String direccion, nombre;
    double lat,lon;

    AppDatabas appDatabase;
    public ClaseGlobal G;
    String sTipoMapa;
    String sDoc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubicaciongpsmostrar);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sTipoMapa = (String) getIntent().getExtras().getSerializable("stipomap");
        sDoc = (String) getIntent().getExtras().getSerializable("sdoc");

        appDatabase = AppDatabas.getIntance(this);
        List<eAprobacion> oListaAprobacion;
        oListaAprobacion=appDatabase.GetAprobacionDAO().ListaAprobacionesXDoc(sDoc);


        if(sTipoMapa.trim().toUpperCase().compareTo("NEG")==0){
            lat=oListaAprobacion.get(0).nLatNeg;
            lon=oListaAprobacion.get(0).nLongNeg;
        }else{
            lat=oListaAprobacion.get(0).nLongitud;
            lon=oListaAprobacion.get(0).nLatitud;
        }

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().
                findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);

    }

    @Override
    public boolean onMarkerClick(Marker marker) {
        return false;
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        MostrarUbicacion(googleMap);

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





}
