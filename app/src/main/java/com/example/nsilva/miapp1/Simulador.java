package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eTarifarioAgencia;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class Simulador extends AppCompatActivity {
    public ClaseGlobal G;
    public String sTasa;
    public String sPrestamo;
    public String sCuotas;
    public List<String> ArrTiposLab;

    AppDatabas appDatabase;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;
    private ProgressDialog pd = null;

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
        setContentView(R.layout.activity_simulador);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("0");

        sTasa="23.00";
        List<eTarifarioAgencia> T;
        appDatabase = AppDatabas.getIntance(this);
        T=appDatabase.GetTarifarioagenciaDAO().ListaTarifario(Integer.valueOf(G.sCodAge),3);
        if(T!=null){
            if(T.size()>0){
                sTasa=String.valueOf(T.get(0).nTasaComp);
            }
        }
        CargaProductos();

    }

    public void CargaProductos(){



        appDatabase = AppDatabas.getIntance(this);
        List<eCatalogocodigos> Cat;
        Cat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1019,"1019");

        ArrayList ArrTiposFotos=new ArrayList<>();

        Integer i;
        for (i=0;i<=Cat.size()-1;i++){

            ArrTiposFotos.add(String.format("%1$-100s",Cat.get(i).cDescripcion)+Cat.get(i).cValor);
        }

        Spinner spData = (Spinner)findViewById(R.id.cboTipoprod);
        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrTiposFotos);
        spData.setAdapter(adapter);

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

    public void RecuperaCuotaSimulada(View view){



        final String Metodo = "MontoCuotaPorProd";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/MontoCuotaPorProd";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);
            sPrestamo=txtData.getText().toString();
            if (isNumeric(sPrestamo)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Prestamo Incorrecto")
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
                txtData.requestFocus();
                return;
            }

            request.addProperty("pnPrestamo",sPrestamo ); // Paso parametros al WS

            txtData = (EditText) findViewById(R.id.TxtNumCuotas);
            sCuotas=txtData.getText().toString();
            if (isNumeric(sCuotas)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Cuotas Incorrecto")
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
                txtData.requestFocus();
                return;
            }

            String sProd;
            Spinner spTipoLab = (Spinner)findViewById(R.id.cboTipoprod);
            sProd=spTipoLab.getSelectedItem().toString();
            String psPlazo;

            if (Integer.parseInt(sCuotas)!=1 && sProd.compareTo("CONSUMO")==0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Para Consumo Numero de Cuotas deb ser 1")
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
                txtData.requestFocus();
                return;
            }


            if (sProd.compareTo("MICROCREDITO")==0){
                sProd="3";
                sTasa="16.30";
                psPlazo="1";
            }else{
                sProd="4";
                sTasa="16.00";
                psPlazo="30";
            }

            request.addProperty("pnCuotas", sCuotas); // Paso parametros al WS

            request.addProperty("pnTasa", sTasa); // Paso parametros al WS
            request.addProperty("pnTipoPlazo", "1"); // Paso parametros al WS
            request.addProperty("psTipoTarifario", G.GetTarifario()); // Paso parametros al WS
            request.addProperty("psProd", sProd); // Paso parametros al WS


            request.addProperty("pnPlazo", psPlazo); // Paso parametros al WS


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

            //sCodEval=obj1.getProperty(0).toString();
            TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
            lblData2.setText(obj1.getProperty(0).toString());


        } catch (Exception e) {
            Toast.makeText(getBaseContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }

    }

    public void RecuperaCuotaSimulada2(){



        try {


            EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);
            sPrestamo=txtData.getText().toString();
            if (isNumeric(sPrestamo)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Prestamo Incorrecto")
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
                txtData.requestFocus();
                return;
            }


            txtData = (EditText) findViewById(R.id.TxtNumCuotas);
            sCuotas=txtData.getText().toString();
            if (isNumeric(sCuotas)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Cuotas Incorrecto")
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
                txtData.requestFocus();
                return;
            }

            int nProd;
            Spinner spData = (Spinner)findViewById(R.id.cboTipoprod);
            nProd=Integer.valueOf(spData.getSelectedItem().toString().trim().substring(spData.getSelectedItem().toString().trim().length()-5,spData.getSelectedItem().toString().trim().length()).trim());

            sTasa="23.00";
            List<eTarifarioAgencia> T;
            appDatabase = AppDatabas.getIntance(this);
            T=appDatabase.GetTarifarioagenciaDAO().ListaTarifario(Integer.valueOf(G.sCodAge),nProd);
            if(T!=null){
                if(T.size()>0){
                    sTasa=String.valueOf(T.get(0).nTasaComp);
                }
            }

            Double nMontoCuota;
            DecimalFormat df = new DecimalFormat("#.##");
            if (nProd==3){
                nMontoCuota=G.MontoCuota_2(Double.valueOf(sPrestamo),Integer.valueOf(sCuotas),Double.valueOf(sTasa),1,G.GetTarifario(),nProd,1);
            }else{
                nMontoCuota=G.MontoCuota_2(Double.valueOf(sPrestamo),Integer.valueOf(sCuotas),Double.valueOf(sTasa),1,G.GetTarifario(),nProd,30);
            }
            nMontoCuota=Double.valueOf(df.format(nMontoCuota));
            //sCodEval=obj1.getProperty(0).toString();
            TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
            lblData2.setText(String.valueOf(df.format(nMontoCuota)));


        } catch (Exception e) {
            Toast.makeText(getBaseContext(), e.getMessage(), Toast.LENGTH_LONG).show();

        }

    }


    public void RecuperaCuotaONLINE(View v){

        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=41;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.nCodAge=Integer.valueOf(G.sCodAge);

        int nProd;
        Spinner spData = (Spinner)findViewById(R.id.cboTipoprod);
        nProd=Integer.valueOf(spData.getSelectedItem().toString().trim().substring(spData.getSelectedItem().toString().trim().length()-5,spData.getSelectedItem().toString().trim().length()).trim());
        CC_Pagos.nProd=nProd;

        EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);
        sPrestamo=txtData.getText().toString();
        if (isNumeric(sPrestamo)==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo Incorrecto")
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
            txtData.requestFocus();
            return;
        }
        CC_Pagos.nPrestamo=Double.parseDouble(sPrestamo);

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        sCuotas=txtData.getText().toString();
        if (isNumeric(sCuotas)==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas Incorrecto")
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
            txtData.requestFocus();
            return;
        }
        CC_Pagos.nCuotas=Integer.valueOf(sCuotas);
        CC_Pagos.cCodCat="C";

        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
                lblData2.setText(oNegResp_Pagos.sRespuesta);



            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(Simulador.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(Simulador.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(Simulador.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

                //RecuperaCuotaSimulada2();

            }
        });

    }


}
