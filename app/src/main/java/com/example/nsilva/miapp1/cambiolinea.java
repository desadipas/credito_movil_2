package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class cambiolinea extends AppCompatActivity {
    public ClaseGlobal G;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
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
        setContentView(R.layout.activity_cambiolinea);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario("5");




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


    public void CargaDatosLinea(View v){
        int i;

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=58;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        EditText txtdni = (EditText)findViewById(R.id.txtdni);
        CC.cDoc=txtdni.getText().toString().trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    TextView txtmontolinea = (TextView)findViewById(R.id.txtmontolinea);
                    txtmontolinea.setText(oNegResp.oDatosActLinea.nLineaCredito);
                    EditText txtNuevoMontoLinea = (EditText)findViewById(R.id.txtNuevoMontoLinea);
                    txtNuevoMontoLinea.setText(oNegResp.oDatosActLinea.nLineaCredito);

                    TextView txtnumcuotas = (TextView)findViewById(R.id.txtnumcuotas);
                    txtnumcuotas.setText(oNegResp.oDatosActLinea.nCuotasMax);
                    EditText txtnuevonumcuotas = (EditText)findViewById(R.id.txtnuevonumcuotas);
                    txtnuevonumcuotas.setText(oNegResp.oDatosActLinea.nCuotasMax);


                }else{
                    AlertDialog.Builder builder = new AlertDialog.Builder(cambiolinea.this);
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


                if (t instanceof IOException){

                    Toast.makeText(cambiolinea.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(cambiolinea.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(cambiolinea.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });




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


    public boolean ValidaDatos(){

        EditText txtdni = (EditText)findViewById(R.id.txtdni);
        EditText txtNuevoMontoLinea = (EditText)findViewById(R.id.txtNuevoMontoLinea);
        EditText txtnuevonumcuotas = (EditText)findViewById(R.id.txtnuevonumcuotas);

        if (txtdni.getText().toString().trim().length()!=8){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Longitud de Documento Incorrecto")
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
            return false;
        }


        if (!isNumeric(txtnuevonumcuotas.getText().toString())  ){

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
            return false;
        }

        if (!isNumeric(txtNuevoMontoLinea.getText().toString())  ){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Linea Incorrecto")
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
            return false;
        }

        return true;

    }

    public void CerrarVentana(){
        this.finish();
    }

    public void ActualizaDatosLinea(View v){

        if (!ValidaDatos()){
            return;
        }

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=57;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        EditText txtdni = (EditText)findViewById(R.id.txtdni);
        EditText txtNuevoMontoLinea = (EditText)findViewById(R.id.txtNuevoMontoLinea);
        EditText txtnuevonumcuotas = (EditText)findViewById(R.id.txtnuevonumcuotas);

        CC.oActLinea=new clsActLinea();
        CC.oActLinea.psDNI=txtdni.getText().toString().trim();
        CC.oActLinea.psMontoLinea=txtNuevoMontoLinea.getText().toString().trim();
        CC.oActLinea.psNumCuotas= txtnuevonumcuotas.getText().toString().trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    AlertDialog.Builder builder = new AlertDialog.Builder(cambiolinea.this);
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            CerrarVentana();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();


                }else{
                    AlertDialog.Builder builder = new AlertDialog.Builder(cambiolinea.this);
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


                if (t instanceof IOException){

                    Toast.makeText(cambiolinea.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(cambiolinea.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(cambiolinea.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });


    }


}
