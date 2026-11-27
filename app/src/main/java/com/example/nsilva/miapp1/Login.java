package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eUsuario;
import com.example.nsilva.miapp1.entidad.eUsuarioroles;
import com.example.nsilva.miapp1.entidad.eVarnegocio;
import com.example.nsilva.miapp1.service.APICallback;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import retrofit2.Call;
import retrofit2.Callback;

public class Login extends BaseActivity {
    public LocationManager locationManager;
    public static final String EXTRA_MESSAGE = "com.example.myfirstapp.MESSAGE";
    public Boolean bPermisoImei;
    public Boolean bPermisoGPS;
    public TextView TxtUser;
    public TextView TxtPass;
    ClaseGlobal G;

    eUsuario oUsuario;
    eUsuarioroles oUsuarioroles;
    eCatalogocodigos oCatalogocodigos;


    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    inNegocio2 CC2;

    outNegocio oNegResp;
    private ProgressDialog pd = null;
    List<eVarnegocio> oListaVarnegocio;
    TextView tvVersionApp;

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        switch (requestCode) {
            case 1001: {
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED
                        && (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                        || ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
                )) {

                    LlamaMenuMain();

                }
            }
            case 225: {
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED
                        && (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                        || ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED

                )) {

                    LlamaMenuMain();

                }
            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        G=new ClaseGlobal();

        TxtUser = (EditText) findViewById(R.id.TxtUser);
        G.SetUser(TxtUser.getText().toString());

        TxtPass = (EditText) findViewById(R.id.TxtPass);
        G.SetClave(TxtPass.getText().toString());

        tvVersionApp = findViewById( R.id.textView6 );

