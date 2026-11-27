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
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;

public class bandejaverificacion extends AppCompatActivity implements LocationListener {
    public ClaseGlobal G;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    RecyclerView lstverificaciones;
    Button cmdlimpiatodo;
    Button cmdlimpiaverificados;

    public Double Latitud;
    public Double Longitud;
    public LocationManager locationManager;
    EditText etFiltroDoc;
    ArrayList<clsVerificacionCliente> temp;
    ArrayList<clsVerificacionCliente> oListaVerificacionCliente;

    private boolean isLocationEnabled() {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandejaverificacion);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        lstverificaciones=(RecyclerView) findViewById(R.id.lstverificaciones);
        cmdlimpiatodo=(Button) findViewById(R.id.cmdlimpiatodo);
        cmdlimpiaverificados=(Button) findViewById(R.id.cmdlimpiaverificados);
        etFiltroDoc = findViewById(R.id.etFiltroDoc);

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
                    20000, 10, this);

            Latitud=locationManager.getLastKnownLocation(provider).getLatitude();
            Longitud=locationManager.getLastKnownLocation(provider).getLongitude();
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        cmdlimpiatodo.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(bandejaverificacion.this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Va a Eliminar toda la bandeja para volver a Cargar, si tiene datos que ha registrado SE PERDERAN, Está Seguro que Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                return;

                            }
                        })
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                appDatabase = AppDatabas.getIntance(bandejaverificacion.this);
                                appDatabase.GetVerificacionClienteDAO().TruncateTable();
                                RecuperaDatosBandejaVerificacion();
                                return;

                            }
                        })
                        .show();


            }
        });

        cmdlimpiaverificados.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(bandejaverificacion.this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Va a Eliminar las Verificaciones ya Realizadas, Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                return;

                            }
                        })
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                appDatabase = AppDatabas.getIntance(bandejaverificacion.this);
                                appDatabase.GetVerificacionClienteDAO().DeleteVerificados();
                                RecuperaDatosBandeja();
                                return;

                            }
                        })
                        .show();


            }
        });

        etFiltroDoc.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                filter( s.toString() );
            }
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });


        ValidaUsuario();
        //RecuperaDatosBandejaVerificacion();
        //RecuperaDatosBandeja();

    }

    @Override
    public void onStart() {
        super.onStart();

        RecuperaDatosBandejaVerificacion();
    }

    public void RecuperaDatosBandeja(){
        appDatabase = AppDatabas.getIntance(this);
        List<eVerificacionCliente> oListVerificacionCliente;
        oListVerificacionCliente = appDatabase.GetVerificacionClienteDAO().ListaVerifiacionCliente();

        int i;
        //ArrayList<clsVerificacionCliente> oListaVerificacionCliente;
        oListaVerificacionCliente=new ArrayList<clsVerificacionCliente>();
        clsVerificacionCliente oVerificacionCliente;
        for(i=0;i<=oListVerificacionCliente.size()-1;i++){
            oVerificacionCliente= new clsVerificacionCliente();
            oVerificacionCliente.nCodCred=oListVerificacionCliente.get(i).nCodCred;
            oVerificacionCliente.cCliente=oListVerificacionCliente.get(i).cCliente;
            oVerificacionCliente.cDoc=oListVerificacionCliente.get(i).cDoc;
            oVerificacionCliente.nVerifDom=oListVerificacionCliente.get(i).nVerifDom;
            oVerificacionCliente.nVerifNeg=oListVerificacionCliente.get(i).nVerifNeg;
            oVerificacionCliente.nResultado=oListVerificacionCliente.get(i).nResultado;
            oVerificacionCliente.nResultado=oListVerificacionCliente.get(i).nResultado;
            oVerificacionCliente.nLatNeg=oListVerificacionCliente.get(i).nLatNeg;
            oVerificacionCliente.nLongNeg=oListVerificacionCliente.get(i).nLongNeg;
            oVerificacionCliente.nPrestampo=oListVerificacionCliente.get(i).nPrestampo;
            oVerificacionCliente.cUserSolic=oListVerificacionCliente.get(i).cUserSolic;
            oVerificacionCliente.cNombreGrupo=oListVerificacionCliente.get(i).cNombreGrupo;

            oListaVerificacionCliente.add(oVerificacionCliente);

        }

        for(i=0;i<=oListaVerificacionCliente.size()-1;i++){
            oListaVerificacionCliente.get(i).nDistancia=G.Distancia(Latitud,Longitud,oListaVerificacionCliente.get(i).nLatNeg,oListaVerificacionCliente.get(i).nLongNeg);
        }

        oListaVerificacionCliente=ListaOrdenada(oListaVerificacionCliente);
        temp = oListaVerificacionCliente; // mdipas 24.10.2024

        lstverificaciones.setHasFixedSize(true);
        lstverificaciones.setLayoutManager(new LinearLayoutManager(bandejaverificacion.this));
        lstverificaciones.setAdapter(new clsAdapterBandejaVerif(oListaVerificacionCliente,G));


    }

    public ArrayList<clsVerificacionCliente>  ListaOrdenada( ArrayList<clsVerificacionCliente> Lista){

        ArrayList<clsVerificacionCliente> ArrResp;
        clsVerificacionCliente Aux;
        Aux= new clsVerificacionCliente();

        ArrResp=Lista;

        int i,j,k;

        for (i=1;i<ArrResp.size()-1;i++){
            for (j=0;j<(ArrResp.size()-1)-i;j++) {

                if (ArrResp.get(j).nDistancia > ArrResp.get(j + 1).nDistancia) {
                        Aux = ArrResp.get(j);
                        ArrResp.set(j, ArrResp.get(j + 1));
                        ArrResp.set(j + 1, Aux);
                    }

            }
        }


        return  ArrResp;
    }


    public void ValidaUsuario(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=22;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();


                if (oNegResp.nExisteUsuario==0){
                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(bandejaverificacion.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    bandejaverificacion.this.finish();
                    Toast.makeText(bandejaverificacion.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{

                    ValidaRol();

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(bandejaverificacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(bandejaverificacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }

                Cerrarventana();
            }
        });


    }

    public void Cerrarventana(){
        this.finish();
    }

    public void ValidaRol(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=70;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        //Verificador
        CC.nCodRol=3;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();


                if (oNegResp.nResultado!=1) {
                    Toast.makeText(bandejaverificacion.this, "No Cuenta con el Rol para esta Opcion", Toast.LENGTH_SHORT).show();
                    Cerrarventana();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(bandejaverificacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(bandejaverificacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
                Cerrarventana();
            }
        });


    }

    public void RecuperaDatosBandejaVerificacion(){

        restService= new RestService();
        CC= new inNegocio();

        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(this);
        List<eVerificacionCliente> oBDVerificacionCliente;
        oBDVerificacionCliente=appDatabase.GetVerificacionClienteDAO().ListaVerifiacionCliente();
        int i;

        CC.nSolicitud=83;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                if (bandejaverificacion.this.pd != null) {
                    bandejaverificacion.this.pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    appDatabase = AppDatabas.getIntance(bandejaverificacion.this);

                    if(oNegResp.oBandejaVerificacion!=null){
                        if(oNegResp.oBandejaVerificacion.size()>0){
                            appDatabase = AppDatabas.getIntance(bandejaverificacion.this);
                            eVerificacionCliente oVerificacionCliente;

                            int j;
                            int k;

                            for(j=0;j<=oNegResp.oBandejaVerificacion.size()-1;j++){
                                oVerificacionCliente= new eVerificacionCliente();
                                oVerificacionCliente.cDoc=oNegResp.oBandejaVerificacion.get(j).cDoc;
                                oVerificacionCliente.cCliente=oNegResp.oBandejaVerificacion.get(j).cCliente;
                                oVerificacionCliente.cUserSolic=oNegResp.oBandejaVerificacion.get(j).cUserSolic;
                                oVerificacionCliente.nCodCred=oNegResp.oBandejaVerificacion.get(j).nCodCred;
                                oVerificacionCliente.cRazonSocial=oNegResp.oBandejaVerificacion.get(j).cRazonSocial;
                                oVerificacionCliente.cDirecNeg=oNegResp.oBandejaVerificacion.get(j).cDirecNeg;
                                oVerificacionCliente.cReferenciaNeg=oNegResp.oBandejaVerificacion.get(j).cReferenciaNeg;
                                oVerificacionCliente.nLatNeg=oNegResp.oBandejaVerificacion.get(j).nLatNeg;
                                oVerificacionCliente.nLongNeg=oNegResp.oBandejaVerificacion.get(j).nLongNeg;
                                oVerificacionCliente.cCodActEcon=oNegResp.oBandejaVerificacion.get(j).cCodActEcon;
                                oVerificacionCliente.cDirecDom=oNegResp.oBandejaVerificacion.get(j).cDirecDom;
                                oVerificacionCliente.cReferenciaDom=oNegResp.oBandejaVerificacion.get(j).cReferenciaDom;
                                oVerificacionCliente.nPrestampo=oNegResp.oBandejaVerificacion.get(j).nPrestampo;
                                oVerificacionCliente.nNumCuotas=oNegResp.oBandejaVerificacion.get(j).nNumCuotas;
                                oVerificacionCliente.nMontoCuota=oNegResp.oBandejaVerificacion.get(j).nMontoCuota;
                                oVerificacionCliente.cMovil=oNegResp.oBandejaVerificacion.get(j).cMovil;
                                oVerificacionCliente.nResultado=oNegResp.oBandejaVerificacion.get(j).nResultado;
                                oVerificacionCliente.nVerifDom=oNegResp.oBandejaVerificacion.get(j).nVerifDom;
                                oVerificacionCliente.nVerifNeg=oNegResp.oBandejaVerificacion.get(j).nVerifNeg;
                                oVerificacionCliente.nVerifCualitativa = oNegResp.oBandejaVerificacion.get(j).nVerifCuali;
                                oVerificacionCliente.nVerifReferencia = oNegResp.oBandejaVerificacion.get(j).nVerifRefe;

                                oVerificacionCliente.nCumpleConAntNeg = oNegResp.oBandejaVerificacion.get(j).nCumpleConAntNeg;
                                oVerificacionCliente.nPropietario = oNegResp.oBandejaVerificacion.get(j).nEsPropietario;
                                oVerificacionCliente.nPoseeEmpleados = oNegResp.oBandejaVerificacion.get(j).nPoseeEmpleados;
                                oVerificacionCliente.nNroEmpleados = oNegResp.oBandejaVerificacion.get(j).nNroEmpleados;
                                oVerificacionCliente.nRotuloVisible = oNegResp.oBandejaVerificacion.get(j).nTieneRotuloVisible;
                                oVerificacionCliente.nCuentaNegoInfra = oNegResp.oBandejaVerificacion.get(j).nNegoCuentaInfra;
                                oVerificacionCliente.nCuentaPermiOpe = oNegResp.oBandejaVerificacion.get(j).nCuentaPermiOpe;
                                oVerificacionCliente.nObservaAfluCli = oNegResp.oBandejaVerificacion.get(j).nObservaAfluCli;
                                oVerificacionCliente.nUbicaFacilAcceso = oNegResp.oBandejaVerificacion.get(j).nUbicaFacilAcceso;
                                oVerificacionCliente.nBuenaRefeZona = oNegResp.oBandejaVerificacion.get(j).nTieneBuenaRefeZona;
                                oVerificacionCliente.nTieneBuenaActit = oNegResp.oBandejaVerificacion.get(j).nTieneProspBuenaActi;
                                oVerificacionCliente.nTieneHoraAtencion = oNegResp.oBandejaVerificacion.get(j).nTieneHoraAtencion;
                                oVerificacionCliente.nAquilaCasa = oNegResp.oBandejaVerificacion.get(j).nAquilaCasa;
                                oVerificacionCliente.nTiempoAquila = oNegResp.oBandejaVerificacion.get(j).nTiempoAquila;
                                oVerificacionCliente.nDependientes = oNegResp.oBandejaVerificacion.get(j).nTieneDependientes;
                                oVerificacionCliente.nNroDependientes = oNegResp.oBandejaVerificacion.get(j).nNroDependientes;
                                oVerificacionCliente.cHoraInicio = oNegResp.oBandejaVerificacion.get(j).cHoraInicio;
                                oVerificacionCliente.cHoraFinal = oNegResp.oBandejaVerificacion.get(j).cHoraFinal;
                                oVerificacionCliente.nNivelDelincuencia = oNegResp.oBandejaVerificacion.get(j).nNivelDelincuencia;
                                oVerificacionCliente.cComentarioCPD = oNegResp.oBandejaVerificacion.get(j).cComentarioCPD;
                                oVerificacionCliente.cNombreGrupo = oNegResp.oBandejaVerificacion.get(j).cNombreGrupo;
                                appDatabase.GetVerificacionClienteDAO().update(oVerificacionCliente);
                            }

                            RecuperaDatosBandeja();
                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (bandejaverificacion.this.pd != null) {
                    bandejaverificacion.this.pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(bandejaverificacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(bandejaverificacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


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

    void filter(String text){
        temp = new ArrayList();
        for(clsVerificacionCliente d: oListaVerificacionCliente){
            if( d.cDoc.contains(text) || d.cNombreGrupo.toUpperCase().contains(text.toUpperCase()) ){
                temp.add(d);
            }
        }

        lstverificaciones.setHasFixedSize(true);
        lstverificaciones.setLayoutManager(new LinearLayoutManager(bandejaverificacion.this));
        lstverificaciones.setAdapter(new clsAdapterBandejaVerif(temp,G));

    }

}
