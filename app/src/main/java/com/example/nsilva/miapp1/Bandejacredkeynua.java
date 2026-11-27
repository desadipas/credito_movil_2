package com.example.nsilva.miapp1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsDesembolsoNuevo;
import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class Bandejacredkeynua extends AppCompatActivity {

    public ClaseGlobal G;
    public clsDesembolso oDesem;
    public ArrayList<clsCredKeynua> ArrCredKeynua;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandejacredkeynua);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        RecuperaBandejaDesembolsos();
    }

    public void RecuperaBandejaDesembolsos(){


        restService= new RestService();
        CC= new inNegocio();
        CC.nSolicitud=141;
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

                    if(oNegResp.oCredKeynua!=null){
                        if(oNegResp.oCredKeynua.size()>0){

                            ListView ListaData = (ListView)findViewById(R.id.lstbandejakeynua);
                            ListaData.setAdapter(new clsCredKeynuaAdapter(getApplicationContext(),oNegResp.oCredKeynua));
                        }
                    }

                    Toast.makeText(Bandejacredkeynua.this,S,Toast.LENGTH_SHORT).show();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(Bandejacredkeynua.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(Bandejacredkeynua.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

}
