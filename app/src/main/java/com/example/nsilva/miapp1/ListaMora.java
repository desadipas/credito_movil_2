package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.KeyEvent;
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

public class ListaMora extends AppCompatActivity implements AdapterView.OnItemClickListener  {

    public ClaseGlobal G;
    public Mora oMora;
    public ArrayList<Mora> ArrMora;
    public String sCastigo;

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
        setContentView(R.layout.activity_lista_mora);


        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sCastigo=(String)getIntent().getStringExtra("sCastigo");

        ValidaUsuario("2");





        ListView ListaData = (ListView)findViewById(R.id.lstPagos);
        ListaData.setOnItemClickListener(this);


    }


    @Override
    protected void onStart() {
        super.onStart();

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        CargaPagos();

    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Integer i;
        try{
            switch (parent.getId()){
                case R.id.lstPagos:

                    Intent intent = new Intent(this, VerificacionMora.class);
                    intent.putExtra("DatosGloables", G);

                    oMora=new Mora();
                    oMora=ArrMora.get(position);
                    intent.putExtra("sDNI", oMora.GetDNI());

                    startActivity(intent);


                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void CargaPagos(){
        int i;

        final String Metodo = "RecuperaGestionMora";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaGestionMora";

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
            ArrMora=new ArrayList<>();

            for (i=0;i<obj1.getPropertyCount()-1;i++){
                oMora=new Mora();
                sData=obj1.getProperty(i).toString();
                //Dias Atraso
                oMora.SetDiasAtraso(ObtenerCampo(1,sData));
                //DNI
                oMora.SetDNI(ObtenerCampo(2,sData));
                //Cliente
                oMora.SetCliente(ObtenerCampo(3,sData));
                //Fecha Compromiso
                oMora.SetFecCompromiso(ObtenerCampo(4,sData));
                //Fecha Gestion
                oMora.SetUlrimaGestion(ObtenerCampo(5,sData));
                //Monto Compromiso
                oMora.SetMontoComp(ObtenerCampo(6,sData));
                //Comentario
                oMora.SetComent(ObtenerCampo(7,sData));

                ArrMora.add(oMora);

            }

            ListView ListaData = (ListView)findViewById(R.id.lstPagos);
            ListaData.setAdapter(new ClsMora(this,ArrMora));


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


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            new AlertDialog.Builder(this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Salir de Pantalla de Bandeja de Cartera Morosa")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            ListaMora.this.finish();
                        }
                    })
                    .show();

            // Si el listener devuelve true, significa que el evento esta procesado, y nadie debe hacer nada mas
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }

}
