package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;

import retrofit2.Call;
import retrofit2.Callback;

public class cambiotasa extends AppCompatActivity {
    public ClaseGlobal G;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    EditText txtdni;
    Button cmdbuscar;
    TextView lblcliente;
    TextView lblcredito;
    TextView lbltasa;
    EditText txtnuevatasa;
    Button cmdregistra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambiotasa);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        txtdni = (EditText) findViewById(R.id.txtdni);
        cmdbuscar = (Button) findViewById(R.id.cmdbuscar);
        lblcliente = (TextView) findViewById(R.id.lblcliente);
        lblcredito = (TextView) findViewById(R.id.lblcredito);
        lbltasa = (TextView) findViewById(R.id.lbltasa);
        txtnuevatasa = (EditText) findViewById(R.id.txtnuevatasa);
        cmdregistra = (Button) findViewById(R.id.cmdregistra);


        ValidaUsuario("5");

        cmdbuscar.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                RecuperaDatostasa();

            }
        });

        cmdregistra.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                RegistraDatostasa();

            }
        });

    }

    public void RecuperaDatostasa(){

        if(txtdni.getText().toString().trim().length()!=8){
            Toast.makeText(this,"Numero de DNI Incorrecto",Toast.LENGTH_SHORT).show();
            return;
        }

        int i;

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=92;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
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
                    DecimalFormat D=new DecimalFormat("###,###.00");

                    lblcliente.setText(oNegResp.cCliente);
                    lblcredito.setText(String.valueOf(oNegResp.nCodCred));
                    lbltasa.setText(D.format(oNegResp.nTasaComp));
                    txtnuevatasa.setText("");

                }else{
                    AlertDialog.Builder builder = new AlertDialog.Builder(cambiotasa.this);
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

                    Toast.makeText(cambiotasa.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(cambiotasa.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(cambiotasa.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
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

    public void RegistraDatostasa(){
        DecimalFormat D=new DecimalFormat("###,###.00");

        if(!isNumeric(txtnuevatasa.getText().toString())){
            Toast.makeText(cambiotasa.this,"Valor de Nueva Tasa Incorrecto",Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            if(D.parse(txtnuevatasa.getText().toString()).doubleValue()<=0 ){
                Toast.makeText(cambiotasa.this,"Valor de Nueva Tasa Incorrecto",Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (ParseException e) {
            Toast.makeText(cambiotasa.this,"Valor de Nueva Tasa Incorrecto",Toast.LENGTH_SHORT).show();
            e.printStackTrace();
            return;
        }

        int i;
        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=93;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        try {
            CC.nTasa=D.parse(txtnuevatasa.getText().toString()).doubleValue();
            CC.nCodcred=D.parse(lblcredito.getText().toString()).intValue();
        } catch (ParseException e) {
            Toast.makeText(this,"Ocurrió un Error",Toast.LENGTH_SHORT).show();
            e.printStackTrace();
            return;
        }


        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    AlertDialog.Builder builder = new AlertDialog.Builder(cambiotasa.this);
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
                    AlertDialog.Builder builder = new AlertDialog.Builder(cambiotasa.this);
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

                    Toast.makeText(cambiotasa.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(cambiotasa.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(cambiotasa.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });



    }

    public void CerrarVentana(){
        this.finish();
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


}
