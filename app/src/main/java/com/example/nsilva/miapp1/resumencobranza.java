package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.TextView;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class resumencobranza extends AppCompatActivity {
    public ClaseGlobal G;

    TextView lblPagos;
    TextView lbldeposito;
    TextView lblentrega;
    TextView lbldiferencia;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumencobranza);

        lblPagos= (TextView)findViewById(R.id.lblPagos);
        lbldeposito= (TextView)findViewById(R.id.lbldeposito);
        lblentrega= (TextView)findViewById(R.id.lblentrega);
        lbldiferencia= (TextView)findViewById(R.id.lbldiferencia);


        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        CargaDatosCobranza();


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

    public void CargaDatosCobranza(){

        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 47;
        CC.sCodUsu=G.GetUser();
        CC.sToken="";

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();



                if (oNegResp.nResultado==1 ){

                    lblPagos.setText(String.valueOf(oNegResp.oResumenCobranza.nPagos));
                    lbldeposito.setText(String.valueOf(oNegResp.oResumenCobranza.nDepositos));
                    lblentrega.setText(String.valueOf(oNegResp.oResumenCobranza.nEntrega));
                    lbldiferencia.setText(String.valueOf(oNegResp.oResumenCobranza.nDiferencia));

                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(resumencobranza.this);
                    builder.setMessage(S)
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

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException) {


                } else {

                }
            }
        });


    }
    public void CargaDatosCobranza_2(){

        try{

            final String Metodo = "Movil2_ResumenCobranza";
            final String namespace = "http://tempuri.org/";
            final String accionSoap = "http://tempuri.org/Movil2_ResumenCobranza";

            String url = G.GetURL();

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodusu", G.GetUser());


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
            TextView TxtData = (TextView)findViewById(R.id.lblPagos);
            TxtData.setText(ObtenerCampo(1,obj1.getProperty(0).toString()));
            TxtData = (TextView)findViewById(R.id.lbldeposito);
            TxtData.setText(ObtenerCampo(2,obj1.getProperty(0).toString()));
            TxtData = (TextView)findViewById(R.id.lblentrega);
            TxtData.setText(ObtenerCampo(3,obj1.getProperty(0).toString()));
            TxtData = (TextView)findViewById(R.id.lbldiferencia);
            TxtData.setText(ObtenerCampo(4,obj1.getProperty(0).toString()));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

}
