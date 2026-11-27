package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.StrictMode;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.util.ArrayList;

public class detalleDeuda extends AppCompatActivity {

    public ClaseGlobal G;
    public Deudas oDeudas;
    public ArrayList<Deudas> ArrDeudas;
    public String sDoc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_deuda);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDoc=(String)getIntent().getStringExtra("cDoc");


        final String Metodo = "RecuperaDetalleDeuda";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaDetalleDeuda";
        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", sDoc); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy );

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);

            SoapObject obj1 = (SoapObject) sobre.getResponse();


            String sData;
            int i;
            ArrDeudas=new ArrayList<>();

            for (i=0;i<obj1.getPropertyCount()-1;i++){

                oDeudas= new Deudas();
                sData=obj1.getProperty(i).toString();
                //******Cliente
                oDeudas.SetFechaReporte(ObtenerCampo(1,sData));
                oDeudas.SetENTIDAD(ObtenerCampo(2,sData));
                oDeudas.SetMONEDA(ObtenerCampo(3,sData));
                oDeudas.SetDIASATRASO(ObtenerCampo(4,sData));
                oDeudas.SetCLASIFICACION(ObtenerCampo(5,sData));
                oDeudas.SetSALDO(ObtenerCampo(6,sData));
                oDeudas.SetTIPODEUDA(ObtenerCampo(7,sData));

                ArrDeudas.add(oDeudas);
            }

            ListView ListaData = (ListView)findViewById(R.id.lstDeudas);
            ListaData.setAdapter(new ClsListaDeudasAdapter(this,ArrDeudas));



        } catch (Exception e) {
            TextView textView = (TextView) findViewById(R.id.textView8);
            textView.setText(e.getMessage());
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

}
