package com.example.nsilva.miapp1;

import android.os.StrictMode;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

public class MetadelDia extends AppCompatActivity {
    public ClaseGlobal G;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_metadel_dia);


        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        CargaDatosMetaDiaria();



    }


    public void CargaDatosMetaDiaria(){

        try{

            final String Metodo = "Movil2_RecuperaMetasDiarias";
            final String namespace = "http://tempuri.org/";
            final String accionSoap = "http://tempuri.org/Movil2_RecuperaMetasDiarias";

            String url = G.GetURL();

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodUsu", G.GetUser());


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
            TextView TxtData = (TextView)findViewById(R.id.lblSaldoAyer);
            TxtData.setText(obj1.getProperty(1).toString());
            TxtData = (TextView)findViewById(R.id.lblDesembProyHoy);
            TxtData.setText(obj1.getProperty(3).toString());
            TxtData = (TextView)findViewById(R.id.lblDesembHoy);
            TxtData.setText(obj1.getProperty(4).toString());
            TxtData = (TextView)findViewById(R.id.lblCrecHoy);
            TxtData.setText(obj1.getProperty(2).toString());


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }


}