        ValidaPermisos();
    }

    public boolean ValidaPermisos(){
        if (  ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, 1001);

            return false;
        }else {
            /*
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ) {
                ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.READ_EXTERNAL_STORAGE,Manifest.permission.WRITE_EXTERNAL_STORAGE}, 225);
                return  false;
            }else{
                return true;
            }
            */
            return  true;
        }

    }

    private void showAlert() {
        final AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("Habilitar Localizacion")
                .setMessage("Esta Aplicacion Necesita activar el GPS para que pueda funcionar correctamente, por Favor Active el GPS")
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

    public  String getImei(Context c) {
        String imei = "";
        bPermisoImei=false;

        TelephonyManager telephonyManager = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (checkSelfPermission(Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED) {
                bPermisoImei=true;
                if (telephonyManager != null) {
                    try {
                        imei = telephonyManager.getImei();
                    } catch (Exception e) {
                        e.printStackTrace();
                        imei = Settings.Secure.getString(this.getContentResolver(), Settings.Secure.ANDROID_ID);
                    }
                }
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_PHONE_STATE}, 1010);
            }
        } else {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED) {
                bPermisoImei=true;
                if (telephonyManager != null) {
                    imei = telephonyManager.getDeviceId();
                }
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_PHONE_STATE}, 1010);
            }
        }


        return imei;
    }

    public  String getImei_2(Context c) {

        try{

                int permissionCheck = ContextCompat.checkSelfPermission(c, android.Manifest.permission.READ_PHONE_STATE );

                if (permissionCheck != PackageManager.PERMISSION_GRANTED) {
                    Log.i("Mensaje", "No se tiene permiso.");
                    bPermisoImei=false;
                    ActivityCompat.requestPermissions((Activity) c, new String[]{android.Manifest.permission.READ_PHONE_STATE }, 225);
                    return "";
                } else {
                    bPermisoImei=true;
                    Log.i("Mensaje", "Se tiene permiso!");
                }


                TelephonyManager telephonyManager = (TelephonyManager) c
                        .getSystemService(Context.TELEPHONY_SERVICE);
                return telephonyManager.getDeviceId();


        }catch(Exception e){

            Toast.makeText(Login.this, e.getMessage(), Toast.LENGTH_SHORT).show();

            if (Login.this.pd != null) {
                Login.this.pd.dismiss();
            }
        }

        return "";
    }

    public void ImportarDatos(){

        try {


            restService = new RestService();
            CC = new inNegocio();
            CC2 = new inNegocio2();

            CC.nSolicitud = 20;
            CC.sToken = "";
            CC.sCodUsu = TxtUser.getText().toString().trim();

            this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

            Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
            //Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio2(CC2);

            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    String S="";
                    DateFormat df;

                    if (Login.this.pd != null) {
                        Login.this.pd.dismiss();
                    }

                    S = response.body().sRespuesta;
                    oNegResp = response.body();

                        appDatabase = AppDatabas.getIntance(Login.this);
                        appDatabase.GetUsuarioDAO().TruncateTable();
                        appDatabase.GetVarnegocioDAO().TruncateTable(); // mdipas

                    int i;

                    oUsuarioroles = new eUsuarioroles();

                    if( oNegResp.oUsuarioroles == null || oNegResp.oUsuario == null ){ // mdipas 2024
                        AlertDialog.Builder builder = new AlertDialog.Builder(Login.this);
                        builder.setTitle("Aviso").setMessage("Usuario no existente.")
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .setPositiveButton("OK", (dialog, which) -> {
                                    return;
                                }).show();
                        return;
                    }

                    if(oNegResp.oUsuarioroles.size()>0 ){
                        appDatabase.GetUsuariorolesDAO().TruncateTable();
                    }
                    for (i = 0; i <= oNegResp.oUsuarioroles.size() - 1; i++) {

                        oUsuarioroles.cCodRol = oNegResp.oUsuarioroles.get(i).cCodRol;
                        oUsuarioroles.cCodUsu = oNegResp.oUsuarioroles.get(i).cCodUsu;

                        appDatabase.GetUsuariorolesDAO().insert(oUsuarioroles);
                    }

                    if(appDatabase.GetUsuariorolesDAO().NumeroRegistros(TxtUser.getText().toString().trim().toUpperCase())==0){
                        oUsuarioroles.cCodRol = "1";
                        oUsuarioroles.cCodUsu = TxtUser.getText().toString().trim();
                        appDatabase.GetUsuariorolesDAO().insert(oUsuarioroles);

                        oUsuarioroles.cCodRol = "2";
                        oUsuarioroles.cCodUsu = TxtUser.getText().toString().trim();
                        appDatabase.GetUsuariorolesDAO().insert(oUsuarioroles);

                    }

                    oUsuario = new eUsuario();
                    oUsuario.cCodUsu = oNegResp.oUsuario.cCodUsu.trim();
                    oUsuario.cIMEI = oNegResp.oUsuario.cIMEI.trim();
                    oUsuario.cNombres = oNegResp.oUsuario.cNombres.trim();
                    oUsuario.nCodAge = oNegResp.oUsuario.nCodAge;
                    oUsuario.sContrasenia = oNegResp.oUsuario.sContrasenia.trim();
                    oUsuario.dFechaCarga = new Date();
                    oUsuario.nMontoLimiteCob=oNegResp.oUsuario.nMontoLimiteCob;
                    oUsuario.nHoraIni=oNegResp.oUsuario.nHoraIni;
                    oUsuario.nHoraFin=oNegResp.oUsuario.nHoraFin;
                    oUsuario.nCierre=oNegResp.oUsuario.nCierre;
                    oUsuario.nVersion=oNegResp.oUsuario.nVersion;

                    appDatabase.GetUsuarioDAO().insert(oUsuario);

                    // mdipas - varnegocio
                    oListaVarnegocio = new ArrayList<>();
                    if( oNegResp.oListaVarnegocio != null ){
                        if( oNegResp.oListaVarnegocio.size() > 0 ){
                            appDatabase.GetVarnegocioDAO().insert( oNegResp.oListaVarnegocio );
                        }
                    }
                    //

                    LlamaMenuMainSincronizar();

                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {
                    if (Login.this.pd != null) {
                        Login.this.pd.dismiss();
                    }

                    AlertDialog.Builder builder = new AlertDialog.Builder(Login.this);
                    builder
                            .setTitle("Error")
                            .setMessage(t.getMessage())
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    return;

                                }
                            })
                            .show();
                    if (t instanceof IOException) {
                        return;
                    }
                    if (t instanceof IOException) {

                        Date D;
                        D = new Date();

                        Toast.makeText(Login.this, "No hay conexion a Internet", Toast.LENGTH_SHORT).show();

                        appDatabase = AppDatabas.getIntance(Login.this);
                        List<eUsuario> U;
                        appDatabase.GetUsuarioDAO().ActualizaLimiteCobranza(TxtUser.getText().toString().trim().toUpperCase());
                        U = appDatabase.GetUsuarioDAO().LIstaUsuario(TxtUser.getText().toString().trim().toUpperCase());

                        int nDias;


                        if (U.size() > 0) {
                            nDias = (int) (D.getTime() - U.get(0).dFechaCarga.getTime()) / 86400000;
                            if (nDias >= 1) {
                                appDatabase.GetUsuarioDAO().TruncateTable();
                            }
                        }

                        if (Login.this.pd != null) {
                            Login.this.pd.dismiss();
                        }

                        LlamaMenuMain();
                    } else {
                        Toast.makeText(Login.this, t.getMessage().toString(), Toast.LENGTH_SHORT).show();
                    }

                }
            });

        }catch(Exception e){

            if (Login.this.pd != null) {
                Login.this.pd.dismiss();
            }

            AlertDialog.Builder builder = new AlertDialog.Builder(Login.this);
            builder
                    .setTitle("Error")
                    .setMessage(e.getMessage())
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            return;

                        }
                    })
                    .show();

        }
    }

    public void DetectaError(String psMensaje){


        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("Checkpoint")
                .setMessage(psMensaje)
                .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                        return;
                    }
                });
        dialog.show();


        Toast.makeText(getApplicationContext(), psMensaje, Toast.LENGTH_SHORT).show();
    }

    boolean ValidaCierre(){

        List<eUsuario> U;
        appDatabase = AppDatabas.getIntance(this);
        U=appDatabase.GetUsuarioDAO().LIstaUsuario(G.sUser);

        // TODO: descomentar para PRODUCCION, validacion de hora.
        // mdipas 2024 descomentar para PRODUCCION
        /*
        Calendar calendario = Calendar.getInstance();
        int hora;
        hora =calendario.get(Calendar.HOUR_OF_DAY);

        if(hora>G.nHoraFin || hora<G.nHoraIni){
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
            builder.setMessage("NO SE PUEDE SINCRONIZAR DESPUES DE LAS " + String.valueOf(G.nHoraFin) + ", NI ANTES DE " + String.valueOf(G.nHoraIni))
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            androidx.appcompat.app.AlertDialog alert = builder.create();
            alert.show();

            return  false;
        }
        */

        if(U.size()>0) {
            if (U.get(0).nCierre == 1) {
                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
                builder.setMessage("NO SE PUEDEN SINCRONIZAR DESPUES DE HABER CERRADO SUS OPERACIONES")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                androidx.appcompat.app.AlertDialog alert = builder.create();
                alert.show();

                return false;

            }
        }
        return  true;

    }

    public void LlamaMenuMain(){
        try{
                    G=new ClaseGlobal();

                    locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

                    boolean isGPSEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
                    if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

                        ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, 1001);

                        //showAlert();
                        bPermisoGPS=false;
                        return;
                    }else {
                        bPermisoGPS=true;
                    };

                    Location loc = locationManager.getLastKnownLocation(LocationManager.PASSIVE_PROVIDER);

                    String sImei;
                    sImei=getImei(this);

                    if (!bPermisoGPS || !bPermisoImei ){

                        AlertDialog.Builder builder = new AlertDialog.Builder(this);
                        builder.setMessage("Debe Permitir el Uso de GPS y Telefono")
                                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                        System.exit(0);
                                    }
                                });
                        AlertDialog alert = builder.create();
                        alert.show();

                        return;
                    }

                    TxtUser = (EditText) findViewById(R.id.TxtUser);
                    G.SetUser(TxtUser.getText().toString());

                    TxtPass = (EditText) findViewById(R.id.TxtPass);
                    G.SetClave(TxtPass.getText().toString());


                    appDatabase = AppDatabas.getIntance(Login.this);
                    int nNumUsu;
                    int nNumRoles;
                    int nNumCatal;
                    List<eUsuario> UL;
                    UL=appDatabase.GetUsuarioDAO().LIstaUsuario(TxtUser.getText().toString().trim().toUpperCase());

                    nNumUsu=appDatabase.GetUsuarioDAO().NumeroRegistros(TxtUser.getText().toString().trim().toUpperCase());
                    nNumRoles=appDatabase.GetUsuariorolesDAO().NumeroRegistros(TxtUser.getText().toString().trim().toUpperCase());
                    nNumCatal=appDatabase.GetCatalogocodigosDAO().NumeroRegistros();

                    if (UL.size()>0){
                        G.nMontoLimiteCob=UL.get(0).nMontoLimiteCob;
                        G.nHoraIni=UL.get(0).nHoraIni;
                        G.nHoraFin=UL.get(0).nHoraFin;
                        G.nCierre=UL.get(0).nCierre;
                    }else{
                        G.nMontoLimiteCob=0.0;
                        G.nHoraIni=8;
                        G.nHoraFin=21;
                        G.nCierre=0;

                    }

                    //Valida Si Se tiene datos para Ingresar
                    if (nNumUsu==0 || nNumRoles==0 || nNumCatal==0){
                        AlertDialog.Builder builder = new AlertDialog.Builder(this);
                        builder.setMessage("No se encontraron Datos, Verifique que tenga Internet y vuelva a Ingresar")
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
                        return;
                    }

                    //Valida Clave de Usuario
                    List<eUsuario> U;
                    String sValida;
                    U=appDatabase.GetUsuarioDAO().LIstaUsuario(TxtUser.getText().toString().trim().toUpperCase());
                    if (U.size()>=1){
                        if( U.get(0).sContrasenia.compareTo(TxtPass.getText().toString().trim())==0){
                            sValida="1";
                            G.sIMEI= U.get(0).cIMEI;
                            G.sCodAge= String.valueOf(U.get(0).nCodAge);
                            G.sRol= appDatabase.GetUsuariorolesDAO().Maximorol(TxtUser.getText().toString().trim().toUpperCase());

                        }else{
                            sValida="Contraseña Invalida";
                        }

                    }else{
                        sValida="No se Encntraron Datos, Validar si tiene internet y volver a Ingresar";
                    }

                    //sValida=G.ValidaUsuario("0");

                    if (sValida.compareTo("1")!=0 ){

                        AlertDialog.Builder builder = new AlertDialog.Builder(this);
                        builder.setMessage(sValida)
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
                        return;
                    }

                    //G.RecuperaDatos();

                    if (G.sIMEI.trim().compareTo("-1")==0){
                        ActualizaIMEI(sImei);
                    }else{

                        if (sImei.trim().compareTo(G.sIMEI)!=0){

                            AlertDialog.Builder builder = new AlertDialog.Builder(this);
                            builder.setMessage("Este equipo no está asociado a este Usuario")
                                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                            System.exit(0);
                                        }
                                    });
                            AlertDialog alert = builder.create();
                            alert.show();




                        }else{

                            if (!ValidaCierre()){
                                return;
                            }

                            Intent intent = new Intent(this, menumain.class);
                            String message = "Hola";
                            intent.putExtra("DatosGloables", G);
                            startActivity(intent);

                        }
                    }

        }catch(Exception e) {

            AlertDialog.Builder builder = new AlertDialog.Builder(getApplicationContext());
            builder
                    .setTitle("Error")
                    .setMessage(e.getMessage())
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            return;

                        }
                    })
                    .show();

        }

    }

    public void LlamaMenuMainSincronizar_SINIMEI(){

        G=new ClaseGlobal();

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        boolean isGPSEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, 1001);

            //showAlert();
            bPermisoGPS=false;
            return;
        }else {
            bPermisoGPS=true;
        };

        Location loc = locationManager.getLastKnownLocation(LocationManager.PASSIVE_PROVIDER);

        String sImei="";
        //****************************************
        // ACTIVAR IMEI
        //****************************************
        sImei=getImei(this);
        bPermisoImei=true;

        if (!bPermisoGPS || !bPermisoImei ){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Permitir el Uso de GPS y Telefono")
                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                            System.exit(0);
                        }
                    });
            AlertDialog alert = builder.create();
            alert.show();

            return;
        }

        TxtUser = (EditText) findViewById(R.id.TxtUser);
        G.SetUser(TxtUser.getText().toString().toUpperCase());


        TxtPass = (EditText) findViewById(R.id.TxtPass);
        G.SetClave(TxtPass.getText().toString());


        appDatabase = AppDatabas.getIntance(Login.this);
        int nNumUsu;
        int nNumRoles;
        int nNumCatal;
        List<eUsuario> UL;
        UL=appDatabase.GetUsuarioDAO().LIstaUsuario(TxtUser.getText().toString().trim().toUpperCase());
        nNumUsu=appDatabase.GetUsuarioDAO().NumeroRegistros(TxtUser.getText().toString().trim().toUpperCase());
        nNumRoles=appDatabase.GetUsuariorolesDAO().NumeroRegistros(TxtUser.getText().toString().trim().toUpperCase());

        if (UL.size()>0){
            G.nMontoLimiteCob=UL.get(0).nMontoLimiteCob;
            G.nHoraIni=UL.get(0).nHoraIni;
            G.nHoraFin=UL.get(0).nHoraFin;
            G.nCierre=UL.get(0).nCierre;
        }else{
            G.nMontoLimiteCob=0.0;
            G.nHoraIni=8;
            G.nHoraFin=21;
            G.nCierre=0;

        }

        TextView textView6;
        textView6 = (TextView) findViewById(R.id.textView6);
        if (Double.valueOf(textView6.getText().toString().trim())<UL.get(0).nVersion){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Actualizar Su Version")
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
            return;
        }

        //Valida Si Se tiene datos para Ingresar
        if (nNumUsu==0 || nNumRoles==0 ){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No se encontraron Datos, Verifique que tenga Internet y vuelva a Ingresar")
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
            return;
        }

        //Valida Clave de Usuario
        List<eUsuario> U;
        String sValida;
        U=appDatabase.GetUsuarioDAO().LIstaUsuario(TxtUser.getText().toString().trim().toUpperCase());
        if (U.size()>=1){
            if( U.get(0).sContrasenia.compareTo(TxtPass.getText().toString().trim())==0){
                sValida="1";
                G.sIMEI= U.get(0).cIMEI;
                G.sCodAge= String.valueOf(U.get(0).nCodAge);
                G.sRol= appDatabase.GetUsuariorolesDAO().Maximorol(TxtUser.getText().toString().trim().toUpperCase());

            }else{
                sValida="Contraseña Invalida";
            }

        }else{
            sValida="No se Encntraron Datos, Validar si tiene internet y volver a Ingresar";
        }

        //sValida=G.ValidaUsuario("0");

        if (sValida.compareTo("1")!=0 ){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(sValida)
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
            return;
        }

        //*****************************************************************************
        //TEMPORAL
        //*****************************************************************************
        if (!ValidaCierre()){
            return;
        }

        Intent intent2 = new Intent(this, menumain.class);
        intent2.putExtra("DatosGloables", G);
        startActivity(intent2);

        //*****************************************************************************


    }

    public void LlamaMenuMainSincronizar(){

        G=new ClaseGlobal();

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        boolean isGPSEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, 1001);

            //showAlert();
            bPermisoGPS=false;
            return;
        }else {
            bPermisoGPS=true;
        };

        Location loc = locationManager.getLastKnownLocation(LocationManager.PASSIVE_PROVIDER);

        String sImei="";
        sImei=getImei(this);

        if (!bPermisoGPS || !bPermisoImei ){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Permitir el Uso de GPS y Telefono")
                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                            System.exit(0);
                        }
                    });
            AlertDialog alert = builder.create();
            alert.show();

            return;
        }

        TxtUser = (EditText) findViewById(R.id.TxtUser);
        G.SetUser(TxtUser.getText().toString().toUpperCase());


        TxtPass = (EditText) findViewById(R.id.TxtPass);
        G.SetClave(TxtPass.getText().toString());


        appDatabase = AppDatabas.getIntance(Login.this);
        int nNumUsu;
        int nNumRoles;
        int nNumCatal;
        List<eUsuario> UL;
        UL=appDatabase.GetUsuarioDAO().LIstaUsuario(TxtUser.getText().toString().trim().toUpperCase());
        nNumUsu=appDatabase.GetUsuarioDAO().NumeroRegistros(TxtUser.getText().toString().trim().toUpperCase());
        nNumRoles=appDatabase.GetUsuariorolesDAO().NumeroRegistros(TxtUser.getText().toString().trim().toUpperCase());

        if (UL.size()>0){
            G.nMontoLimiteCob=UL.get(0).nMontoLimiteCob;
            G.nHoraIni=UL.get(0).nHoraIni;
            G.nHoraFin=UL.get(0).nHoraFin;
            G.nCierre=UL.get(0).nCierre;
        }else{
            G.nMontoLimiteCob=0.0;
            G.nHoraIni=8;
            G.nHoraFin=21;
            G.nCierre=0;

        }

        TextView textView6;
        textView6 = findViewById(R.id.textView6);
        // validacion de version del aplicativo
        if (Double.valueOf(textView6.getText().toString().trim())<UL.get(0).nVersion){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Actualizar Su Version")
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
            return;
        }

        //Valida Si Se tiene datos para Ingresar
        if (nNumUsu==0 || nNumRoles==0 ){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No se encontraron Datos, Verifique que tenga Internet y vuelva a Ingresar")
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
            return;
        }

        //Valida Clave de Usuario
        List<eUsuario> U;
        String sValida;
        U=appDatabase.GetUsuarioDAO().LIstaUsuario(TxtUser.getText().toString().trim().toUpperCase());
        if (U.size()>=1){
            if( U.get(0).sContrasenia.compareTo(TxtPass.getText().toString().trim())==0){
                sValida="1";
                G.sIMEI= U.get(0).cIMEI;
                G.sCodAge= String.valueOf(U.get(0).nCodAge);
                G.sRol= appDatabase.GetUsuariorolesDAO().Maximorol(TxtUser.getText().toString().trim().toUpperCase());

            }else{
                sValida="Contraseña Invalida";
            }

        }else{
            sValida="No se Encontraron Datos, Validar si tiene internet y volver a Ingresar";
        }

        //sValida=G.ValidaUsuario("0");

        if (sValida.compareTo("1")!=0 ){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(sValida)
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
            return;
        }

        if (G.sIMEI.trim().compareTo("-1")==0){
            ActualizaIMEI(sImei);
        }else{

            if (sImei.trim().compareTo(G.sIMEI)!=0){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Este equipo no está asociado a este Usuario")
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                System.exit(0);
                            }
                        });
                AlertDialog alert = builder.create();
                alert.show();

            }else{

                if (!ValidaCierre()){
                    return;
                }

                // Actualizar la version del app al usuario.
                ActualizaVersionAppUser( Double.parseDouble( tvVersionApp.getText().toString() ));
                // ****************************************

                /*
                Intent intent = new Intent(this, menumain.class);
                String message = "Hola";
                intent.putExtra("DatosGloables", G);
                startActivity(intent);
                */

                /*
                Intent intent = new Intent(this, sincronizando.class);
                intent.putExtra("DatosGloables", G);
                startActivity(intent);
               */

            }
        }

    }

    public void LlamaMenu(View view){

        if(!ValidaPermisos()){

            AlertDialog.Builder builder = new AlertDialog.Builder(Login.this);
            builder
                    .setTitle("Error")
                    .setMessage("Vuelva a Ingresar a la Aplicación y acepte los permisos necesarios")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            return;

                        }
                    })
                    .show();

            return;
        }

        try {
        ImportarDatos();
        //LlamaMenuMain();
        }catch(Exception e) {

            Toast.makeText(Login.this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void ActualizaIMEI(String psImei){

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 44;
        CC.sToken = psImei;
        CC.sCodUsu = TxtUser.getText().toString().trim();

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();



            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (Login.this.pd != null) {
                    Login.this.pd.dismiss();
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(getApplicationContext());
                builder
                        .setTitle("Error")
                        .setMessage(t.getMessage())
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                return;

                            }
                        })
                        .show();

                if (t instanceof IOException) {

                    Toast.makeText(Login.this, "No hay conexion a Internet", Toast.LENGTH_SHORT).show();

                    if (Login.this.pd != null) {
                        Login.this.pd.dismiss();
                    }


                } else {
                    Toast.makeText(Login.this, t.getMessage().toString(), Toast.LENGTH_SHORT).show();
                }

            }
        });

    }

    private void ActualizaVersionAppUser( double pnVersion ) {
        restService = new RestService();
        CC = new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.sCodUsu = G.sUser.trim();
        CC.nSolicitud = 127;
        CC.nTasa = pnVersion;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                if( response.nResultado == 1 ) {

                    Intent intent = new Intent( Login.this, menumain.class );
                    intent.putExtra("DatosGloables", G);
                    startActivity(intent);

                }
            }
            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });
    }

}
