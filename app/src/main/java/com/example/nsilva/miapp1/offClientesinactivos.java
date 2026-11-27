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
import android.util.Log;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eClientesInactivos;

import java.io.IOException;
import java.text.DateFormat;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class offClientesinactivos extends AppCompatActivity implements LocationListener {
    public ClaseGlobal G;
    public Double Latitud;
    public Double Longitud;
    public LocationManager locationManager;

    Switch optordalfab;
    Switch optfecha;
    Switch optdistancia;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


    public void ValidaUsuario(){
        //Validar online en caso el usuario ya no exista eliminar todas las tablas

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
                    appDatabase = AppDatabas.getIntance(offClientesinactivos.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();

                    offClientesinactivos.this.finish();
                    Toast.makeText(offClientesinactivos.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    /*
                    R=G.ValidaUsuarioOffLine("1",offClientesinactivos.this);
                    if (R.compareTo("1")!=0){
                        offClientesinactivos.this.finish();
                        Toast.makeText(offClientesinactivos.this,R,Toast.LENGTH_SHORT).show();
                    }
                     */

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    /*
                    R=G.ValidaUsuarioOffLine("1",offClientesinactivos.this);
                    if (R.compareTo("1")!=0){
                        offClientesinactivos.this.finish();
                        Toast.makeText(offClientesinactivos.this,R,Toast.LENGTH_SHORT).show();
                    }
                    */
                    Toast.makeText(offClientesinactivos.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(offClientesinactivos.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    private boolean isLocationEnabled() {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_off_clientesinactivos);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        ValidaUsuario();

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


        optordalfab=(Switch) findViewById(R.id.switch3);
        optfecha=(Switch) findViewById(R.id.switch1);
        optdistancia=(Switch) findViewById(R.id.switch2);

        optordalfab.setChecked(false);
        optfecha.setChecked(true);
        optdistancia.setChecked(false);

        optfecha.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // do something, the isChecked will be
                // true if the switch is in the On position
                if (optfecha.isChecked()){
                    optdistancia.setChecked(false);
                    optordalfab.setChecked(false);

                    CargaLista();

                }

            }
        });

        optdistancia.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // do something, the isChecked will be
                // true if the switch is in the On position
                if (optdistancia.isChecked()){
                    optfecha.setChecked(false);
                    optordalfab.setChecked(false);

                    CargaLista();
                }

            }
        });


        optordalfab.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // do something, the isChecked will be
                // true if the switch is in the On position
                if (optordalfab.isChecked()){
                    optfecha.setChecked(false);
                    optdistancia.setChecked(false);

                    CargaLista();
                }
            }
        });

        RecuperaData();

    }


    public void RecuperaData(){
        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=85;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.nCodAge=Integer.valueOf(G.sCodAge);


        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;
                int i,j;
                int N;

                if (offClientesinactivos.this.pd != null) {
                    offClientesinactivos.this.pd.dismiss();
                }


                S=response.body().sRespuesta;
                oNegResp=response.body();

                appDatabase = AppDatabas.getIntance(offClientesinactivos.this);

                LLenaData();
                CargaLista();
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (offClientesinactivos.this.pd != null) {
                    offClientesinactivos.this.pd.dismiss();
                }


                if (t instanceof IOException){

                    Toast.makeText(offClientesinactivos.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(offClientesinactivos.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }


            }
        });


    }

    public void LLenaData(){

        int i;
        eClientesInactivos oClientesInactivos;
        oClientesInactivos = new eClientesInactivos();
        appDatabase.GetClientesInactivosDAO().TruncateTable();
        for (i = 0; i <= oNegResp.oListaClientesInactivos.size() - 1; i++) {

            oClientesInactivos = new eClientesInactivos();
            oClientesInactivos.cDoc = oNegResp.oListaClientesInactivos.get(i).cDoc;

            oClientesInactivos.cCliente = oNegResp.oListaClientesInactivos.get(i).cCliente;

            oClientesInactivos.cDirecDom = oNegResp.oListaClientesInactivos.get(i).cDirecDom;

            oClientesInactivos.cMovil1 = oNegResp.oListaClientesInactivos.get(i).cMovil1;

            oClientesInactivos.cMovil2 = oNegResp.oListaClientesInactivos.get(i).cMovil2;
            oClientesInactivos.cTelfijo = oNegResp.oListaClientesInactivos.get(i).cTelfijo;
            oClientesInactivos.cDirecNegocio = oNegResp.oListaClientesInactivos.get(i).cDirecNegocio;
            oClientesInactivos.nLatNeg = oNegResp.oListaClientesInactivos.get(i).nLatNeg;
            oClientesInactivos.nLonNeg = oNegResp.oListaClientesInactivos.get(i).nLonNeg;
            oClientesInactivos.nLatDom = oNegResp.oListaClientesInactivos.get(i).nLatDom;
            oClientesInactivos.nLonDom = oNegResp.oListaClientesInactivos.get(i).nLonDom;
            oClientesInactivos.dUltFechaCancel = oNegResp.oListaClientesInactivos.get(i).dUltFechaCancel;
            oClientesInactivos.nMontoUltPrestamo = oNegResp.oListaClientesInactivos.get(i).nMontoUltPrestamo;
            oClientesInactivos.nCodAge = oNegResp.oListaClientesInactivos.get(i).nCodAge;


            appDatabase.GetClientesInactivosDAO().insert(oClientesInactivos);


        }

    }

    public List<eClientesInactivos>  ListaOrdenada(int nOrden, List<eClientesInactivos> Lista){

        List<eClientesInactivos> ArrResp;
        eClientesInactivos Aux;
        Aux= new eClientesInactivos();

        ArrResp=Lista;

        int i,j,k;

        for (i=1;i<ArrResp.size()-1;i++){
            for (j=0;j<(ArrResp.size()-1)-i;j++) {

                if (nOrden==1) {
                    if (ArrResp.get(j).nDistancia > ArrResp.get(j + 1).nDistancia) {
                        Aux = ArrResp.get(j);
                        ArrResp.set(j, ArrResp.get(j + 1));
                        ArrResp.set(j + 1, Aux);
                    }
                }
                if (nOrden==2) {
                    if (ArrResp.get(j).dUltFechaCancel.before(ArrResp.get(j + 1).dUltFechaCancel)) {
                        Aux = ArrResp.get(j);
                        ArrResp.set(j, ArrResp.get(j + 1));
                        ArrResp.set(j + 1, Aux);
                    }
                }
                if (nOrden==3) {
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

    public void CargaLista(){

        List<eClientesInactivos> ArrCliInactivos;
        appDatabase = AppDatabas.getIntance(offClientesinactivos.this);

        ArrCliInactivos=appDatabase.GetClientesInactivosDAO().ListaClientesInactivos();

        int i;
        for(i=0;i<=ArrCliInactivos.size()-1;i++){
            ArrCliInactivos.get(i).nDistancia=G.Distancia(Latitud,Longitud,ArrCliInactivos.get(i).nLatNeg,ArrCliInactivos.get(i).nLonNeg);
        }


        if (optfecha.isChecked()){
            ArrCliInactivos=ListaOrdenada(2,ArrCliInactivos);
        }
        if (optordalfab.isChecked()){
            ArrCliInactivos=ListaOrdenada(3,ArrCliInactivos);
        }
        if (optdistancia.isChecked()){
            ArrCliInactivos=ListaOrdenada(1,ArrCliInactivos);
        }

        RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstinactivos);
        ListaData.setHasFixedSize(true);
        ListaData.setLayoutManager(new LinearLayoutManager(offClientesinactivos.this));
        ListaData.setAdapter(new clsAdapterOffClientesinactivos(ArrCliInactivos,Latitud,Longitud,G,this));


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
