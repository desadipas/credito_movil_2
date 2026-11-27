package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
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

public class SolicAmpliacion extends AppCompatActivity {
    public ClaseGlobal G;
    public String sTasa;
    public String sPrestamo;
    public String sCuotas;
    public String vDoc;
    public String sDoc;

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
        setContentView(R.layout.activity_solic_ampliacion);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDoc=(String)getIntent().getStringExtra("sDoc");

        EditText txtData = (EditText) findViewById(R.id.TxtDoc);

        if (sDoc.trim().length()>0){
            txtData.setText(sDoc.trim());
        }
        else{
            txtData.setText("");
        }

        ValidaUsuario("0");


        if (G.sRol.trim().compareTo("2")!=0 && G.sRol.trim().compareTo("1")!=0){
            Toast.makeText(getApplicationContext(), "Solo Asesores y Promotores pueden acceder a esta opcion", Toast.LENGTH_LONG).show();
            this.finish();
        }

        HabilitaPantalla(false);

    }

    public void HabilitaPantalla(Boolean pHab){

        EditText txtData = (EditText) findViewById(R.id.TxtDoc);
        txtData.setEnabled(!pHab);

        Button Boton= (Button) findViewById(R.id.CmdBuscarCli);
        Boton.setEnabled(!pHab);

        Boton= (Button) findViewById(R.id.CmdNuevaBusqueda);
        Boton.setEnabled(pHab);

        txtData = (EditText) findViewById(R.id.TxtMontoPres);
        txtData.setEnabled(pHab);

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        txtData.setEnabled(pHab);

        Boton= (Button) findViewById(R.id.cmdcalcular);
        Boton.setEnabled(pHab);

        Boton= (Button) findViewById(R.id.CmdSolicitud);
        Boton.setEnabled(pHab);

    }

    public void LimpiaPantalla(){
        EditText txtData = (EditText) findViewById(R.id.TxtDoc);
        txtData.setText("");

        TextView lblData = (TextView) findViewById(R.id.LblCliente);
        lblData .setText("");

        lblData = (TextView) findViewById(R.id.LblMontoMax);
        lblData .setText("0.00");

        lblData = (TextView) findViewById(R.id.lblPlazoMax);
        lblData .setText("0");

        txtData = (EditText) findViewById(R.id.TxtMontoPres);
        txtData.setText("");

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        txtData.setText("");

        lblData = (TextView) findViewById(R.id.LblMontoCuota);
        lblData .setText("0.00");


    }

    public void NuevaBusqueda(View view){

        HabilitaPantalla(false);
        LimpiaPantalla();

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

    public void RecuperaCuotaSimulada(View view){


        final String Metodo = "MontoCuota_2";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/MontoCuota_2";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);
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

            txtData = (EditText) findViewById(R.id.TxtNumCuotas);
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

            request.addProperty("pnTasa", sTasa); // Paso parametros al WS
            request.addProperty("pnTipoPlazo", "1"); // Paso parametros al WS
            request.addProperty("psTipoTarifario", G.GetTarifario()); // Paso parametros al WS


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
            TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
            lblData2.setText(obj1.getProperty(0).toString());


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public Boolean ValidaDatos(){

        EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);

        if (txtData.getText().toString().trim().compareTo(sPrestamo.trim())!=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo a Cambiado, Tiene que Volver a Calcular la Cuota")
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

            Button Boton=(Button) findViewById(R.id.cmdcalcular);

            Boton.requestFocus();
            return false;

        }

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        if (txtData.getText().toString().trim().compareTo(sCuotas.trim())!=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas a Cambiado, Tiene que Volver a Calcular la Cuota")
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

            Button Boton=(Button) findViewById(R.id.cmdcalcular);

            Boton.requestFocus();
            return false;

        }


        //Si existe documento
        txtData = (EditText) findViewById(R.id.TxtDoc);
        if (txtData.getText().toString().trim().length()==0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento Invalido")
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
            return false;
        }

        TextView lblData = (TextView) findViewById(R.id.LblCliente);
        if (lblData.getText().toString().trim().length()==0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Tiene que Buscar al Cliente")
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

            Button Boton=(Button) findViewById(R.id.cmdBuscar);

            Boton.requestFocus();
            return false;

        }


        txtData = (EditText) findViewById(R.id.TxtMontoPres);
        if ( isNumeric( txtData.getText().toString().trim())==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo Invalido")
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
            return false;
        }

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        if ( isNumeric( txtData.getText().toString().trim())==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas Invalido ")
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
            return false;
        }

        lblData = (TextView) findViewById(R.id.LblMontoCuota);
        if (Double.parseDouble(lblData.getText().toString())<=0){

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

            Button Boton=(Button) findViewById(R.id.cmdcalcular);

            Boton.requestFocus();
            return false;

        }


        return  true;
    }

    public void RecuperaDataSolCred(View view){

        TextView lblData = (TextView)findViewById(R.id.LblCliente);
        lblData.setText("");

        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        if (txtDocB.getText().length()!= 8) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento debe ser de 8 digitos")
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

            txtDocB.requestFocus();
            return;
        }


        final String Metodo = "RecuperaClienteAmpliacion_2";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaClienteAmpliacion_2";

        String url = G.GetURL();

        try {

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", txtDoc.getText().toString()); // Paso parametros al WS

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

            //Carga Data
            if (obj1.getProperty(0) == null) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("No se encontró Datos")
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

                txtDocB.requestFocus();
                return;
            }

            //CARGA DATA

            //sCodEval=obj1.getProperty(0).toString();
            TextView lblData2= (TextView) findViewById(R.id.LblCliente);
            lblData2.setText(obj1.getProperty(0).toString());
            lblData2= (TextView) findViewById(R.id.LblMontoMax);
            lblData2.setText(obj1.getProperty(3).toString());

            sTasa=obj1.getProperty(2).toString();

            if (obj1.getProperty(1).toString().compareTo("0")==0){
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage(obj1.getProperty(4).toString())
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
                HabilitaPantalla(false);
                LimpiaPantalla();
                txtDocB.requestFocus();
                return;

            }

            HabilitaPantalla(true);


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void RegistraSolCred(View view){

        if (ValidaDatos()==false){

            return;
        }

        final String Metodo = "RegistraSolicitudAmpliacion";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RegistraSolicitudAmpliacion";

        String url = G.GetURL();

        try {

            SoapObject request = new SoapObject(namespace, Metodo);

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
            request.addProperty("cDoc", txtDoc.getText().toString());

            txtDoc = (EditText) findViewById(R.id.TxtMontoPres);
            request.addProperty("sMonto", txtDoc.getText().toString());

            txtDoc = (EditText) findViewById(R.id.TxtNumCuotas);
            request.addProperty("sPlazo", txtDoc.getText().toString());

            request.addProperty("cCodUsu", G.GetUser());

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

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(obj1.getProperty(1).toString())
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



            if (obj1.getProperty(0).toString().trim().compareTo("1")==0){

                EjecutaSolicitudAmpliacion();
                //this.finish();

            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void EjecutaSolicitudAmpliacion(){

        final String Metodo = "Movil2_RegistraSolicitudAmpliacionPorProducto";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RegistraSolicitudAmpliacionPorProducto";

        String url = G.GetURL();


        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            TextView txtDni = (TextView)findViewById(R.id.TxtDoc);
            request.addProperty("psDoc", txtDni.getText().toString().trim());

            EditText txtprestamo = (EditText)findViewById(R.id.TxtMontoPres);
            request.addProperty("psPrestamo", txtprestamo.getText().toString().trim());

            EditText txtcuotas = (EditText)findViewById(R.id.TxtNumCuotas);
            request.addProperty("psCuotas", txtcuotas.getText().toString().trim());

            TextView txtMontoCuota = (TextView)findViewById(R.id.LblMontoCuota);
            request.addProperty("psMontoCuota", txtMontoCuota.getText().toString().trim());

            request.addProperty("psCodUsu", G.GetUser());

            request.addProperty("psTasa", "16.30");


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


    public void LlamaPersona(View view){
        Intent intent = new Intent(this, Persona.class);
        intent.putExtra("DatosGloables", G);
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        intent.putExtra("sDoc",txtDocB.getText().toString().trim());
        startActivity(intent);

    }

    public void LlamaNegocio(View view){

        Intent intent = new Intent(this, Negocio.class);
        intent.putExtra("DatosGloables", G);
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        intent.putExtra("vDoc",txtDocB.getText().toString().trim());
        startActivity(intent);


    /*
        Intent intent = new Intent(this, negocio2.class);
        intent.putExtra("DatosGloables", G);
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        intent.putExtra("vDoc",txtDocB.getText().toString().trim());
        startActivity(intent);
    */

    }

}
