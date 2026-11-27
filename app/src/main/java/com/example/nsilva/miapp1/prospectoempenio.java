package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.AlertDialog;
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
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import com.example.nsilva.miapp1.entidad.dProspeccionEmp;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class prospectoempenio extends AppCompatActivity implements LocationListener {

    EditText txtdoc;
    EditText txtnomape;
    EditText txtmovil;
    EditText txtDirec;
    EditText txtrefer;
    EditText txtprestamo;
    EditText txtArticulo;
    EditText txthoravisita;
    CheckBox chkdelivery;
    Button cmdregistrar;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;

    public ClaseGlobal G;

    public Double Latitud=0.0;
    public Double Longitud=0.00;
    public LocationManager locationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prospectoempenio);

        txtdoc=(EditText)findViewById(R.id.txtdoc);
        txtnomape=(EditText)findViewById(R.id.txtnomape);
        txtmovil=(EditText)findViewById(R.id.txtmovil);
        txtDirec=(EditText)findViewById(R.id.txtDirec);
        txtrefer=(EditText)findViewById(R.id.txtrefer);
        txtprestamo=(EditText)findViewById(R.id.txtprestamo);
        txtArticulo=(EditText)findViewById(R.id.txtArticulo);
        txthoravisita=(EditText)findViewById(R.id.txthoravisita);
        chkdelivery=(CheckBox)findViewById(R.id.chkdelivery);
        cmdregistrar=(Button)findViewById(R.id.cmdregistrar);


        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        Latitud=0.0;
        Longitud=0.0;

        try{
                locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    final androidx.appcompat.app.AlertDialog.Builder dialog = new androidx.appcompat.app.AlertDialog.Builder(this);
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

                Location L;
                L=locationManager.getLastKnownLocation(provider);
                Latitud=L.getLatitude();
                Longitud=L.getLongitude();

        } catch (Exception e) {

        }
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

    public boolean ValidaDatos(){

        if (txtdoc.getText().toString().trim().length()!=8){
            Toast.makeText(this,"Longitud de Documento Incorrecto",Toast.LENGTH_SHORT).show();
            return  false;
        }
        if (!isNumeric(txtprestamo.getText().toString().trim())){
            Toast.makeText(this,"Monto de Prestamo Incorrecto Incorrecto",Toast.LENGTH_SHORT).show();
            return  false;
        }

        return  true;
    }

    public void cerrar(){
        this.finish();
    }

    public void EjecutaRegistroProspeccion(){

        dProspeccionEmp T;
        T= new dProspeccionEmp();

        try {

        if (!ValidaDatos()){
            return;
        }

        T.cArticulo=txtArticulo.getText().toString().trim();
        T.cDireccion=txtDirec.getText().toString().trim();
        T.cDoc=txtdoc.getText().toString().trim();
        T.cMovil=txtmovil.getText().toString().trim();
        T.cNomApe=txtnomape.getText().toString().trim();
        T.cReferencia=txtrefer.getText().toString().trim();
        if (chkdelivery.isChecked()){
            T.nDelivery=1;
        }else{
            T.nDelivery=0;
        }
        T.nPrestamo=Double.valueOf(txtprestamo.getText().toString().trim());
        T.nLatitud=Latitud;
        T.nLongitud=Longitud;
        T.cHoraVisita=txthoravisita.getText().toString().trim();

        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=33;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.oProspeccionEmp=T;

        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();


                Toast.makeText(prospectoempenio.this,oNegResp_Pagos.sRespuesta,Toast.LENGTH_SHORT).show();
                cerrar();

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (t instanceof IOException){
                    Toast.makeText(prospectoempenio.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(prospectoempenio.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(prospectoempenio.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });

        } catch (Exception e) {
            String S;
            S=e.getMessage();
            S=S;
        }

    }

    public void RegistraProspeccion(View v){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va Registrar la Prospeccion, Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something

                        EjecutaRegistroProspeccion();

                    }
                })
                .setNegativeButton("No", null)						//Do nothing on no
                .show();

    }

    @Override
    public void onLocationChanged(Location location) {
        //Toast.makeText(getApplicationContext(), "Capturó Evento GPS", Toast.LENGTH_LONG).show();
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
        Toast.makeText(getBaseContext(), "Gps Esta Apagado!! la Aplicacion se CERRARÁ, puede ocacionar problemas con la Aplicacion por favor encienda el GPS ",
                Toast.LENGTH_SHORT).show();

        System.exit(0);


    }

}
