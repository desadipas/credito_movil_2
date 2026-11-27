package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.StrictMode;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

public class DetalleCredito extends AppCompatActivity {

    public ClaseGlobal G;
    public Pagos oPago;
    public String sCodCred;
    public String sCodAge;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_credito);

        Intent intent = getIntent();
        sCodAge=intent.getStringExtra("nCodAge");
        sCodCred=intent.getStringExtra("nCodCred");

        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        CargaPago();
        CargaData();

    }

    public void CargaData(){

        TextView LblData = (TextView)findViewById(R.id.LblCliente);
        LblData.setText(oPago.GetCliente());
        LblData = (TextView)findViewById(R.id.LblMovil);
        LblData.setText(oPago.GetMovil1());
        LblData = (TextView)findViewById(R.id.LblMovil2);
        LblData.setText(oPago.GetMovil2());
        LblData = (TextView)findViewById(R.id.LblZonaCli);
        LblData.setText(oPago.GetZonaPersona());
        LblData = (TextView)findViewById(R.id.LblDirecDom);
        LblData.setText(oPago.GetDireccionDom());
        LblData = (TextView)findViewById(R.id.LblZonaNeg);
        LblData.setText(oPago.GetZonaNegocio());
        LblData = (TextView)findViewById(R.id.LblDirecNeg);
        LblData.setText(oPago.GetDirecNeg());
        LblData = (TextView)findViewById(R.id.LblPrestamo);
        LblData.setText(oPago.GetPrestamo());
        LblData = (TextView)findViewById(R.id.LblCodCred);
        LblData.setText(oPago.GetCredito());
        LblData = (TextView)findViewById(R.id.LblNumCuota);
        LblData.setText(oPago.GetNroProxCuota());
        LblData = (TextView)findViewById(R.id.LblMontoCuota);
        LblData.setText(oPago.GetMonto());
        LblData = (TextView)findViewById(R.id.LblFecVenc);
        LblData.setText(oPago.GetFecha());
        LblData = (TextView)findViewById(R.id.LblDeudaAtrasada);
        LblData.setText(oPago.GetDeudaAtrasada());
        LblData = (TextView)findViewById(R.id.LblDiasAtr);
        LblData.setText(oPago.GetDiasAtraso());
        LblData = (TextView)findViewById(R.id.LblRefencia);
        LblData.setText(oPago.GetReferencia());
        LblData = (TextView)findViewById(R.id.LblRazonSocial);
        LblData.setText(oPago.GetRazonSocial());
        LblData = (TextView)findViewById(R.id.LblMontoCancelaCuota);
        LblData.setText(oPago.GetMontoCancelaCuota());
        LblData = (TextView)findViewById(R.id.LblMontoCancelaCredito);
        LblData.setText(oPago.GetMontoCancelaCredito());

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

    public void CargaPago(){
        int i;

        final String Metodo = "RecuperaPagoCliente";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaPagoCliente";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodAge", sCodAge); // Paso parametros al WS
            request.addProperty("psCodCred", sCodCred); // Paso parametros al WS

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
            String sData;

            oPago=new Pagos();
            sData=obj1.getProperty(0).toString();
            //Cliente
            oPago.SetCliente(ObtenerCampo(1,sData));

            //FechaVencimiento
            oPago.SetFecha(ObtenerCampo(2,sData));
            //nMontoCuota
            oPago.SetMonto(ObtenerCampo(3,sData));
            //nCodCred
            oPago.SetCredito(ObtenerCampo(4,sData));
            //nPrestamo
            oPago.SetPrestamo(ObtenerCampo(5,sData));
            //cMovil1
            oPago.SetMovil1(ObtenerCampo(6,sData));
            //cZonaPersona
            oPago.SetZonaPersona(ObtenerCampo(7,sData));
            //cDireccionDom
            oPago.SetZonaDireccionDom(ObtenerCampo(8,sData));
            //cZonaNegocio
            oPago.SetZonaZonaNegocio(ObtenerCampo(9,sData));
            //cDirecNeg
            oPago.SetDirecNeg(ObtenerCampo(10,sData));
            //nNroProxCuota
            oPago.SetNroProxCuota(ObtenerCampo(11,sData));
            //nDeudaAtrasada
            oPago.SetDeudaAtrasada(ObtenerCampo(12,sData));
            //nDiasAtraso
            oPago.SetnDiasAtraso(ObtenerCampo(13,sData));
            //UltFecCob
            oPago.SetUltFecCob(ObtenerCampo(14,sData));
            //cReferenciaNeg
            oPago.SetReferencia(ObtenerCampo(15,sData));
            //cRazonSocial
            oPago.SetRazonSocial(ObtenerCampo(16,sData));
            //cMovil2
            oPago.SetMovil2(ObtenerCampo(17,sData));
            //nCodAge
            oPago.SetCodAge(ObtenerCampo(18,sData));
            //MontoCancelaCuota
            oPago.SetMontoCancelaCuota(ObtenerCampo(19,sData));
            //MontoCancelaCredito
            oPago.SetMontoCancelaCredito(ObtenerCampo(20,sData));
            //Ampliacion
            oPago.SetAmpliacion(ObtenerCampo(21,sData));



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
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
