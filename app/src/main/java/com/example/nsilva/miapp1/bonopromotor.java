package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class bonopromotor extends AppCompatActivity {
    public ClaseGlobal G;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    TextView txtmeta;
    TextView txtdesembolso;
    TextView txtcomision;
    RecyclerView lstdesembolsos;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bonopromotor);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        txtmeta=(TextView) findViewById(R.id.txtmeta);
        txtdesembolso=(TextView) findViewById(R.id.txtdesembolso);
        txtcomision=(TextView) findViewById(R.id.txtcomision);
        lstdesembolsos=(RecyclerView) findViewById(R.id.lstdesembolsos);

        RecuperaColocaciones();

    }

    public void RecuperaColocaciones(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=67;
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

                if (oNegResp.nResultado==1){

                    if(oNegResp.oBonosXColocacion!=null){
                        if(oNegResp.oBonosXColocacion.size()>0){


                            lstdesembolsos.setHasFixedSize(true);
                            lstdesembolsos.setLayoutManager(new LinearLayoutManager(bonopromotor.this));
                            lstdesembolsos.setAdapter(new clsAdapterItemBonoColocacion(oNegResp.oBonosXColocacion));

                            DecimalFormat numberFormat=new DecimalFormat("######,###.##");

                            txtmeta.setText(numberFormat.format(oNegResp.oBonosXColocacion.get(0).nMeta));
                            txtdesembolso.setText(numberFormat.format(oNegResp.oBonosXColocacion.get(0).nMontoAcumulado));
                            txtcomision.setText(numberFormat.format(oNegResp.oBonosXColocacion.get(0).nComision));


                        }

                    }

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){


                    Toast.makeText(getApplicationContext(),"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(getApplicationContext(),t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }


}
