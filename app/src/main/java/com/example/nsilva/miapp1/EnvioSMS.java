package com.example.nsilva.miapp1;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Toast;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

public class EnvioSMS extends AppCompatActivity {
    public ClaseGlobal G;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_envio_sms);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");


    }


    private void EnviarMensaje (String Numero, String Mensaje){


        try {

            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {

                if (checkSelfPermission(Manifest.permission.SEND_SMS)
                        == PackageManager.PERMISSION_DENIED) {

                    //Toast.makeText(getApplicationContext(), "permission denied to SEND_SMS - requesting it", Toast.LENGTH_LONG).show();

                    String[] permissions = {Manifest.permission.SEND_SMS};

                    requestPermissions(permissions, 1);

                }
            }

            SmsManager sms = SmsManager.getDefault();
            sms.sendTextMessage(Numero,null,Mensaje,null,null);
            Toast.makeText(getApplicationContext(), "Mensaje Enviado.", Toast.LENGTH_LONG).show();
        }

        catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Mensaje no enviado, datos incorrectos.", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }

    }

    public void Envio(View view){



        //Recupera Datos
        final String Metodo = "RecuperaDatosEnvioSMS";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaDatosEnvioSMS";

        String url = G.GetURL();

        try {

            SoapObject request = new SoapObject(namespace, Metodo);
            //request.addProperty("", "");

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

            String sNumMovil=obj1.getProperty(0).toString();
            String sSerieGen=obj1.getProperty(1).toString();
            String sNumeroGen=obj1.getProperty(2).toString();
            String nMonto=obj1.getProperty(3).toString();
            String CuotasPagadas=obj1.getProperty(4).toString();
            String CuotasTotales=obj1.getProperty(5).toString();
            String nNroTran=obj1.getProperty(6).toString();

            sNumMovil="997502856";
            // EnviarMensaje("997502856","CreditoMovil\nSerie:B0001 Nro:9716\nPago: S/.11.00\nCuotas Pagadas: 34 de 60\nBoleta en:\nhttps://www.nubefact.com/buscar\nConsulta: 930464010" );
            EnviarMensaje(sNumMovil,"CreditoMovil\nSerie:" + sSerieGen+ " Nro:" + sNumeroGen + "\nPago: S/. " + nMonto + "\nCuotas Pagadas: " + CuotasPagadas + " de " + CuotasTotales + "\nBoleta en:\nhttps://www.nubefact.com/buscar\nConsulta: 930464010" );

        } catch (Exception e) {

            String Er=e.getMessage();
        }

    }
}
