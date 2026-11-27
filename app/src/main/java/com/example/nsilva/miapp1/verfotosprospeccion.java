package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class verfotosprospeccion extends AppCompatActivity {
    public ClaseGlobal G;
    public Bitmap bitmap1;
    public Bitmap bitmap2;
    public Bitmap bitmap3;
    public String sDoc;

    public Bitmap StringToBitMap(String encodedString){
        try{
            byte [] encodeByte= Base64.decode(encodedString, Base64.DEFAULT);
            Bitmap bitmap= BitmapFactory.decodeByteArray(encodeByte, 0, encodeByte.length);
            return bitmap;
        }catch(Exception e){
            e.getMessage();
            return null;
        }
    }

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
        setContentView(R.layout.activity_verfotosprospeccion);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("1");

        sDoc=(String)getIntent().getStringExtra("sDoc");

        CargaFotos();


    }

    public void CargaFotos(){

        final String Metodo = "RecuperaFotosProspeccion";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaFotosProspeccion";

        String url = G.GetURL();

        try {

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc",sDoc ); // Paso parametros al WS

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
            String sImagen1;
            String sImagen2;
            String sImagen3;

            if (obj1==null){
                sImagen1=null;
                return;
            }


            if (Integer.parseInt(obj1.getProperty(4).toString())>0) {
                TextView txtMsj = (TextView)findViewById(R.id.textView64);
                txtMsj.setText("Cliente Antiguo No Necesita Fotos");
            }else {
                TextView txtMsj = (TextView)findViewById(R.id.textView64);
                txtMsj.setText("Cliente Nuevo Verificar Fotos");
            }

            if (Integer.parseInt(obj1.getProperty(0).toString())==0) {
                return;
            }

            //CARGA DATA
            if (obj1.getProperty(1)!=null){
                sImagen1=obj1.getProperty(1).toString();
                bitmap1=StringToBitMap(sImagen1);
                bitmap1 = Bitmap.createScaledBitmap(bitmap1, 1280, 1280, false);
                ImageView img1 = (ImageView)findViewById(R.id.img1);
                img1.setImageBitmap(bitmap1);
            }

            if (obj1.getProperty(2)!=null) {
                sImagen2 = obj1.getProperty(2).toString();
                bitmap2 = StringToBitMap(sImagen2);
                bitmap2 = Bitmap.createScaledBitmap(bitmap2, 1280, 1280, false);
                ImageView img2 = (ImageView)findViewById(R.id.img2);
                img2.setImageBitmap(bitmap2);

            }
            if (obj1.getProperty(3)!=null) {
                sImagen3 = obj1.getProperty(3).toString();
                bitmap3 = StringToBitMap(sImagen3);
                bitmap3 = Bitmap.createScaledBitmap(bitmap3, 1280, 1280, false);
                ImageView img3 = (ImageView)findViewById(R.id.img3);
                img3.setImageBitmap(bitmap3);

            }

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }


    public void Cancelar(View v){
        this.finish();
    }

    public void CerrarVentana(){
        this.finish();
    }

    public void EjecutaRegistroOKProspeccion(View v){

        TextView txtcoment = (TextView)findViewById(R.id.txtcoment);

        if (txtcoment.getText().toString().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Escribir un Comentario sobre el porque va el credito o porque no va")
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

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a APROBAR que el prestamo es viable, Tenga en Cuenta que luego de este proceso desaparecerá de la bandeja de prospectos, se recomienda ejecutar este proceso despues de haber digitado el credito, Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something

                        RegistrarGestionProspeccionOK();

                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something



                    }
                })						//Do nothing on no
                .show();

    }
    public void EjecutaRegistroDenegadaProspeccion(View v){

        TextView txtcoment = (TextView)findViewById(R.id.txtcoment);

        if (txtcoment.getText().toString().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Escribir un Comentario sobre el porque va el credito o porque no va")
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

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a DENEGAR el prestamo por ser Inviable, Tenga en Cuenta que luego de este proceso desaparecerá de la bandeja de prospectos,  Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something

                        RegistrarGestionProspeccionDenegada();

                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something



                    }
                })						//Do nothing on no
                .show();

    }

    public void RegistrarGestionProspeccionOK(){

        String sData;
        try{

            final String Metodo = "RegistrarProspectoViable";
            final String namespace = "http://tempuri.org/";
            final String accionSoap = "http://tempuri.org/RegistrarProspectoViable";

            String url = G.GetURL();


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", sDoc);

            TextView txtcoment = (TextView)findViewById(R.id.txtcoment);
            request.addProperty("psComentario", txtcoment.getText().toString().trim());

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

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(obj1.getProperty(1).toString())
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    CerrarVentana();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }


    public void RegistrarGestionProspeccionDenegada(){

        String sData;
        try{

            final String Metodo = "RegistrarProspectoDenegado";
            final String namespace = "http://tempuri.org/";
            final String accionSoap = "http://tempuri.org/RegistrarProspectoDenegado";

            String url = G.GetURL();


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", sDoc);

            TextView txtcoment = (TextView)findViewById(R.id.txtcoment);
            request.addProperty("psComentario", txtcoment.getText().toString().trim());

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

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(obj1.getProperty(1).toString())
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    CerrarVentana();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }
}
