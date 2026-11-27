package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class offsolicitudcredito extends AppCompatActivity {

    EditText txtdni;
    Button cmdbuscar;
    TextView lbldni;
    TextView lblcliente;
    TextView lblcodage;
    TextView lblcodcred;
    TextView lblsaldo;
    EditText txtprestamo;
    EditText txtnumcuotas;
    Button cmdcalcular;
    TextView lblmontocuota;
    Button cmdactualizarpersona;
    Button cmdactualizarnegocio;
    Button cmdregistrarsol;

    public ClaseGlobal G;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offsolicitudcredito);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");


        txtdni= (EditText) findViewById(R.id.txtdni);
        cmdbuscar= (Button) findViewById(R.id.cmdbuscar);
        lbldni= (TextView) findViewById(R.id.lbldni);
        lblcliente= (TextView) findViewById(R.id.lblcliente);
        lblcodage= (TextView) findViewById(R.id.lblcodage);
        lblcodcred= (TextView) findViewById(R.id.lblcodcred);
        lblsaldo= (TextView) findViewById(R.id.lblsaldo);
        txtprestamo= (EditText) findViewById(R.id.txtprestamo);
        txtnumcuotas= (EditText) findViewById(R.id.txtnumcuotas);
        cmdcalcular= (Button) findViewById(R.id.cmdcalcular);
        lblmontocuota= (TextView) findViewById(R.id.lblmontocuota);
        cmdactualizarpersona= (Button) findViewById(R.id.cmdactualizarpersona);
        cmdactualizarnegocio= (Button) findViewById(R.id.cmdactualizarnegocio);
        cmdregistrarsol= (Button) findViewById(R.id.cmdregistrarsol);

        ValidaUsuario();

    }

    public void ValidaUsuario(){
        //Validar online en caso el usuario ya no exista eliminar todas las tablas

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=22;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();


                if (oNegResp.nExisteUsuario==0){
                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(offsolicitudcredito.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    offsolicitudcredito.this.finish();
                    Toast.makeText(offsolicitudcredito.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("1",offsolicitudcredito.this);
                    if (R.compareTo("1")!=0){
                        offsolicitudcredito.this.finish();
                        Toast.makeText(offsolicitudcredito.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("1",offsolicitudcredito.this);
                    if (R.compareTo("1")!=0){
                        offsolicitudcredito.this.finish();
                        Toast.makeText(offsolicitudcredito.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(offsolicitudcredito.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(offsolicitudcredito.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    public void CalculaCuota(View v){
        Double nMontoCuota;
        nMontoCuota=G.MontoCuota_2(Double.valueOf(txtprestamo.getText().toString()), Integer.valueOf(txtnumcuotas.getText().toString()),0.0,1,G.GetTarifario(),4,30);
        lblmontocuota.setText(String.valueOf(nMontoCuota));


    }

}
