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
import android.widget.Button;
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
import com.example.nsilva.miapp1.entidad.dCalendarioPago;
import com.example.nsilva.miapp1.entidad.dPagoCredito;
import com.example.nsilva.miapp1.entidad.eCalendarioPago;
import com.example.nsilva.miapp1.entidad.ePago;
import com.example.nsilva.miapp1.ui.ConsultaBono;

import java.util.ArrayList;
import java.util.List;

public class offpagocredito extends AppCompatActivity implements LocationListener {
    AppDatabas appDatabase;
    public Double Latitud;
    public Double Longitud;
    public LocationManager locationManager;
    ArrayList<dPagoCredito> ArrListaPagos;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    public ClaseGlobal G;
    public int nIDGrupo=0;

    private boolean isLocationEnabled() {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    Switch optordalfab;
    Switch optfecha;
    Switch optdistancia;
    Switch optfaltanpagar;

    EditText txtnombres;
    EditText txtdiasatrasoini;
    EditText txtdiasatrasofin;

    Button btnUpdate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offpagocredito);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        try {
            nIDGrupo = Integer.valueOf(intent.getStringExtra("nIDGrupo"));
        } catch (Exception e) {
            nIDGrupo=0;
        }


        Latitud=0.0;
        Longitud=0.0;


        try{
            txtdiasatrasoini=(EditText) findViewById(R.id.txtdiasatrasoini);
            txtdiasatrasofin=(EditText) findViewById(R.id.txtdiasatrasofin);
            txtnombres=(EditText) findViewById(R.id.txtnombres);
            optordalfab=(Switch) findViewById(R.id.optordalfab);
            optfecha=(Switch) findViewById(R.id.optfecha);
            optdistancia=(Switch) findViewById(R.id.optdistancia);
            optfaltanpagar=(Switch) findViewById(R.id.optfaltanpagar);
            btnUpdate = findViewById( R.id.btnUpdate);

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



            optfecha.setTextOn("SI");
            optfecha.setTextOff("NO");
            optfecha.setChecked(true);

            optordalfab.setTextOn("SI");
            optordalfab.setTextOff("NO");
            optordalfab.setChecked(false);

            optdistancia.setTextOn("SI");
            optdistancia.setTextOff("NO");
            optdistancia.setChecked(false);


            optfaltanpagar.setChecked(true);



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

            optfaltanpagar.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    // do something, the isChecked will be
                    // true if the switch is in the On position
                        CargaLista();
                }
            });


            txtnombres.addTextChangedListener(new TextWatcher() {

                public void afterTextChanged(Editable s) {

                    CargaLista();
                }

                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                public void onTextChanged(CharSequence s, int start, int before, int count) {}
            });

            // mdipas 2024
            btnUpdate.setOnClickListener(v -> {
                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(offpagocredito.this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Va a Eliminar toda la bandeja para volver a Cargar, si tiene datos que ha registrado SE PERDERAN, Está Seguro que Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setNegativeButton("NO", (dialog, which) -> {
                            return;
                        })
                        .setPositiveButton("SI", (dialog, which) -> {
                            CargaLista();
                            return;
                        })
                        .show();
            });

            locationManager.requestLocationUpdates(provider,
                    20000, 10, this);

            Latitud=locationManager.getLastKnownLocation(provider).getLatitude();
            Longitud=locationManager.getLastKnownLocation(provider).getLongitude();

            CargaLista();


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public ArrayList<dPagoCredito> ListaOrdenada(int nOrden, ArrayList<dPagoCredito> Lista){

        ArrayList<dPagoCredito> ArrResp;
        ArrResp=new ArrayList<dPagoCredito>();
        dPagoCredito Aux;
        Aux= new dPagoCredito();

        ArrResp=Lista;

        int i,j,k;

        for (i=1;i<=ArrResp.size()-1;i++){
            for (j=0;j<=(ArrResp.size()-1)-i;j++) {

                if (nOrden==1) {
                    if (ArrResp.get(j).nDistancia > ArrResp.get(j + 1).nDistancia) {
                        Aux = ArrResp.get(j);
                        ArrResp.set(j, ArrResp.get(j + 1));
                        ArrResp.set(j + 1, Aux);
                    }
                }
                if (nOrden==2) {
                    if (ArrResp.get(j).UltFecCob.after(ArrResp.get(j + 1).UltFecCob)) {
                        Aux = ArrResp.get(j);
                        ArrResp.set(j, ArrResp.get(j + 1));
                        ArrResp.set(j + 1, Aux);
                    }
                }
                if (nOrden==3) {
                    if (ArrResp.get(j).cNomcliente.trim().compareTo(ArrResp.get(j + 1).cNomcliente.trim())>0) {
                        Aux = ArrResp.get(j);
                        ArrResp.set(j, ArrResp.get(j + 1));
                        ArrResp.set(j + 1, Aux);
                    }
                }

                if (nOrden==4) {
                    if (ArrResp.get(j).nOrdenRuta > ArrResp.get(j + 1).nOrdenRuta) {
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

        ClaseGlobal oGlobal= new ClaseGlobal();


        if( !oGlobal.isNumeric(txtdiasatrasoini.getText().toString().trim())){
            txtdiasatrasoini.setText("0");
        }

        if( !oGlobal.isNumeric(txtdiasatrasofin.getText().toString().trim())){
            txtdiasatrasofin.setText("999");
        }

        if(Integer.parseInt(txtdiasatrasoini.getText().toString().trim())>Integer.parseInt(txtdiasatrasofin.getText().toString().trim())){
            Toast.makeText(offpagocredito.this, "Dias de Atraso Inicial no puede ser mayor que los dias de atraso Final", Toast.LENGTH_SHORT).show();
            return;
        }

        List<ePago> ListaPagosCredito = null;
        List<eCalendarioPago> ListaCalendario;

        dPagoCredito oPago;
        dCalendarioPago oCalen;

        ArrListaPagos=new ArrayList<dPagoCredito>();

        ArrayList<dCalendarioPago> ArrListaCalendario;
        ArrListaCalendario=new ArrayList<dCalendarioPago>();

        appDatabase = AppDatabas.getIntance(offpagocredito.this);
        if (txtnombres.getText().toString().trim().length()>0){
            if (nIDGrupo>0){
                ListaPagosCredito = appDatabase.GetPagoDAO().LIstaPagosFiltradoGrupo(txtnombres.getText().toString().trim() + "%", nIDGrupo);

            }else {
                ListaPagosCredito = appDatabase.GetPagoDAO().LIstaPagosFiltrado(txtnombres.getText().toString().trim() + "%");
            }
        }else{
            if (optfaltanpagar.isChecked()){
                if (nIDGrupo>0) {
                    ListaPagosCredito = appDatabase.GetPagoDAO().LIstaPagosFaltanAmortizarGrupo(nIDGrupo,Integer.parseInt(txtdiasatrasoini.getText().toString().trim()),Integer.parseInt(txtdiasatrasofin.getText().toString().trim()));
                }else{
                    ListaPagosCredito = appDatabase.GetPagoDAO().LIstaPagosFaltanAmortizar(Integer.parseInt(txtdiasatrasoini.getText().toString().trim()),Integer.parseInt(txtdiasatrasofin.getText().toString().trim()));
                }
            }else{
                if (nIDGrupo>0) {
                    ListaPagosCredito = appDatabase.GetPagoDAO().LIstaPagosGrupo(nIDGrupo,Integer.parseInt(txtdiasatrasoini.getText().toString().trim()),Integer.parseInt(txtdiasatrasofin.getText().toString().trim()));
                }else {
                    ListaPagosCredito = appDatabase.GetPagoDAO().LIstaPagos(Integer.parseInt(txtdiasatrasoini.getText().toString().trim()),Integer.parseInt(txtdiasatrasofin.getText().toString().trim()));
                }
            }

        }

        int i,j;

        for(i=0;i<=ListaPagosCredito.size()-1;i++){
            oPago= new dPagoCredito();
            oPago.bPagadoHoy= ListaPagosCredito.get(i).bPagadoHoy;
            oPago.cCodUsuCob = ListaPagosCredito.get(i).cCodUsuCob;
            oPago.cDireccionDom = ListaPagosCredito.get(i).cDireccionDom;
            oPago.cDirecNeg = ListaPagosCredito.get(i).cDirecNeg;
            oPago.cDoc = ListaPagosCredito.get(i).cDoc;
            oPago.cMovil = ListaPagosCredito.get(i).cMovil;
            oPago.cMovil2 = ListaPagosCredito.get(i).cMovil2;
            oPago.cNomcliente = ListaPagosCredito.get(i).cNomcliente;
            oPago.cRazonSocial = ListaPagosCredito.get(i).cRazonSocial;
            oPago.cReferencia = ListaPagosCredito.get(i).cReferencia;
            oPago.cZonaNegocio = ListaPagosCredito.get(i).cZonaNegocio;
            oPago.cZonaPersona = ListaPagosCredito.get(i).cZonaPersona;
            oPago.dFechaVenc = ListaPagosCredito.get(i).dFechaVenc;
            oPago.nCodAge = ListaPagosCredito.get(i).nCodAge;
            oPago.nCodCred = ListaPagosCredito.get(i).nCodCred;
            oPago.nDeudaAtrasada = ListaPagosCredito.get(i).nDeudaAtrasada;
            oPago.nDiasAtraso = ListaPagosCredito.get(i).nDiasAtraso;
            oPago.nLatitud = ListaPagosCredito.get(i).nLatitud;
            oPago.nLongitud = ListaPagosCredito.get(i).nLongitud;
            oPago.nMonto = ListaPagosCredito.get(i).nMonto;
            oPago.nMontoCancelaCredito = ListaPagosCredito.get(i).nMontoCancelaCredito;
            oPago.nMontoCancelaCuota = ListaPagosCredito.get(i).nMontoCancelaCuota;
            oPago.nNroProxCuota = ListaPagosCredito.get(i).nNroProxCuota;
            oPago.nPagoMinio = ListaPagosCredito.get(i).nPagoMinio;
            oPago.nPrestamo = ListaPagosCredito.get(i).nPrestamo;
            oPago.sAmpliacion = ListaPagosCredito.get(i).sAmpliacion;
            oPago.UltFecCob = ListaPagosCredito.get(i).UltFecCob;
            oPago.cCodUsuAnalista = ListaPagosCredito.get(i).cCodUsuAnalista;
            oPago.nOrdenRuta = ListaPagosCredito.get(i).nOrdenRuta;
            oPago.nDistancia=G.Distancia(Latitud,Longitud, Double.valueOf(oPago.nLatitud),Double.valueOf(oPago.nLongitud));
            oPago.nIDGrupo= ListaPagosCredito.get(i).nIDGrupo;

            ListaCalendario=appDatabase.GetCalendarioPagoDAO().LIstaCalendario(oPago.nCodCred);
            for(j=0;j<=ListaCalendario.size()-1;j++){
                oCalen=new dCalendarioPago();
                oCalen.dFechaPago=ListaCalendario.get(j).dFechaPago;
                oCalen.dFechaVenc=ListaCalendario.get(j).dFechaVenc;
                oCalen.nCapital=ListaCalendario.get(j).nCapital;
                oCalen.nCapPag=ListaCalendario.get(j).nCapPag;
                oCalen.nCodAge=ListaCalendario.get(j).nCodAge;
                oCalen.nCodCred=ListaCalendario.get(j).nCodCred;
                oCalen.nEstado=ListaCalendario.get(j).nEstado;
                oCalen.nIgv=ListaCalendario.get(j).nIgv;
                oCalen.nIgvPag=ListaCalendario.get(j).nIgvPag;
                oCalen.nInteres=ListaCalendario.get(j).nInteres;
                oCalen.nIntPag=ListaCalendario.get(j).nIntPag;
                oCalen.nNroCuota=ListaCalendario.get(j).nNroCuota;

                ArrListaCalendario.add(oCalen);

            }

            oPago.setCalendario(ArrListaCalendario);

            ArrListaPagos.add(oPago);

        }

        if (optordalfab.isChecked()){
            ArrListaPagos=ListaOrdenada(3,ArrListaPagos);
        }

        if (optfecha.isChecked()){
            ArrListaPagos=ListaOrdenada(2,ArrListaPagos);
        }
        if (optdistancia.isChecked()){
            ArrListaPagos=ListaOrdenada(1,ArrListaPagos);
        }


        RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstPagos);
        ListaData.setHasFixedSize(true);
        ListaData.setLayoutManager(new LinearLayoutManager(offpagocredito.this));
        ListaData.setAdapter(new clsAdapterOffListaPagos(ArrListaPagos,Latitud,Longitud,G,this,nIDGrupo));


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

    @Override
    protected void onStart() {
        super.onStart();

        CargaLista();
    }



}
