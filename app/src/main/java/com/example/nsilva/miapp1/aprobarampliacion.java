package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import retrofit2.Call;
import retrofit2.Callback;

public class aprobarampliacion extends AppCompatActivity implements AdapterView.OnItemClickListener {

    public ClaseGlobal G;
    public clslytsolAmp oSolAmp;
    public ArrayList<clslytsolAmp> ArrSolAmp;

    Timer timer;
    TimerTask Mitarea;

    @Override
    protected void onStart() {
        super.onStart();

        IniciarTimer();

    }

    public void DetenerTimer(){

        if (timer!=null){
            timer.cancel();
            timer = null;
        }

    }


    @Override
    protected void onPause() {
        super.onPause();

        DetenerTimer();

    }

    public void IniciarTimer(){

        if(timer != null){
            timer.cancel();
        }
        timer = new Timer();
        Mitarea= new TimerTask() {
            @Override
            public void run() {
                CargaSolicitudes();

                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {

                        ListView ListaData = (ListView)findViewById(R.id.lstSolAmpl);
                        ListaData.setAdapter(new clsSolAmpAdapter(getApplicationContext(),ArrSolAmp));


                    }});
            }
        };

        //singleshot delay 1000 ms
        timer.schedule(Mitarea, 1000,3000);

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
        setContentView(R.layout.activity_aprobarampliacion);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("4");



        CargaSolicitudes();
        ListView ListaData = (ListView)findViewById(R.id.lstSolAmpl);
        ListaData.setAdapter(new clsSolAmpAdapter(getApplicationContext(),ArrSolAmp));


        ListaData = (ListView)findViewById(R.id.lstSolAmpl);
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


    public void CargaSolicitudes(){
        int i;

        final String Metodo = "Movil2_RecuperaSolAmplXAprobar";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RecuperaSolAmplXAprobar";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodUsu", G.GetUser()); // Paso parametros al WS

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
            ArrSolAmp=new ArrayList<>();

            for (i=0;i<obj1.getPropertyCount()-1;i++){
                oSolAmp=new clslytsolAmp();
                sData=obj1.getProperty(i).toString();
                //Dias Atraso
                oSolAmp.SetFechaSol(ObtenerCampo(1,sData));
                //DNI
                oSolAmp.SetDoc(ObtenerCampo(2,sData));
                //Cliente
                oSolAmp.SetPrestamo(ObtenerCampo(3,sData));
                //Fecha Compromiso
                oSolAmp.SetPlazo(ObtenerCampo(4,sData));
                //Fecha Gestion
                oSolAmp.SetAsesor(ObtenerCampo(5,sData));
                //Monto Compromiso
                oSolAmp.SetMovil(ObtenerCampo(6,sData));

                ArrSolAmp.add(oSolAmp);

            }




        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }


    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Integer i;
        try{
            switch (parent.getId()){
                case R.id.lstSolAmpl:

                    oSolAmp=new clslytsolAmp();
                    oSolAmp=ArrSolAmp.get(position);

                    Intent intent = new Intent(this, RegAprobacionAmpl.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("sDNI", oSolAmp.GetDoc());
                    intent.putExtra("Prestamo", oSolAmp.GetPrestamo());
                    intent.putExtra("Plazo", oSolAmp.GetPlazo());

                    startActivity(intent);

                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void BuscarCliente(View v){

        TextView txtDNI = (TextView) findViewById(R.id.txtDNINomApe);


        Intent intent = new Intent(this, DesembolsarAmpliacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sDNI", txtDNI.getText().toString().trim());

        startActivity(intent);

    }

}
