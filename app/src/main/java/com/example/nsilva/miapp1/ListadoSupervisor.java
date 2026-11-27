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

public class ListadoSupervisor extends AppCompatActivity  implements AdapterView.OnItemClickListener{

    public ClaseGlobal G;
    public ClsListaSuperv oSuperv;
    public ArrayList<ClsListaSuperv> ArrSuperv;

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
        setContentView(R.layout.activity_listado_supervisor);


        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("3");

        CargaListado();

        ListView ListaData = (ListView)findViewById(R.id.lstCreditos);
        ListaData.setAdapter(new ClsListadoSupervAdapter(getApplicationContext(),ArrSuperv));

        ListaData = (ListView)findViewById(R.id.lstCreditos);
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

    public void CargaListado(){

        int i;

        final String Metodo = "Movil2_RecuperaListadoMoraParaSupervisor";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RecuperaListadoMoraParaSupervisor";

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
            ArrSuperv=new ArrayList<>();

            for (i=0;i<obj1.getPropertyCount()-1;i++){
                oSuperv=new ClsListaSuperv();
                sData=obj1.getProperty(i).toString();

                oSuperv.SetCodCred(ObtenerCampo(1,sData) + "-" +  ObtenerCampo(2,sData));
                oSuperv.SetCliente(ObtenerCampo(3,sData));
                oSuperv.SetDiasAtraso(ObtenerCampo(4,sData));
                oSuperv.SetUltFechaPago(ObtenerCampo(5,sData));
                oSuperv.SetDiasNoPago(ObtenerCampo(6,sData));
                oSuperv.SetPrestamo(ObtenerCampo(7,sData));
                oSuperv.SetAsesor(ObtenerCampo(8,sData));
                oSuperv.SetSaldoCartera(ObtenerCampo(9,sData));
                oSuperv.SetCuotasPend(ObtenerCampo(12,sData) + "/" + ObtenerCampo(10,sData));
                oSuperv.SetDoc(ObtenerCampo(13,sData));


                ArrSuperv.add(oSuperv);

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
                case R.id.lstCreditos:

                    oSuperv=new ClsListaSuperv();
                    oSuperv=ArrSuperv.get(position);

                    Intent intent = new Intent(this, DetalleSuperv.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("sDNI", oSuperv.GetDoc());

                    startActivity(intent);

                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

}
