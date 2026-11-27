package com.example.nsilva.miapp1;

import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

public class indicadores extends AppCompatActivity {
    public ClaseGlobal G;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_indicadores);

        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        CargaDatosBono2();

    }


    public void CargaDatosBono2(){

        try{

            final String Metodo = "RecuperaDatosBono2";
            final String namespace = "http://tempuri.org/";
            final String accionSoap = "http://tempuri.org/RecuperaDatosBono2";

            String url = G.GetURL();

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodAsesor", G.GetUser());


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
            TextView TxtData = (TextView)findViewById(R.id.lblNumCli);
            TxtData.setText(obj1.getProperty(0).toString());

            TxtData = (TextView)findViewById(R.id.lblCarAct);
            TxtData.setText(obj1.getProperty(1).toString());

            TxtData = (TextView)findViewById(R.id.lblCarNor);
            TxtData.setText(obj1.getProperty(2).toString());

            TxtData = (TextView)findViewById(R.id.lblPorCarNor);
            TxtData.setText(obj1.getProperty(3).toString());

            TxtData = (TextView)findViewById(R.id.lblPorMetaCarNor);
            TxtData.setText(obj1.getProperty(4).toString());

            TxtData = (TextView)findViewById(R.id.lblMonGan);
            TxtData.setText(obj1.getProperty(5).toString());

            TxtData = (TextView)findViewById(R.id.lblMensaje);
            TxtData.setText(obj1.getProperty(6).toString());

            TxtData = (TextView)findViewById(R.id.lblMetaColAct);
            TxtData.setText(obj1.getProperty(7).toString());

            TxtData = (TextView)findViewById(R.id.lblColHoy);
            TxtData.setText(obj1.getProperty(8).toString());

            TxtData = (TextView)findViewById(R.id.lblPorColHoy);
            TxtData.setText(obj1.getProperty(9).toString());

            TxtData = (TextView)findViewById(R.id.lblPorColMeta);
            TxtData.setText(obj1.getProperty(10).toString());

            TxtData = (TextView)findViewById(R.id.lblMonGan2);
            TxtData.setText(obj1.getProperty(11).toString());

            TxtData = (TextView)findViewById(R.id.lblMensaje2);
            TxtData.setText(obj1.getProperty(12).toString());

            TxtData = (TextView)findViewById(R.id.lblMetaMorAct);
            TxtData.setText(obj1.getProperty(13).toString());

            TxtData = (TextView)findViewById(R.id.lblRecHoy);
            TxtData.setText(obj1.getProperty(14).toString());

            TxtData = (TextView)findViewById(R.id.lblPorRecHoy);
            TxtData.setText(obj1.getProperty(15).toString());

            TxtData = (TextView)findViewById(R.id.lblPorRecMeta);
            TxtData.setText(obj1.getProperty(16).toString());

            TxtData = (TextView)findViewById(R.id.lblMonGan3);
            TxtData.setText(obj1.getProperty(17).toString());

            TxtData = (TextView)findViewById(R.id.lblMensaje3);
            TxtData.setText(obj1.getProperty(18).toString());

            TxtData = (TextView)findViewById(R.id.lblMonGan4);
            TxtData.setText(obj1.getProperty(19).toString());

            TxtData = (TextView)findViewById(R.id.lblMonGan5);
            TxtData.setText(obj1.getProperty(20).toString());

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }


}
