package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class actualizadirecciones extends AppCompatActivity {
    public ClaseGlobal G;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


    EditText txtdni;
    Button cmdbuscar;
    TextView lbldirecdomic;
    TextView lbldirecneg;
    Switch swactualizadomic;
    EditText txtdirecdomic;
    Switch swactualizaneg;
    CheckBox chkmismadirec;
    EditText txtdirecneg;
    Button cmdactualizar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actualizadirecciones);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        txtdni=(EditText) findViewById(R.id.txtdni);
        cmdbuscar=(Button) findViewById(R.id.cmdbuscar);
        lbldirecdomic=(TextView) findViewById(R.id.lbldirecdomic);
        lbldirecneg=(TextView) findViewById(R.id.lbldirecneg);
        swactualizadomic=(Switch) findViewById(R.id.swactualizadomic);
        txtdirecdomic=(EditText) findViewById(R.id.txtdirecdomic);
        swactualizaneg=(Switch) findViewById(R.id.swactualizaneg);
        chkmismadirec=(CheckBox) findViewById(R.id.chkmismadirec);
        txtdirecneg=(EditText) findViewById(R.id.txtdirecneg);
        cmdactualizar=(Button) findViewById(R.id.cmdactualizar);

        cmdbuscar.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                if(txtdni.getText().toString().trim().length()==0 || txtdni.getText().toString().trim().length()!=8){
                    Toast.makeText(actualizadirecciones.this,"DNI Incorrecto",Toast.LENGTH_SHORT).show();
                    return;
                }

                BuscaDatos();

            }
        });

        chkmismadirec.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView,boolean isChecked) {
                txtdirecneg.setText(txtdirecdomic.getText().toString());
            }
        }
        );

        cmdactualizar.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                RegistrarDatos();

            }
        });

        ValidaUsuario("4");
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
                    if (oNegResp.nResultado==2 ){
                        Toast.makeText(actualizadirecciones.this , S, Toast.LENGTH_LONG).show();
                        finish();
                    }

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

    public void BuscaDatos(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=87;
        CC.sToken="";
        CC.cDoc=txtdni.getText().toString().trim();
        CC.sCodUsu=G.GetUser();
        CC.nCodAge=Integer.valueOf(G.sCodAge);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();
                if(oNegResp.nResultado==1) {
                    lbldirecdomic.setText(oNegResp.cDireccionDomicilio);
                    lbldirecneg.setText(oNegResp.cDireccionNegocio);
                    cmdactualizar.setEnabled(true);
                }else{
                    Toast.makeText(actualizadirecciones.this,"Cliente NO ENCONTRADO",Toast.LENGTH_SHORT).show();
                    cmdactualizar.setEnabled(false);
                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(actualizadirecciones.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(actualizadirecciones.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(actualizadirecciones.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });


    }

    public void RegistrarDatos(){

        cmdactualizar.setEnabled(false);

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=88;
        CC.sToken="";
        CC.cDoc=txtdni.getText().toString().trim();
        CC.sCodUsu=G.GetUser();
        CC.nCodAge=Integer.valueOf(G.sCodAge);
        CC.cDireccionDomicilio=txtdirecdomic.getText().toString().toUpperCase();
        CC.cDireccionNegocio=txtdirecneg.getText().toString().toUpperCase();
        if (swactualizadomic.isChecked()){
            CC.nCambiaDireccionDomicilio=1;
        }else{
            CC.nCambiaDireccionDomicilio=0;
        }
        if (swactualizaneg.isChecked()){
            CC.nCambiaDireccionNegocio=1;
        }else{
            CC.nCambiaDireccionNegocio=0;
        }

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();
                if(oNegResp.nResultado==1) {
                    Toast.makeText(actualizadirecciones.this,S,Toast.LENGTH_SHORT).show();

                }else{
                    Toast.makeText(actualizadirecciones.this,S,Toast.LENGTH_SHORT).show();
                    cmdactualizar.setEnabled(true);
                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(actualizadirecciones.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(actualizadirecciones.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(actualizadirecciones.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });


    }
}
