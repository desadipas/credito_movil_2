package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;

public class prospectos extends AppCompatActivity  implements AdapterView.OnItemClickListener {

    public ClaseGlobal G;
    public clsProspecto oProspecto;
    public ArrayList<clsProspecto> ArrProspectos;
    private long firstClick;
    private long lastClick;
    private int count;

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
        setContentView(R.layout.activity_prospectos);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("1");
        CargaProspectos();

        ListView ListaData = (ListView)findViewById(R.id.lstProspectos);
        ListaData.setOnItemClickListener(this);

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
    protected void onStart() {
        super.onStart();

        CargaProspectos();

    }


    public void CargaProspectos(){
        int i;

        final String Metodo = "Movil2_RecuperaProspectosApp";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RecuperaProspectosApp";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            //request.addProperty("psEstado", "4"); // Paso parametros al WS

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
            ArrProspectos=new ArrayList<>();

            for (i=0;i<obj1.getPropertyCount()-1;i++){
                oProspecto=new clsProspecto();
                sData=obj1.getProperty(i).toString();
                //Cliente
                oProspecto.SetDNI(ObtenerCampo(1,sData));
                oProspecto.SetMonto(ObtenerCampo(2,sData));
                oProspecto.SetCuotas(ObtenerCampo(3,sData));
                oProspecto.SetCuota(ObtenerCampo(4,sData));
                oProspecto.SetNomApe(ObtenerCampo(5,sData));
                oProspecto.SetCelular(ObtenerCampo(6,sData));
                oProspecto.SetDirNeg(ObtenerCampo(7,sData));
                oProspecto.SetReferencia(ObtenerCampo(8,sData));
                oProspecto.SetZona(ObtenerCampo(9,sData));
                oProspecto.SetAsesor(ObtenerCampo(10,sData));


                ArrProspectos.add(oProspecto);

            }

            ListView ListaData = (ListView)findViewById(R.id.lstProspectos);
            ListaData.setAdapter(new clsProspectoAdapter(this,ArrProspectos));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void ProspectoAtendido(String psDoc){
        String sData;
        try{

            final String Metodo = "MarcaProspectoAtendido";
            final String namespace = "http://tempuri.org/";
            final String accionSoap = "http://tempuri.org/MarcaProspectoAtendido";

            String url = G.GetURL();


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", psDoc);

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
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            CargaProspectos();

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, final int position, long id) {

        Integer i;
        try{
            switch (parent.getId()){
                case R.id.lstProspectos:

                    Intent intent = new Intent(this, verfotosprospeccion.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("sDoc", ArrProspectos.get(position).GetDNI());
                    startActivity(intent);


                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }
}
