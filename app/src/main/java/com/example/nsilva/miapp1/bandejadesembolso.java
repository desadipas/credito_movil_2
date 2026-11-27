package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsDesembolsoNuevo;
import com.example.nsilva.miapp1.entidad.dDesembolso;
import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import retrofit2.Call;
import retrofit2.Callback;

public class bandejadesembolso extends AppCompatActivity   implements AdapterView.OnItemClickListener {

    public ClaseGlobal G;
    public clsDesembolso oDesem;
    public ArrayList<clsDesembolso> ArrDesem;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;

    Timer timer;
    TimerTask Mitarea;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    String psGlobalCodAge;
    String psGlobalCodCred;
    String psGlobalsDNI;
    String psGlobalsAmpliado;

    List<eCreditosXDesemb> oListaDesembolsos;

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
                    IniciarTimer();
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

                        ListView ListaData = (ListView)findViewById(R.id.lstbandejadesemb);
                        ListaData.setAdapter(new clsDesembolsoAdapter(getApplicationContext(),ArrDesem));

                    }});
            }
        };

        //singleshot delay 1000 ms
        timer.schedule(Mitarea, 20000,20000);

    }

    @Override
    public void onStop() {
        super.onStop();

        appDatabase = AppDatabas.getIntance(this);
        appDatabase.GetCreditosXDesembDAO().LimpiaAtendidos();

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandejadesembolso);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        appDatabase = AppDatabas.getIntance(this);
        oListaDesembolsos=appDatabase.GetCreditosXDesembDAO().LIstaCreditosPorDesembolsar(G.sUser);

        if (oListaDesembolsos.size()>0){
            oListaDesembolsos.get(0).nEstado=1;
            appDatabase.GetCreditosXDesembDAO().LimpiaAtendidos();
            appDatabase.GetCreditosXDesembDAO().update(oListaDesembolsos.get(0));

        }

        ValidaUsuario("-1");

        RecuperaBandejaDesembolsos();




    }

    public void CargaSolicitudes(){
        int i;

        //final String Metodo = "Movil2_RecuperaListadoCredXDesembolsar";


        try {

            appDatabase = AppDatabas.getIntance(this);
            List<eCreditosXDesemb> ListaCredXDesemb;
            ListaCredXDesemb=appDatabase.GetCreditosXDesembDAO().LIstaCreditosPorDesembolsar(G.sUser);

            //CARGA DATA
            String sData;
            ArrDesem=new ArrayList<>();

            for (i=0;i<=ListaCredXDesemb.size()-1;i++){
                oDesem=new clsDesembolso();

                oDesem.SetCodAge(String.valueOf(ListaCredXDesemb.get(i).nCodAge));
                oDesem.SetCodCred(String.valueOf(ListaCredXDesemb.get(i).nCodCred));
                oDesem.SetCredito(String.valueOf(ListaCredXDesemb.get(i).Credito));
                oDesem.SetDNI(String.valueOf(ListaCredXDesemb.get(i).cDoc));
                oDesem.SetCliente(String.valueOf(ListaCredXDesemb.get(i).Cliente));
                oDesem.SetPrestamo(String.valueOf(ListaCredXDesemb.get(i).nPrestamo));
                oDesem.SetAsesor(String.valueOf(ListaCredXDesemb.get(i).cCodUsuCob));
                oDesem.SetTasa(String.valueOf(ListaCredXDesemb.get(i).nTasaComp));
                oDesem.SetCuotas(String.valueOf(ListaCredXDesemb.get(i).nCuotas));
                oDesem.SetMontoCuota(String.valueOf(ListaCredXDesemb.get(i).nMontoCuota));
                oDesem.SetAmpliado(String.valueOf(ListaCredXDesemb.get(i).bAmpliado));

                ArrDesem.add(oDesem);

            }




        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void CierraVentana(){
        this.finish();
    }

    public void RegistraOffline(Boolean bOnline){

        if (psGlobalsAmpliado.trim().compareTo("1")==0){
            EjecutarDesembolsoAmpliacion(psGlobalCodAge, psGlobalCodCred);
        }else{
            EjecutarDesembols(psGlobalCodAge, psGlobalCodCred);
        }
        if (bOnline){
            appDatabase.GetCreditosXDesembDAO().ActualizarComoEnviado(psGlobalsDNI,1,"Registro Correcto en Linea");
        }
    }

    public void RegistraEnLinea(){

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        dDesembolso T;
        T= new dDesembolso();

        T.psCodage=psGlobalCodAge;
        T.psCodcred=psGlobalCodCred;
        T.psCodUsu=G.sUser;

        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=31;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.oDesembolso=T;
        CC_Pagos.cDoc=psGlobalsDNI;

        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;


                if (bandejadesembolso.this.pd != null) {
                    bandejadesembolso.this.pd.dismiss();
                }


                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                Toast.makeText(bandejadesembolso.this,oNegResp_Pagos.sRespuesta,Toast.LENGTH_SHORT).show();

                if (oNegResp_Pagos.nResultado==1){
                    RegistraOffline(true);
                    CierraVentana();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (bandejadesembolso.this.pd != null) {
                    bandejadesembolso.this.pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(bandejadesembolso.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(bandejadesembolso.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(bandejadesembolso.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

                RegistraOffline(false);
                CierraVentana();

            }
        });


    }

    public void EjecutarDesembols(String psCodAge, String psCodCred){

        //final String Metodo = "Movil2_RegistraDesembolsoPorProducto";


        try {


            appDatabase = AppDatabas.getIntance(this);
            appDatabase.GetCreditosXDesembDAO().ActualizararaEnvio(G.sUser,Long.valueOf(psCodAge),Long.valueOf(psCodCred));

            Toast.makeText(this,"Registro de Desembolso Correcto",Toast.LENGTH_SHORT).show();





        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }
    public void EjecutarDesembolsoAmpliacion(String psCodAge, String psCodCred){

        //final String Metodo = "Movil2_RegistraDesembolsoAmpliacionXProd";
        try {


            appDatabase = AppDatabas.getIntance(this);
            appDatabase.GetCreditosXDesembDAO().ActualizararaEnvio(G.sUser,Long.valueOf(psCodAge),Long.valueOf(psCodCred));

            Toast.makeText(this,"Registro de Desembolso Correcto",Toast.LENGTH_SHORT).show();





        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Integer i;
        try{
            switch (parent.getId()){
                case R.id.lstbandejadesemb:


                    oDesem=new clsDesembolso();
                    oDesem=ArrDesem.get(position);

                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder
                            .setTitle("Atencion!!!")
                            .setMessage("Se va a Desembolsar el Credito de: " + oDesem.GetCliente() + ", Desea Continuar?")
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    //Yes button clicked, do something

                                    psGlobalCodAge=oDesem.GetCodAge();
                                    psGlobalCodCred=oDesem.GetCodCred();
                                    psGlobalsDNI=oDesem.GetDNI();
                                    psGlobalsAmpliado=oDesem.GetsAmpliado().toString().trim();
                                    RegistraEnLinea();

                                }
                            })
                            .setNegativeButton("No", null)						//Do nothing on no
                            .show();

                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void RecuperaBandejaDesembolsos(){


        restService= new RestService();
        CC= new inNegocio();

        appDatabase = AppDatabas.getIntance(this);
        List<eCreditosXDesemb> oBDDesembolsos;
        oBDDesembolsos=appDatabase.GetCreditosXDesembDAO().LIstaCreditosPorDesembolsar(G.sUser);
        int i;
        CC.oBandejaDesembolsoNuevo=new ArrayList<clsDesembolsoNuevo>();
        clsDesembolsoNuevo oDesembolsoNuevo;
        for(i=0;i<=oBDDesembolsos.size()-1;i++){
            oDesembolsoNuevo= new clsDesembolsoNuevo();
            oDesembolsoNuevo.nCodCred=oBDDesembolsos.get(i).nCodCred;
            CC.oBandejaDesembolsoNuevo.add(oDesembolsoNuevo);
        }

        CC.nSolicitud=79;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.nCodAge=Integer.valueOf(G.sCodAge);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    if(oNegResp.oBandejaDesembolsoNuevo!=null){
                        if(oNegResp.oBandejaDesembolsoNuevo.size()>0){
                            appDatabase = AppDatabas.getIntance(bandejadesembolso.this);
                            eCreditosXDesemb oCredXDesemb;

                            int j;
                            int k;

                            for(j=0;j<=oNegResp.oBandejaDesembolsoNuevo.size()-1;j++){
                                oCredXDesemb = new eCreditosXDesemb();
                                oCredXDesemb.nCodCred = oNegResp.oBandejaDesembolsoNuevo.get(j).nCodCred;
                                oCredXDesemb.cUser=oNegResp.oBandejaDesembolsoNuevo.get(j).cCodUsuDesem;
                                oCredXDesemb.nCodAge = oNegResp.oBandejaDesembolsoNuevo.get(j).nCodAge;
                                oCredXDesemb.Credito = String.valueOf(oNegResp.oBandejaDesembolsoNuevo.get(j).nCodAge) + "-" + String.valueOf(oNegResp.oBandejaDesembolsoNuevo.get(j).nCodCred);
                                oCredXDesemb.cDoc = oNegResp.oBandejaDesembolsoNuevo.get(j).cDoc;
                                oCredXDesemb.Cliente = oNegResp.oBandejaDesembolsoNuevo.get(j).Cliente;
                                oCredXDesemb.nPrestamo = oNegResp.oBandejaDesembolsoNuevo.get(j).nPrestamo;
                                oCredXDesemb.cCodUsuCob = oNegResp.oBandejaDesembolsoNuevo.get(j).cCodUsuCob;
                                oCredXDesemb.nTasaComp = oNegResp.oBandejaDesembolsoNuevo.get(j).nTasaComp;
                                oCredXDesemb.nCuotas = oNegResp.oBandejaDesembolsoNuevo.get(j).nCuotas;
                                oCredXDesemb.nMontoCuota = oNegResp.oBandejaDesembolsoNuevo.get(j).nMontoCuota;
                                oCredXDesemb.bAmpliado = oNegResp.oBandejaDesembolsoNuevo.get(j).bAmpliado;

                                appDatabase.GetCreditosXDesembDAO().DeleteCredito(oNegResp.oBandejaDesembolsoNuevo.get(j).nCodCred);

                                appDatabase.GetCreditosXDesembDAO().insert(oCredXDesemb);


                            }

                            CargaSolicitudes();
                            ListView ListaData = (ListView)findViewById(R.id.lstbandejadesemb);
                            ListaData.setAdapter(new clsDesembolsoAdapter(getApplicationContext(),ArrDesem));

                            ListaData = (ListView)findViewById(R.id.lstbandejadesemb);
                            ListaData.setOnItemClickListener(bandejadesembolso.this);

                        }
                    }
                    else{
                        CargaSolicitudes();
                        ListView ListaData = (ListView)findViewById(R.id.lstbandejadesemb);
                        ListaData.setAdapter(new clsDesembolsoAdapter(getApplicationContext(),ArrDesem));

                        ListaData = (ListView)findViewById(R.id.lstbandejadesemb);
                        ListaData.setOnItemClickListener(bandejadesembolso.this);

                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(bandejadesembolso.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(bandejadesembolso.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

}
