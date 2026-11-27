package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class HabilitarCierreIMEI extends AppCompatActivity {

    EditText txtusuario;
    Switch swcambiocelular;
    Switch swanulacierre;
    Switch swcerrarusuario;
    Button cmdregistrar;

    public ClaseGlobal G;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habilitar_cierre_i_m_e_i);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        txtusuario=(EditText) findViewById(R.id.txtusuario);
        swcambiocelular=(Switch) findViewById(R.id.swcambiocelular);
        swanulacierre=(Switch) findViewById(R.id.swanulacierre);
        swcerrarusuario=(Switch) findViewById(R.id.swcerrarusuario);
        cmdregistrar=(Button) findViewById(R.id.cmdregistrar);

        cmdregistrar.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                RegistrarDatos();
            }
        });


    }

    public void RegistrarDatos(){

        if(txtusuario.getText().toString().trim().length()==0){
            Toast.makeText(HabilitarCierreIMEI.this,"CODIGO DE USUARIO NO PUEDE ESTAR VACIO",Toast.LENGTH_SHORT).show();
            return;
        }


        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=89;
        CC.sToken="";
        CC.sCodUsu=txtusuario.getText().toString();
        CC.nCodAge=Integer.valueOf(G.sCodAge);
        if (swanulacierre.isChecked()){
            CC.nAnulaCierre=1;
        }else{
            CC.nAnulaCierre=0;
        }
        if (swcambiocelular.isChecked()){
            CC.nResetIMEI=1;
        }else{
            CC.nResetIMEI=0;
        }
        if (swcerrarusuario.isChecked()){
            CC.nCierraOperacionesUsu=1;
        }else{
            CC.nCierraOperacionesUsu=0;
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
                    Toast.makeText(HabilitarCierreIMEI.this,S,Toast.LENGTH_SHORT).show();

                }else{
                    Toast.makeText(HabilitarCierreIMEI.this,S,Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(HabilitarCierreIMEI.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(HabilitarCierreIMEI.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(HabilitarCierreIMEI.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

            }
        });


    }

}
