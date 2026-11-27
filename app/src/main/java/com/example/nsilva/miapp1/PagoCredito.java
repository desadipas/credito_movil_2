package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsMotivoNoPago;
import com.example.nsilva.miapp1.entidad.dCalendarioPago;
import com.example.nsilva.miapp1.entidad.dPagoCredito;
import com.example.nsilva.miapp1.entidad.dTransacPago;
import com.example.nsilva.miapp1.entidad.eCalendarioPago;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eKardexpago;
import com.example.nsilva.miapp1.entidad.ePago;
import com.example.nsilva.miapp1.entidad.eUsuario;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class PagoCredito extends AppCompatActivity implements LocationListener {
    public ClaseGlobal G;
    public dPagoCredito oPago;
    public dCalendarioPago oCalen;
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
    public int inputnCodCred;
    TextView LblDNICliente;
    public EditText txtcomentario;
    public EditText TxtPago;
    public Button CmdPagar;
    TextView lblpagopromedio;
    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;
    private ProgressDialog pd = null;

    int nIDGrupo=0;

    AppDatabas appDatabase;

    public void CerrarVentana(){
        this.finish();
    }

    public dPagoCredito oPagoCredito;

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

        List<eCatalogocodigos> oCatal;

        appDatabase = AppDatabas.getIntance(this);
        oCatal=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1012,"1012");

        ArrMotivos=new ArrayList<>();

        Integer i;
        for (i=0;i<=oCatal.size()-1;i++){
            ArrMotivos.add(oCatal.get(i).cDescripcion + "                                                                                                " + oCatal.get(i).cValor);
        }


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago_credito);

        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        //sCodAge=intent.getStringExtra("nCodAge");
        //sCodCred=intent.getStringExtra("nCodCred");

        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        inputnCodCred = (int) getIntent().getExtras().getSerializable("credito");
        //nIDGrupo= (int) getIntent().getExtras().getSerializable("nIDGrupo");
        nIDGrupo=0;

        lblpagopromedio=(TextView) findViewById(R.id.lblpagopromedio);
        txtcomentario=(EditText) findViewById(R.id.txtcomentario);
        CmdPagar=(Button) findViewById(R.id.CmdPagar);
        TxtPago=(EditText) findViewById(R.id.TxtPago);

        if(nIDGrupo>0){
            CmdPagar.setText("Cambiar Monto de Pago");
        }

        RecuperaDataOnline();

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


        TextView tv = (TextView) findViewById(R.id.LblMovil);
        tv.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                TextView tv2 = (TextView) findViewById(R.id.LblMovil);
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + tv2.getText().toString().trim()));
                startActivity(intent);

            }
        });

        LblDNICliente = (TextView)findViewById(R.id.LblDNICliente);

        LblDNICliente.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                // obtenemos el texto del textView3
                String text = LblDNICliente.getText().toString();
                ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("text",  text);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(getApplicationContext(),"DNI COPIADO",Toast.LENGTH_SHORT).show();
                return false;
            }
        });
    }

    public void LanzaMensajeCreditoParelaleo(String psDoc){

        //Lanzar Mensaje si tiene credito en paralelo y vencen hoy

        List<ePago> oCreditos;
        appDatabase = AppDatabas.getIntance(this);
        oCreditos=appDatabase.GetPagoDAO().ListaPagosDeCliente(psDoc);
        //Cliente tiene mas de 2 creditos Vigentes
        if (oCreditos.size()>1){
            Intent intent = new Intent(this, AvisoCredParalelo.class);
            intent.putExtra("sDoc", psDoc);
            startActivity(intent);

        }


    }

    private boolean isLocationEnabled() {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    public void CargaDataDeBD(){

        int i,j;

        List<ePago> ListaPagosCredito = null;
        List<eCalendarioPago> ListaCalendario;
        ArrayList<dCalendarioPago> ArrListaCalendario;
        ArrListaCalendario=new ArrayList<dCalendarioPago>();



        appDatabase = AppDatabas.getIntance(this);

        ListaPagosCredito=appDatabase.GetPagoDAO().ListaPagosDeCredito(inputnCodCred);

        i=0;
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
        oPago.nPagopromedio = ListaPagosCredito.get(i).nPagopromedio;
        oPago.nMontoCancelaCredito = ListaPagosCredito.get(i).nMontoCancelaCredito;
        oPago.nMontoCancelaCuota = ListaPagosCredito.get(i).nMontoCancelaCuota;
        oPago.nNroProxCuota = ListaPagosCredito.get(i).nNroProxCuota;
        oPago.nPagoMinio = ListaPagosCredito.get(i).nPagoMinio;
        oPago.nPrestamo = ListaPagosCredito.get(i).nPrestamo;
        oPago.sAmpliacion = ListaPagosCredito.get(i).sAmpliacion;
        oPago.UltFecCob = ListaPagosCredito.get(i).UltFecCob;
        oPago.nDistancia=G.Distancia(Latitud,Longitud, Double.valueOf(oPago.nLatitud),Double.valueOf(oPago.nLongitud));
        oPago.nCuotasTotales = ListaPagosCredito.get(i).nCuotasTotales;
        oPago.nCuotasPagadas = ListaPagosCredito.get(i).nCuotasPagadas;
        oPago.nCuotasPendientes = ListaPagosCredito.get(i).nCuotasPendientes;
        oPago.nProd = ListaPagosCredito.get(i).nProd;
        oPago.nCiclos = ListaPagosCredito.get(i).nCiclos;
        oPago.cCategoria = ListaPagosCredito.get(i).cCategoria;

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

        DecimalFormat DF=new DecimalFormat("###,###.##");


    }

    public void CargaData(){
        SimpleDateFormat df;


        sDoc=oPago.cDoc;
        LblDNICliente.setText(oPago.cDoc);
        TextView LblData = (TextView)findViewById(R.id.LblCliente);
        LblData.setText(oPago.cNomcliente);
        LblData = (TextView)findViewById(R.id.LblMovil);
        LblData.setText(oPago.cMovil);
        LblData = (TextView)findViewById(R.id.LblMovil2);
        LblData.setText(oPago.cMovil2);
        LblData = (TextView)findViewById(R.id.LblZonaCli);
        LblData.setText(oPago.cZonaPersona);
        LblData = (TextView)findViewById(R.id.LblDirecDom);
        LblData.setText(oPago.cDireccionDom);
        LblData = (TextView)findViewById(R.id.LblZonaNeg);
        LblData.setText(oPago.cZonaNegocio);
        LblData = (TextView)findViewById(R.id.LblDirecNeg);
        LblData.setText(oPago.cDirecNeg);
        LblData = (TextView)findViewById(R.id.LblPrestamo);
        LblData.setText(String.valueOf(oPago.nPrestamo));
        LblData = (TextView)findViewById(R.id.LblCodCred);
        LblData.setText( String.valueOf(oPago.nCodCred));
        LblData = (TextView)findViewById(R.id.LblNumCuota);
        LblData.setText(String.valueOf(oPago.nNroProxCuota));
        LblData = (TextView)findViewById(R.id.LblMontoCuota);
        LblData.setText(String.valueOf(oPago.nMonto));

        lblpagopromedio.setText(String.valueOf(oPago.nPagopromedio));

        df = new SimpleDateFormat("dd/MM/yyyy");
        LblData = (TextView)findViewById(R.id.LblFecVenc);
        LblData.setText(df.format(oPago.dFechaVenc));
        LblData = (TextView)findViewById(R.id.LblDeudaAtrasada);
        LblData.setText(String.valueOf(oPago.nDeudaAtrasada));
        LblData = (TextView)findViewById(R.id.LblDiasAtr);
        LblData.setText(String.valueOf(oPago.nDiasAtraso));
        LblData = (TextView)findViewById(R.id.LblRefencia);
        LblData.setText(oPago.cReferencia);
        LblData = (TextView)findViewById(R.id.LblRazonSocial);
        LblData.setText(oPago.cRazonSocial);
        LblData = (TextView)findViewById(R.id.LblMontoCancelaCuota);
        LblData.setText(String.valueOf(oPago.nMontoCancelaCuota));
        LblData = (TextView)findViewById(R.id.LblMontoCancelaCredito);
        LblData.setText(String.valueOf(oPago.nMontoCancelaCredito));
        LblData = (TextView)findViewById(R.id.LblPagoMinimo);
        LblData.setText(String.valueOf(oPago.nPagoMinio));

        LblData = (TextView)findViewById(R.id.LblCuotasTotales);
        LblData.setText(String.valueOf(oPago.nCuotasTotales));
        LblData = (TextView)findViewById(R.id.LblCuotasPagadas);
        LblData.setText(String.valueOf(oPago.nCuotasPagadas));
        LblData = (TextView)findViewById(R.id.LblCuotasPendientes);
        LblData.setText(String.valueOf(oPago.nCuotasPendientes));


        sLatitud=String.valueOf(oPago.nLatitud);
        sLongitud=String.valueOf(oPago.nLongitud);
        LblData = (TextView)findViewById(R.id.lblAmpliacion);
        LblData.setText(String.valueOf(oPago.sAmpliacion));
        if (LblData.getText().toString().trim().substring(0,1).compareTo("S")==0){
            LblData.setTextColor(Color.MAGENTA);
        }else{
            LblData.setTextColor(Color.GRAY);
        }

        if(G.sUser.trim().compareTo(oPago.cCodUsuCob.trim())!=0){
            TxtPago.setEnabled(false);
            CmdPagar.setEnabled(false);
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

    public void LlamaVerFotos(View view){

        Intent intent = new Intent(this, VerFotos.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("nCodAge", String.valueOf(oPago.nCodAge).trim());
        intent.putExtra("nCodCred", String.valueOf(oPago.nCodCred).trim());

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

        if (Double.parseDouble(TxtData.getText().toString())<0){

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

        if (Double.parseDouble(TxtData.getText().toString())==0 && nIDGrupo==0 ){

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

        //Valida que tenga saldo para cobrar
        Double nDepositos;
        Double nPagos;
        appDatabase = AppDatabas.getIntance(this);
        nDepositos=appDatabase.GetDepositosDAO().MontoDepositado(G.sUser);
        if (nDepositos==null){
            nDepositos=0.0;
        }
        nPagos=appDatabase.GetKardexpagoDAO().MontoCobrado(G.sUser);
        if (nPagos==null){
            nPagos=0.0;
        }

        List<eUsuario> U;
        U=appDatabase.GetUsuarioDAO().LIstaUsuario(G.sUser);


        if ((G.nMontoLimiteCob + nDepositos - nPagos) <= 0) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("URGENTE!!!!,EXECESO DE DINERO, NO PUEDE SEGUIR COBRANDO, HAGA EL DEPOSITO Y REGISTRELO EN LA APLICACION PARA PODER CONTINUAR CON LA COBRANZA")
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
                return false;

            }

        Calendar calendario = Calendar.getInstance();
        int hora;
        hora =calendario.get(Calendar.HOUR_OF_DAY);

        if(hora>G.nHoraFin || hora<G.nHoraIni){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("NO SE PUEDEN HACER PAGOS DESPUES DE LAS " + String.valueOf(G.nHoraFin) + ", NI ANTES DE " + String.valueOf(G.nHoraIni))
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

        Toast.makeText(this,String.valueOf(U.size()),Toast.LENGTH_SHORT).show();

        if (U.size()>0){
            if (U.get(0).nCierre == 1) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("NO SE PUEDEN HACER PAGOS DESPUES DE HABER CERRADO SUS OPERACIONES")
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
                return false;

            }
        }

        return true;
    }

    public int NumeroPagos(){

        int nNumPagos;
        int nNumPagosCred;
        int nNumPagosRealizados;

        appDatabase = AppDatabas.getIntance(this);
        nNumPagosCred=oPago.nNumPagosDelDia;
        nNumPagosRealizados=appDatabase.GetKardexpagoDAO().NumPagosRealizadosDelCredito(G.sUser, oPago.nCodCred);

        if (nNumPagosCred>=nNumPagosRealizados){
            nNumPagos=0;
        }else{
            nNumPagos=nNumPagosRealizados;
        }



        return nNumPagos;

    }

    public void cierraPantalla(){
        this.finish();

    }

    public void CargaPantallaAmpliacion(){

        if ((oPago.cCategoria.trim().compareTo("B")==0 || oPago.cCategoria.trim().compareTo("A")==0 || oPago.cCategoria.trim().compareTo("V")==0) && oPago.nCiclos>=10){

            Intent intent = new Intent(this, menudiariosemanal.class);
            intent.putExtra("DatosGloables", G);
            intent.putExtra("sProd", "7");
            intent.putExtra("nAmpliado", "1");
            intent.putExtra("vDoc", sDoc);


            startActivity(intent);


        }else{

            DecimalFormat D;
            D=new DecimalFormat("#####");
            Intent intent = new Intent(this, solcredpyme.class);
            intent.putExtra("DatosGloables", G);
            intent.putExtra("sProd", String.valueOf(oPago.nProd));
            intent.putExtra("nAmpliado", "1");
            intent.putExtra("vDoc", sDoc);
            intent.putExtra("sPrestamoParam",D.format(oPago.nPrestamo));
            intent.putExtra("sCuotasParam",D.format(oPago.nCuotasTotales));
            intent.putExtra("sPagoPromedio",D.format(oPago.nPagopromedio));
            startActivity(intent);

        }

        /*
        Intent intent = new Intent(this, SolicAmpliacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDoc", sDoc);

        startActivity(intent);
*/
        this.finish();
    }

    public void EjecutaAmpliacion(){

        final String Metodo = "Movil2_ValidaSIAplicaAmpliacion";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_ValidaSIAplicaAmpliacion";

        String url = G.GetURL();

        try{

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodage", oPago.nCodAge);
            request.addProperty("psCodCred", oPago.nCodCred);


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            if (obj1.getProperty(0).toString().compareTo("1")==0){

                //Cliente Aplica para Ampliacion
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage(obj1.getProperty(1).toString())
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                CargaPantallaAmpliacion();

                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                cierraPantalla();

                            }
                        })						//Do nothing on no
                        .show();

            } else{
                this.finish();
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void RegistraMotivoNOPago(View v){


        String sTipo;
        Spinner  spData = (Spinner)findViewById(R.id.spMotNOPago);
        sTipo=spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-12).trim();

        ProgressDialog pd = null;

        restService_Pagos = new RestService();
        CC_Pagos = new inNegocio();
        CC_Pagos.nSolicitud = 66;
        CC_Pagos.sToken = "";
        CC_Pagos.sCodUsu = G.GetUser();
        CC_Pagos.oMotivoNoPago=new clsMotivoNoPago();
        CC_Pagos.oMotivoNoPago.cUser=G.GetUser();
        CC_Pagos.oMotivoNoPago.nCodAge=oPago.nCodAge;
        CC_Pagos.oMotivoNoPago.nCodCred=oPago.nCodCred;
        CC_Pagos.oMotivoNoPago.nMotivo=Integer.valueOf(sTipo);
        CC_Pagos.oMotivoNoPago.nLatitud=Latitud;
        CC_Pagos.oMotivoNoPago.nLongitud=Longitud;
        CC_Pagos.oMotivoNoPago.sComentario=txtcomentario.getText().toString().trim();

        Call<outNegocio> Response = restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();
                if (oNegResp.nResultado==1 ){

                    Toast.makeText(getApplicationContext(),S,Toast.LENGTH_SHORT).show();

                    cierraPantalla();

                }else{
                    Toast.makeText(getApplicationContext(),S,Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException) {


                } else {

                }
            }
        });


        if(Integer.valueOf(sTipo)==99){
            Intent intent = new Intent(this, fotofirmacontrato.class);
            intent.putExtra("DatosGloables", G);
            intent.putExtra("sDNI", oPago.cDoc);

            startActivity(intent);

        }

    }

    public void ResultadoPagoOnline(int nResp, String sResp){

        if(nResp==1){

            ActualizaPagoLocal();

        }else{
            Toast.makeText(this,sResp,Toast.LENGTH_SHORT).show();
        }


    }

    public void RecuperaDataOnline(){

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=40;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.nCodAge=Integer.valueOf(G.sCodAge);
        CC_Pagos.nCodcred=inputnCodCred;


        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;
                int i,j;
                int N;
                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();
                Date dFechaHoy;
                dFechaHoy=new Date();

                ePago oPago;
                eCalendarioPago oCalen;


                N = oNegResp_Pagos.ListaPagosCredito.size();

                for (i = 0; i <= oNegResp_Pagos.ListaPagosCredito.size() - 1; i++) {

                    oPago = new ePago();
                    oPago.dFechaData = dFechaHoy;
                    oPago.bPagadoHoy = false;
                    if (oNegResp_Pagos.ListaPagosCredito.get(i).sAmpliacion.substring(0, 1).compareTo("S") == 0) {
                        oPago.nPorAmpliar = 1;
                    } else {
                        oPago.nPorAmpliar = 0;
                    }
                    oPago.nAmpliado = 0;
                    oPago.cCodUsuCob = oNegResp_Pagos.ListaPagosCredito.get(i).cCodUsuCob;
                    oPago.cDireccionDom = oNegResp_Pagos.ListaPagosCredito.get(i).cDireccionDom;
                    oPago.cDirecNeg = oNegResp_Pagos.ListaPagosCredito.get(i).cDirecNeg;
                    oPago.cDoc = oNegResp_Pagos.ListaPagosCredito.get(i).cDoc;
                    oPago.cMovil = oNegResp_Pagos.ListaPagosCredito.get(i).cMovil;
                    oPago.cMovil2 = oNegResp_Pagos.ListaPagosCredito.get(i).cMovil2;
                    oPago.cNomcliente = oNegResp_Pagos.ListaPagosCredito.get(i).cNomcliente;
                    oPago.cRazonSocial = oNegResp_Pagos.ListaPagosCredito.get(i).cRazonSocial;
                    oPago.cReferencia = oNegResp_Pagos.ListaPagosCredito.get(i).cReferencia;
                    oPago.cZonaNegocio = oNegResp_Pagos.ListaPagosCredito.get(i).cZonaNegocio;
                    oPago.cZonaPersona = oNegResp_Pagos.ListaPagosCredito.get(i).cZonaPersona;
                    oPago.dFechaVenc = oNegResp_Pagos.ListaPagosCredito.get(i).dFechaVenc;
                    oPago.nCodAge = oNegResp_Pagos.ListaPagosCredito.get(i).nCodAge;
                    oPago.nCodCred = oNegResp_Pagos.ListaPagosCredito.get(i).nCodCred;
                    oPago.nDeudaAtrasada = oNegResp_Pagos.ListaPagosCredito.get(i).nDeudaAtrasada;
                    oPago.nDiasAtraso = oNegResp_Pagos.ListaPagosCredito.get(i).nDiasAtraso;
                    oPago.nLatitud = oNegResp_Pagos.ListaPagosCredito.get(i).nLatitud;
                    oPago.nLongitud = oNegResp_Pagos.ListaPagosCredito.get(i).nLongitud;
                    oPago.nMonto = oNegResp_Pagos.ListaPagosCredito.get(i).nMonto;
                    oPago.nMontoCancelaCredito = oNegResp_Pagos.ListaPagosCredito.get(i).nMontoCancelaCredito;
                    oPago.nMontoCancelaCuota = oNegResp_Pagos.ListaPagosCredito.get(i).nMontoCancelaCuota;
                    oPago.nNroProxCuota = oNegResp_Pagos.ListaPagosCredito.get(i).nNroProxCuota;
                    oPago.nPagoMinio = oNegResp_Pagos.ListaPagosCredito.get(i).nPagoMinio;
                    oPago.nPrestamo = oNegResp_Pagos.ListaPagosCredito.get(i).nPrestamo;
                    oPago.sAmpliacion = oNegResp_Pagos.ListaPagosCredito.get(i).sAmpliacion;
                    oPago.UltFecCob = oNegResp_Pagos.ListaPagosCredito.get(i).UltFecCob;
                    oPago.nCuotasTotales = oNegResp_Pagos.ListaPagosCredito.get(i).nCuotasTotales;
                    oPago.nCuotasPagadas = oNegResp_Pagos.ListaPagosCredito.get(i).nCuotasPagadas;
                    oPago.nCuotasPendientes = oNegResp_Pagos.ListaPagosCredito.get(i).nCuotasPendientes;
                    oPago.nProd = oNegResp_Pagos.ListaPagosCredito.get(i).nProd;
                    oPago.nCiclos = oNegResp_Pagos.ListaPagosCredito.get(i).nCiclos;
                    oPago.cCategoria = oNegResp_Pagos.ListaPagosCredito.get(i).cCategoria;
                    oPago.nOrdenRuta = oNegResp_Pagos.ListaPagosCredito.get(i).nOrdenRuta;
                    oPago.nPagopromedio = oNegResp_Pagos.ListaPagosCredito.get(i).nPagopromedio;
                    oPago.bPagadoHoy = oNegResp_Pagos.ListaPagosCredito.get(i).bPagadoHoy;
                    oPago.nIDGrupo = oNegResp_Pagos.ListaPagosCredito.get(i).nIDGrupo;

                    appDatabase.GetPagoDAO().update(oPago);

                    for (j = 0; j <= oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().size() - 1; j++) {
                        oCalen = new eCalendarioPago();
                        oCalen.nCapital = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nCapital;
                        oCalen.nCapPag = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nCapPag;
                        oCalen.nCodAge = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nCodAge;
                        oCalen.nCodCred = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nCodCred;
                        oCalen.nEstado = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nEstado;
                        oCalen.nIgv = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nIgv;
                        oCalen.nIgvPag = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nIgvPag;
                        oCalen.nInteres = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nInteres;
                        oCalen.nIntPag = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nIntPag;
                        oCalen.nNroCuota = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nNroCuota;
                        oCalen.dFechaVenc = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).dFechaVenc;

                        appDatabase.GetCalendarioPagoDAO().update(oCalen);

                    }
                }

                CargaDataDeBD();
                CargaData();
                LanzaMensajeCreditoParelaleo(sDoc);
                if (PagoCredito.this.pd != null) {
                    PagoCredito.this.pd.dismiss();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                CargaDataDeBD();
                CargaData();

                if (t instanceof IOException){

                    Toast.makeText(PagoCredito.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(PagoCredito.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }

                if (PagoCredito.this.pd != null) {
                    PagoCredito.this.pd.dismiss();
                }

            }
        });


    }

    public void PagarOnline(){

        Button cmdPagar= (Button)findViewById(R.id.CmdPagar);
        cmdPagar.setEnabled(false);

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);


        dTransacPago T;
        T= new dTransacPago();
        long nID;
        Double nMontoPago;
        EditText TxtPago = (EditText)findViewById(R.id.TxtPago);
        nMontoPago=Double.valueOf(TxtPago.getText().toString().trim());

        nID=-1;
        T.nId=nID;
        T.cUser=G.sUser;
        T.psMetLiquid="GMIC";
        T.sCodAge=String.valueOf(oPago.nCodAge).trim();
        T.sCodCred=String.valueOf(oPago.nCodCred).trim();
        T.sLat=String.valueOf(Latitud).trim();
        T.sLong=String.valueOf(Longitud).trim();
        T.sMontoPago=String.valueOf(nMontoPago).trim();

        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=24;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.TranPago=T;

        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
        appDatabase.GetKardexpagoDAO().UpdatePago(Integer.valueOf(T.sCodCred), T.nId, 1, "",0);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                ResultadoPagoOnline(oNegResp_Pagos.nResultado,oNegResp_Pagos.sRespuesta);

                if (PagoCredito.this.pd != null) {
                    PagoCredito.this.pd.dismiss();
                }
                Toast.makeText(PagoCredito.this,oNegResp_Pagos.sRespuesta,Toast.LENGTH_SHORT).show();


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                SIPagar();


                if (t instanceof IOException){

                    Toast.makeText(PagoCredito.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(PagoCredito.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }

                if (PagoCredito.this.pd != null) {
                    PagoCredito.this.pd.dismiss();
                }

            }
        });


    }
    public void ActualizaPagoLocal(){

        Double nMontoPago, nCapital, nInteres, nIgv;
        Double nMontoConceptoPendiente;
        Double nMontoIgvPendiente;
        int nCancelado;
        int nNroProxCuota;
        Date dFechaVenc;
        Double nDeudaAtrasada;
        Double nMontoCancelaCredito;

        //hay que hacer la prelacion basica para micro la de consumo hay que hacerlo en otra bandeja
        EditText TxtPago = (EditText)findViewById(R.id.TxtPago);
        nMontoPago=Double.valueOf(TxtPago.getText().toString().trim());

        nCancelado=0;

        if (nMontoPago>=oPago.nMontoCancelaCredito){
            nCancelado=1;
            oPago.cNomcliente="(CANCELADO)-"+ oPago.cNomcliente;
        }

        eKardexpago K;
        K=new eKardexpago();

        K.cUser=G.sUser;
        K.dFecha=new Date();
        K.nCodAge=oPago.nCodAge;
        K.nCodCred=oPago.nCodCred;
        K.nCodMotivoNoPago=0;
        K.nLatitud=Latitud;
        K.nLongitud=Longitud;
        K.nMonto=nMontoPago;
        K.nTipoOper=1;
        K.nEnviado=0;
        K.cCliente=oPago.cNomcliente;

        eCalendarioPago eCal;

        int i;
        nCapital=0.0;
        nInteres=0.0;
        nIgv=0.0;

        appDatabase = AppDatabas.getIntance(this);

        for (i=0;i<=oPago.getCalendario().size()-1;i++){

            appDatabase = AppDatabas.getIntance(this);

            if(oPago.getCalendario().get(i).nEstado==0 && nMontoPago>0){

                //****************************************************
                //Prelacion Al Interes
                //****************************************************
                nMontoConceptoPendiente = oPago.getCalendario().get(i).nInteres-oPago.getCalendario().get(i).nIntPag;
                nMontoIgvPendiente=nMontoConceptoPendiente*G.Igv;

                if (nMontoPago>=(nMontoConceptoPendiente+nMontoIgvPendiente)){
                    //si Cubre lo pendiente
                    oPago.getCalendario().get(i).nIntPag=oPago.getCalendario().get(i).nInteres;
                    oPago.getCalendario().get(i).nIgvPag=oPago.getCalendario().get(i).nIgv;
                    nMontoPago=nMontoPago-(nMontoConceptoPendiente+nMontoIgvPendiente);

                    nInteres=nInteres+nMontoConceptoPendiente;
                    nIgv=nIgv+nMontoIgvPendiente;
                }else{
                    //si No Cubre lo pendiente
                    nMontoConceptoPendiente=nMontoPago/(1+G.Igv);
                    nMontoIgvPendiente=nMontoConceptoPendiente*G.Igv;
                    oPago.getCalendario().get(i).nIntPag=oPago.getCalendario().get(i).nIntPag+nMontoConceptoPendiente;
                    oPago.getCalendario().get(i).nIgvPag=oPago.getCalendario().get(i).nIgvPag+nMontoIgvPendiente;
                    nMontoPago=0.0;

                    nInteres=nInteres+nMontoConceptoPendiente;
                    nIgv=nIgv+nMontoIgvPendiente;
                }


                //****************************************************
                //Prelacion Al Capital
                //****************************************************
                nMontoConceptoPendiente = oPago.getCalendario().get(i).nCapital-oPago.getCalendario().get(i).nCapPag;

                if (nMontoPago>=nMontoConceptoPendiente){
                    //si Cubre lo pendiente
                    oPago.getCalendario().get(i).nCapPag=oPago.getCalendario().get(i).nCapital;
                    nMontoPago=nMontoPago-nMontoConceptoPendiente;

                    nCapital=nCapital+nMontoConceptoPendiente;
                }else{
                    //si No Cubre lo pendiente
                    nMontoConceptoPendiente=nMontoPago;
                    oPago.getCalendario().get(i).nCapPag=oPago.getCalendario().get(i).nCapPag+nMontoConceptoPendiente;
                    nMontoPago=0.0;

                    nCapital=nCapital+nMontoConceptoPendiente;
                }



                if ((oPago.getCalendario().get(i).nIntPag>=oPago.getCalendario().get(i).nInteres)&&(oPago.getCalendario().get(i).nCapPag>=oPago.getCalendario().get(i).nCapital)){
                    oPago.getCalendario().get(i).nEstado=1;
                }


                eCal=new eCalendarioPago();
                eCal.nNroCuota=oPago.getCalendario().get(i).nNroCuota;
                eCal.nInteres=oPago.getCalendario().get(i).nInteres;
                eCal.nIntPag=oPago.getCalendario().get(i).nIntPag;
                eCal.nIgv=oPago.getCalendario().get(i).nIgv;
                eCal.nIgvPag=oPago.getCalendario().get(i).nIgvPag;
                eCal.nCapital=oPago.getCalendario().get(i).nCapital;
                eCal.nCapPag=oPago.getCalendario().get(i).nCapPag;
                eCal.nEstado=oPago.getCalendario().get(i).nEstado;
                eCal.nCodCred=oPago.getCalendario().get(i).nCodCred;
                eCal.nCodAge=oPago.getCalendario().get(i).nCodAge;
                eCal.dFechaPago=new Date();
                eCal.dFechaVenc=oPago.getCalendario().get(i).dFechaVenc;

                appDatabase.GetCalendarioPagoDAO().update(eCal);



            }
        }

        K.nCapital=nCapital;
        K.nInteres=nInteres;
        K.nIgv=nIgv;
        K.nEnviado=1;
        K.nEnviCorrecto=1;
        K.cResultado="Pago en Linea";
        appDatabase.GetKardexpagoDAO().insert(K);


        nNroProxCuota=0;
        nDeudaAtrasada=0.0;
        nMontoCancelaCredito=0.0;
        Date dFechaHoy;
        dFechaHoy=new Date();
        dFechaVenc=new Date();

        for (i=0;i<=oPago.getCalendario().size()-1;i++){
            if(oPago.getCalendario().get(i).nEstado==0){
                if (nNroProxCuota==0){
                    nNroProxCuota=oPago.getCalendario().get(i).nNroCuota;
                    dFechaVenc=oPago.getCalendario().get(i).dFechaVenc;
                }
                if (dFechaHoy.after(oPago.getCalendario().get(i).dFechaVenc)){
                    nDeudaAtrasada=nDeudaAtrasada+oPago.getCalendario().get(i).nCapital-oPago.getCalendario().get(i).nCapPag+oPago.getCalendario().get(i).nInteres-oPago.getCalendario().get(i).nIntPag+oPago.getCalendario().get(i).nIgv-oPago.getCalendario().get(i).nIgvPag;
                }
                nMontoCancelaCredito=nMontoCancelaCredito+oPago.getCalendario().get(i).nCapital-oPago.getCalendario().get(i).nCapPag+oPago.getCalendario().get(i).nInteres-oPago.getCalendario().get(i).nIntPag+oPago.getCalendario().get(i).nIgv-oPago.getCalendario().get(i).nIgvPag;
            }
        }

        int nDiasAtraso;
        nDiasAtraso=(int)(dFechaHoy.getTime() - dFechaVenc.getTime())/86400000;

        oPago.nNroProxCuota=nNroProxCuota;
        oPago.dFechaVenc=dFechaVenc;
        oPago.UltFecCob=dFechaHoy;
        oPago.bPagadoHoy=true;
        oPago.nDeudaAtrasada=nDeudaAtrasada;
        oPago.nDiasAtraso=nDiasAtraso;
        oPago.nMontoCancelaCredito=nMontoCancelaCredito;

        if (nCancelado==1){
            oPago.nMontoCancelaCredito=0.0;
        }
        appDatabase.GetPagoDAO().updatepago(oPago.cNomcliente, oPago.nCodCred,oPago.nNroProxCuota,oPago.dFechaVenc.getTime(),oPago.UltFecCob.getTime(),oPago.nDeudaAtrasada,oPago.nDiasAtraso,oPago.nMontoCancelaCredito,true);

        Toast.makeText(this,"Pago Realizado con Exito",Toast.LENGTH_SHORT).show();


        if (oPago.sAmpliacion.trim().substring(0,1).compareTo("S")==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder
                    .setTitle("Atencion!!!")
                    .setMessage("Cliente Aplica para una Ampliacion, Ofrescale un Nuevo Prestamo!!!, Cliente Desea un Nuevo Prestamo?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            //Yes button clicked, do something

                            CargaPantallaAmpliacion();

                        }
                    })
                    .setNegativeButton("No",new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            //Yes button clicked, do something
                            CerrarVentana();
                        }
                    })
                    .show();

        }else{
            this.finish();
        }

    }

    public void SIPagar(){

        Double nMontoPago, nCapital, nInteres, nIgv;
        Double nMontoConceptoPendiente;
        Double nMontoIgvPendiente;
        int nCancelado;
        int nNroProxCuota;
        Date dFechaVenc;
        Double nDeudaAtrasada;
        Double nMontoCancelaCredito;
        int nNumPagosHoy;

        //hay que hacer la prelacion basica para micro la de consumo hay que hacerlo en otra bandeja
        EditText TxtPago = (EditText)findViewById(R.id.TxtPago);
        nMontoPago=Double.valueOf(TxtPago.getText().toString().trim());

        nCancelado=0;

        appDatabase = AppDatabas.getIntance(this);

        if (nMontoPago>=oPago.nMontoCancelaCredito){
            nCancelado=1;
            oPago.cNomcliente="(CANCELADO)-"+ oPago.cNomcliente;
        }


        eKardexpago K;
        K=new eKardexpago();

        K.cUser=G.sUser;
        K.dFecha=new Date();
        K.nCodAge=oPago.nCodAge;
        K.nCodCred=oPago.nCodCred;
        K.nCodMotivoNoPago=0;
        K.nLatitud=Latitud;
        K.nLongitud=Longitud;
        K.nMonto=nMontoPago;
        K.nTipoOper=1;
        K.nEnviado=0;
        K.cCliente=oPago.cNomcliente;

        eCalendarioPago eCal;

        int i;
        nCapital=0.0;
        nInteres=0.0;
        nIgv=0.0;


        for (i=0;i<=oPago.getCalendario().size()-1;i++){

            appDatabase = AppDatabas.getIntance(this);

            if(oPago.getCalendario().get(i).nEstado==0 && nMontoPago>0){

                //****************************************************
                //Prelacion Al Interes
                //****************************************************
                nMontoConceptoPendiente = oPago.getCalendario().get(i).nInteres-oPago.getCalendario().get(i).nIntPag;
                nMontoIgvPendiente=nMontoConceptoPendiente*G.Igv;

                if (nMontoPago>=(nMontoConceptoPendiente+nMontoIgvPendiente)){
                    //si Cubre lo pendiente
                    oPago.getCalendario().get(i).nIntPag=oPago.getCalendario().get(i).nInteres;
                    oPago.getCalendario().get(i).nIgvPag=oPago.getCalendario().get(i).nIgv;
                    nMontoPago=nMontoPago-(nMontoConceptoPendiente+nMontoIgvPendiente);

                    nInteres=nInteres+nMontoConceptoPendiente;
                    nIgv=nIgv+nMontoIgvPendiente;
                }else{
                    //si No Cubre lo pendiente
                    nMontoConceptoPendiente=nMontoPago/(1+G.Igv);
                    nMontoIgvPendiente=nMontoConceptoPendiente*G.Igv;
                    oPago.getCalendario().get(i).nIntPag=oPago.getCalendario().get(i).nIntPag+nMontoConceptoPendiente;
                    oPago.getCalendario().get(i).nIgvPag=oPago.getCalendario().get(i).nIgvPag+nMontoIgvPendiente;
                    nMontoPago=0.0;

                    nInteres=nInteres+nMontoConceptoPendiente;
                    nIgv=nIgv+nMontoIgvPendiente;
                }


                //****************************************************
                //Prelacion Al Capital
                //****************************************************
                nMontoConceptoPendiente = oPago.getCalendario().get(i).nCapital-oPago.getCalendario().get(i).nCapPag;

                if (nMontoPago>=nMontoConceptoPendiente){
                    //si Cubre lo pendiente
                    oPago.getCalendario().get(i).nCapPag=oPago.getCalendario().get(i).nCapital;
                    nMontoPago=nMontoPago-nMontoConceptoPendiente;

                    nCapital=nCapital+nMontoConceptoPendiente;
                }else{
                    //si No Cubre lo pendiente
                    nMontoConceptoPendiente=nMontoPago;
                    oPago.getCalendario().get(i).nCapPag=oPago.getCalendario().get(i).nCapPag+nMontoConceptoPendiente;
                    nMontoPago=0.0;

                    nCapital=nCapital+nMontoConceptoPendiente;
                }



                if ((oPago.getCalendario().get(i).nIntPag>=oPago.getCalendario().get(i).nInteres)&&(oPago.getCalendario().get(i).nCapPag>=oPago.getCalendario().get(i).nCapital)){
                    oPago.getCalendario().get(i).nEstado=1;
                }


                eCal=new eCalendarioPago();
                eCal.nNroCuota=oPago.getCalendario().get(i).nNroCuota;
                eCal.nInteres=oPago.getCalendario().get(i).nInteres;
                eCal.nIntPag=oPago.getCalendario().get(i).nIntPag;
                eCal.nIgv=oPago.getCalendario().get(i).nIgv;
                eCal.nIgvPag=oPago.getCalendario().get(i).nIgvPag;
                eCal.nCapital=oPago.getCalendario().get(i).nCapital;
                eCal.nCapPag=oPago.getCalendario().get(i).nCapPag;
                eCal.nEstado=oPago.getCalendario().get(i).nEstado;
                eCal.nCodCred=oPago.getCalendario().get(i).nCodCred;
                eCal.nCodAge=oPago.getCalendario().get(i).nCodAge;
                eCal.dFechaPago=new Date();
                eCal.dFechaVenc=oPago.getCalendario().get(i).dFechaVenc;

                appDatabase.GetCalendarioPagoDAO().update(eCal);



        }
        }

        K.nCapital=nCapital;
        K.nInteres=nInteres;
        K.nIgv=nIgv;

        appDatabase.GetKardexpagoDAO().insert(K);


        nNroProxCuota=0;
        nDeudaAtrasada=0.0;
        nMontoCancelaCredito=0.0;
        Date dFechaHoy;
        dFechaHoy=new Date();
        dFechaVenc=new Date();

        for (i=0;i<=oPago.getCalendario().size()-1;i++){
            if(oPago.getCalendario().get(i).nEstado==0){
                if (nNroProxCuota==0){
                    nNroProxCuota=oPago.getCalendario().get(i).nNroCuota;
                    dFechaVenc=oPago.getCalendario().get(i).dFechaVenc;
                }
                if (dFechaHoy.after(oPago.getCalendario().get(i).dFechaVenc)){
                    nDeudaAtrasada=nDeudaAtrasada+oPago.getCalendario().get(i).nCapital-oPago.getCalendario().get(i).nCapPag+oPago.getCalendario().get(i).nInteres-oPago.getCalendario().get(i).nIntPag+oPago.getCalendario().get(i).nIgv-oPago.getCalendario().get(i).nIgvPag;
                }
                nMontoCancelaCredito=nMontoCancelaCredito+oPago.getCalendario().get(i).nCapital-oPago.getCalendario().get(i).nCapPag+oPago.getCalendario().get(i).nInteres-oPago.getCalendario().get(i).nIntPag+oPago.getCalendario().get(i).nIgv-oPago.getCalendario().get(i).nIgvPag;
            }
        }

        int nDiasAtraso;
        nDiasAtraso=(int)(dFechaHoy.getTime() - dFechaVenc.getTime())/86400000;

        oPago.nNroProxCuota=nNroProxCuota;
        oPago.dFechaVenc=dFechaVenc;
        oPago.UltFecCob=dFechaHoy;
        oPago.bPagadoHoy=true;
        oPago.nDeudaAtrasada=nDeudaAtrasada;
        oPago.nDiasAtraso=nDiasAtraso;
        oPago.nMontoCancelaCredito=nMontoCancelaCredito;

        if (nCancelado==1){
            oPago.nMontoCancelaCredito=0.0;
        }
        appDatabase.GetPagoDAO().updatepago(oPago.cNomcliente,oPago.nCodCred,oPago.nNroProxCuota,oPago.dFechaVenc.getTime(),oPago.UltFecCob.getTime(),oPago.nDeudaAtrasada,oPago.nDiasAtraso,oPago.nMontoCancelaCredito,true);

        Toast.makeText(this,"Pago Realizado con Exito",Toast.LENGTH_SHORT).show();


        if (oPago.sAmpliacion.trim().substring(0,1).compareTo("S")==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder
                    .setTitle("Atencion!!!")
                    .setMessage("Cliente Aplica para una Ampliacion, Ofrescale un Nuevo Prestamo!!!, Cliente Desea un Nuevo Prestamo?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            //Yes button clicked, do something

                            CargaPantallaAmpliacion();

                        }
                    })
                    .setNegativeButton("No",new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            //Yes button clicked, do something
                            CerrarVentana();
                        }
                    })
                    .show();

        }else{
            this.finish();
        }

    }

    public void Pagar(View view){

        try {

            //ValidaExcesoDinero();

            if (ValidaDatos()==false){

                return;
            }

            if (NumeroPagos()>=99){

                //Put up the Yes/No message box
            /*
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Ya se ha hecho un pago el dia de hoy, Desea hacer otro Pago?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                SIPagar();

                            }
                        })
                        .setNegativeButton("No", null)						//Do nothing on no
                        .show();
                */
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Ya se ha hecho un pago el dia de hoy, Debe Pedir Autorizacion para Hacer un nuevo Pago")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                //SIPagar();
                                finish();
                                return;

                            }
                        })
                        .show();


            } else{

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Se va a Realizar el Pago, Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                if(nIDGrupo>0){

                                    List<ePago> ListaPagosCredito = null;
                                    appDatabase = AppDatabas.getIntance(PagoCredito.this);
                                    ListaPagosCredito=appDatabase.GetPagoDAO().ListaPagosDeCredito(oPago.nCodCred);
                                    ListaPagosCredito.get(0).nMontoCancelaCuota=Double.parseDouble(TxtPago.getText().toString());

                                    appDatabase.GetPagoDAO().update(ListaPagosCredito.get(0));

                                    CerrarVentana();
                                }else {
                                    PagarOnline();
                                }

                            }
                        })
                        .setNegativeButton("No", null)						//Do nothing on no
                        .show();


            }


        } catch (Exception e) {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();


        }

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
