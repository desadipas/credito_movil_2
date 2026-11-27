package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class RegAprobacionAmpl extends AppCompatActivity {
    public ClaseGlobal G;
    public String sDNI;
    public String sData;
    public String sPrestamo;
    public String sPlazo;
    public String psTarifario;
    public String sProd;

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


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reg_aprobacion_ampl);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDNI=intent.getStringExtra("sDNI");

        sPrestamo=intent.getStringExtra("Prestamo");
        sPlazo=intent.getStringExtra("Plazo");

        if (!isNumeric(sPrestamo)){

            sPrestamo="0";
        }

        if (!isNumeric(sPlazo)){

            sPlazo="0";
        }

        ValidaUsuario("4");




        EditText TxtMontoPres = (EditText) findViewById(R.id.txtprestamo);
        TxtMontoPres.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before,
                                      int count) {
                TextView LblMontoCuota = (TextView) findViewById(R.id.txtMontoCuota);
                LblMontoCuota.setText("0.00");

                TextView txtNetoDesemb = (TextView) findViewById(R.id.txtNetoDesemb);
                txtNetoDesemb.setText("0.00");
            }

            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {

            }

            public void afterTextChanged(Editable s) {

            }
        });



        EditText TxtNumCuotas = (EditText) findViewById(R.id.txtcuotas);
        TxtNumCuotas.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before,
                                      int count) {
                TextView LblMontoCuota = (TextView) findViewById(R.id.txtMontoCuota);
                LblMontoCuota.setText("0.00");
            }

            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {

            }

            public void afterTextChanged(Editable s) {

            }
        });

        CargaDatos();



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

        TextView txtprestamo = (TextView)findViewById(R.id.txtprestamo);


        if (!isNumeric(txtprestamo.getText().toString().trim())){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo Incorrecto")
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

            txtprestamo.requestFocus();
            return  false;
        }

        TextView txtcuotas = (TextView)findViewById(R.id.txtcuotas);


        if (!isNumeric(txtcuotas.getText().toString().trim())){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas Incorrecto")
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

            txtprestamo.requestFocus();
            return  false;
        }



        TextView txtMontoCuota = (TextView)findViewById(R.id.txtMontoCuota);

        if (!isNumeric(txtMontoCuota.getText().toString().trim())){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Cuota Incorrecto")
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

            txtprestamo.requestFocus();
            return  false;
        }

        //VALIDA EN SERVIDOR
        final String Metodo = "Movil2_ValidaClienteRegAmpl";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_ValidaClienteRegAmpl";

        String url = G.GetURL();


        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", sDNI);
            request.addProperty("psPrestamo", txtprestamo.getText().toString().trim());
            request.addProperty("psCuotas", txtcuotas.getText().toString().trim());
            request.addProperty("psMontoCuota", txtMontoCuota.getText().toString().trim());


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy );


            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url,25000);

            // Llamada
            transporte.call(accionSoap, sobre);

            // Resultado
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            String sData = obj1.getProperty(0).toString();

            if (sData.substring(0,2).compareTo("01")!=0){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage(sData)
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

                return  false;
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        return  true;
    }

    public void CargaDatos(){

        final String Metodo = "Movil2_RecuperaDatosRegAmpl_2";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RecuperaDatosRegAmpl_2";

        String url = G.GetURL();


        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", sDNI);


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy );


            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url,25000);

            // Llamada
            transporte.call(accionSoap, sobre);

            // Resultado
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            String sData = obj1.getProperty(0).toString();


            TextView txtDNI = (TextView)findViewById(R.id.txtDNINomApe);
            txtDNI.setText(sDNI);

            TextView txtNomApe = (TextView)findViewById(R.id.txtNomApe);
            txtNomApe.setText(ObtenerCampo(1,sData));

            TextView txtasesor = (TextView)findViewById(R.id.txtasesor);
            txtasesor.setText(ObtenerCampo(2,sData));

            TextView txtcomentario = (TextView)findViewById(R.id.txtcomentario);
            txtcomentario.setText(ObtenerCampo(3,sData));

            TextView txtusuverif = (TextView)findViewById(R.id.txtusuverif);
            txtusuverif.setText(ObtenerCampo(4,sData));

            TextView txtfecverif = (TextView)findViewById(R.id.txtfecverif);
            txtfecverif.setText(ObtenerCampo(5,sData));

            TextView txtdiasatraso = (TextView)findViewById(R.id.txtdiasatraso);
            txtdiasatraso.setText(ObtenerCampo(6,sData));

            TextView txtpresmax = (TextView)findViewById(R.id.txtpresmax);
            txtpresmax.setText(ObtenerCampo(7,sData));

            TextView txtCuotasMax = (TextView)findViewById(R.id.txtCuotasMax);
            txtCuotasMax.setText(ObtenerCampo(8,sData));

            TextView txttasa = (TextView)findViewById(R.id.txttasa);
            txttasa.setText(ObtenerCampo(9,sData));

            TextView txtDeudaActual = (TextView)findViewById(R.id.txtDeudaActual);
            txtDeudaActual.setText(ObtenerCampo(10,sData));

            TextView txtMontoPagoProm = (TextView)findViewById(R.id.txtMontoPagoProm);
            txtMontoPagoProm.setText(ObtenerCampo(11,sData));


            TextView txtRefer = (TextView)findViewById(R.id.txtrefvecino1);
            txtRefer.setText(ObtenerCampo(12,sData));

            txtRefer = (TextView)findViewById(R.id.txtrefvecino2);
            txtRefer.setText(ObtenerCampo(13,sData));

            txtRefer = (TextView)findViewById(R.id.txtrefvecino3);
            txtRefer.setText(ObtenerCampo(14,sData));

           psTarifario=ObtenerCampo(15,sData);

            txtcomentario = (TextView)findViewById(R.id.txtRespCall);
            txtcomentario.setText(ObtenerCampo(17,sData));

            sProd=ObtenerCampo(18,sData);

            EditText txtprestamo = (EditText)findViewById(R.id.txtprestamo);
            txtprestamo.setText(sPrestamo);

            EditText txtcuotas = (EditText)findViewById(R.id.txtcuotas);
            txtcuotas.setText(sPlazo);


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void RecuperaCuotaSimulada(View view){



        final String Metodo = "MontoCuotaAmpliacion";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/MontoCuotaAmpliacion";

        String url = G.GetURL();

        try {
            String sPrestamo;

            SoapObject request = new SoapObject(namespace, Metodo);
            EditText txtData = (EditText) findViewById(R.id.txtprestamo);
            sPrestamo=txtData.getText().toString();
            if (isNumeric(sPrestamo)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Prestamo Incorrecto")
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
                txtData.requestFocus();
                return;
            }

            request.addProperty("pnPrestamo",sPrestamo ); // Paso parametros al WS

            String sCuotas;
            txtData = (EditText) findViewById(R.id.txtcuotas);
            sCuotas=txtData.getText().toString();
            if (isNumeric(sCuotas)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Cuotas Incorrecto")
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
                txtData.requestFocus();
                return;
            }
            request.addProperty("pnCuotas", sCuotas); // Paso parametros al WS

            String sTasa;
            TextView txttasa = (TextView) findViewById(R.id.txttasa);
            sTasa=txttasa.getText().toString().trim();

            request.addProperty("pnTasa", sTasa); // Paso parametros al WS
            request.addProperty("pnTipoPlazo", "1"); // Paso parametros al WS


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


            //CARGA DATA

            //sCodEval=obj1.getProperty(0).toString();
            TextView lblData2= (TextView) findViewById(R.id.txtMontoCuota);
            lblData2.setText(obj1.getProperty(0).toString());

            TextView txtDeudaActual = (TextView) findViewById(R.id.txtDeudaActual);
            EditText txtprestamo = (EditText) findViewById(R.id.txtprestamo);


            double nNetoPrestamo = Double.parseDouble(txtprestamo.getText().toString())-Double.parseDouble(txtDeudaActual.getText().toString());


            TextView txtNetoDesemb = (TextView) findViewById(R.id.txtNetoDesemb);
            txtNetoDesemb.setText(String.valueOf(nNetoPrestamo));

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void RecuperaCuotaSimulada2(View view){

        final String Metodo = "MontoCuotaPorProd";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/MontoCuotaPorProd";

        String url = G.GetURL();

        try {
            String sPrestamo;

            SoapObject request = new SoapObject(namespace, Metodo);
            EditText txtData = (EditText) findViewById(R.id.txtprestamo);
            sPrestamo=txtData.getText().toString();
            if (isNumeric(sPrestamo)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Prestamo Incorrecto")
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
                txtData.requestFocus();
                return;
            }

            request.addProperty("pnPrestamo",sPrestamo ); // Paso parametros al WS

            String sCuotas;
            txtData = (EditText) findViewById(R.id.txtcuotas);
            sCuotas=txtData.getText().toString();
            if (isNumeric(sCuotas)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Cuotas Incorrecto")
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
                txtData.requestFocus();
                return;
            }
            request.addProperty("pnCuotas", sCuotas); // Paso parametros al WS

            String sTasa;
            TextView txttasa = (TextView) findViewById(R.id.txttasa);
            sTasa=txttasa.getText().toString().trim();

            request.addProperty("pnTasa", sTasa); // Paso parametros al WS
            request.addProperty("pnTipoPlazo", "1"); // Paso parametros al WS
            request.addProperty("psTipoTarifario", psTarifario); // Paso parametros al WS
            request.addProperty("psProd", sProd); // Paso parametros al WS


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


            //CARGA DATA

            //sCodEval=obj1.getProperty(0).toString();
            TextView lblData2= (TextView) findViewById(R.id.txtMontoCuota);
            lblData2.setText(obj1.getProperty(0).toString());

            TextView txtDeudaActual = (TextView) findViewById(R.id.txtDeudaActual);
            EditText txtprestamo = (EditText) findViewById(R.id.txtprestamo);


            double nNetoPrestamo = Double.parseDouble(txtprestamo.getText().toString())-Double.parseDouble(txtDeudaActual.getText().toString());


            TextView txtNetoDesemb = (TextView) findViewById(R.id.txtNetoDesemb);
            txtNetoDesemb.setText(String.valueOf(nNetoPrestamo));

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void EjecutaAmpliacion(){

        final String Metodo = "Movil2_RegistraAprobacionAmpliacion";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RegistraAprobacionAmpliacion";

        String url = G.GetURL();


        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", sDNI);

            EditText txtprestamo = (EditText)findViewById(R.id.txtprestamo);
            request.addProperty("psPrestamo", txtprestamo.getText().toString().trim());

            EditText txtcuotas = (EditText)findViewById(R.id.txtcuotas);
            request.addProperty("psCuotas", txtcuotas.getText().toString().trim());

            TextView txtMontoCuota = (TextView)findViewById(R.id.txtMontoCuota);
            request.addProperty("psMontoCuota", txtMontoCuota.getText().toString().trim());

            request.addProperty("psCodUsu", G.GetUser());

            TextView txttasa = (TextView)findViewById(R.id.txttasa);
            request.addProperty("psTasa", txttasa.getText().toString().trim());


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy );


            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url,25000);

            // Llamada
            transporte.call(accionSoap, sobre);

            // Resultado
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            String sData = obj1.getProperty(0).toString();

            if (sData.substring(1,2).compareTo("01")!=0){

                Toast toast2 = Toast.makeText(getApplicationContext(), "Registro se Realizó con Exito", Toast.LENGTH_LONG);
                toast2.show();

                this.finish();

            }else{

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage(sData)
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
            }



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void RegistraAmliacion(View v){

        if (!ValidaDatos()){

            return;

        }

        TextView txtMontoPagoProm = (TextView) findViewById(R.id.txtMontoPagoProm);
        double nMontoPagoProm = Double.parseDouble(txtMontoPagoProm.getText().toString());

        TextView txtMontoCuota = (TextView) findViewById(R.id.txtMontoCuota);
        double nMontoCuota = Double.parseDouble(txtMontoCuota.getText().toString());

        if (nMontoCuota>nMontoPagoProm){

            //Put up the Yes/No message box
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder
                    .setTitle("Atencion!!!")
                    .setMessage("El Monto de Pago Promedio del Cliente es Menor a la Nueva Cuota que se le va a Dar, Desea continuar con la Ampliacion?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            //Yes button clicked, do something

                            EjecutaAmpliacion();

                        }
                    })
                    .setNegativeButton("No", null)						//Do nothing on no
                    .show();


        } else{

            EjecutaAmpliacion();
        }




    }

    public void LLamaVerFoto(View v){
        Intent intent = new Intent(this, verfotoverificacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("DNI", sDNI);

        startActivity(intent);

    }


}
