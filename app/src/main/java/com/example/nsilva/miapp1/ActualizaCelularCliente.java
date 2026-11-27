package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class ActualizaCelularCliente extends AppCompatActivity {

    public ClaseGlobal G;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    EditText txtdni;
    Button cmdbuscar;
    TextView lblcelular;
    EditText txtcelular;
    Button cmdactualizar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actualiza_celular_cliente);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        txtdni=(EditText) findViewById(R.id.txtdni);
        cmdbuscar=(Button) findViewById(R.id.cmdbuscar);
        lblcelular=(TextView) findViewById(R.id.lblcelular);
        txtcelular=(EditText) findViewById(R.id.txtcelular);
        cmdactualizar=(Button) findViewById(R.id.cmdactualizar);

        cmdbuscar.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                if(txtdni.getText().toString().trim().length()==0 || txtdni.getText().toString().trim().length()!=8){
                    Toast.makeText(ActualizaCelularCliente.this,"DNI Incorrecto",Toast.LENGTH_SHORT).show();
                    return;
                }

                RecuperaCelularCliente();

            }
        });

        cmdactualizar.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                if(txtdni.getText().toString().trim().length()==0 || txtdni.getText().toString().trim().length()!=8){
                    Toast.makeText(ActualizaCelularCliente.this,"DNI Incorrecto",Toast.LENGTH_SHORT).show();
                    return;
                }

                RegistrarDatos();

            }
        });

    }

    public void RecuperaCelularCliente(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=90;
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
                    lblcelular.setText(oNegResp.cMovil1);

                }else{
                    Toast.makeText(ActualizaCelularCliente.this,"Cliente NO ENCONTRADO",Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(ActualizaCelularCliente.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(ActualizaCelularCliente.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(ActualizaCelularCliente.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });

    }


    public void RegistrarDatos(){

        if(txtcelular.getText().toString().trim().length()==0 || txtcelular.getText().toString().trim().length()!=9 ){
            Toast.makeText(ActualizaCelularCliente.this,"Numero de Celular Incorrecto",Toast.LENGTH_SHORT).show();
            return;
        }

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=91;
        CC.sToken="";
        CC.cDoc=txtdni.getText().toString().trim();
        CC.sCodUsu=G.GetUser();
        CC.nCodAge=Integer.valueOf(G.sCodAge);
        CC.cMovil1=txtcelular.getText().toString().trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();
                if(oNegResp.nResultado==1) {
                    Toast.makeText(ActualizaCelularCliente.this,S,Toast.LENGTH_SHORT).show();

                }else{
                    Toast.makeText(ActualizaCelularCliente.this,S,Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(ActualizaCelularCliente.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(ActualizaCelularCliente.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(ActualizaCelularCliente.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });


    }

}
