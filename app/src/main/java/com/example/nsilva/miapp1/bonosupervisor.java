package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class bonosupervisor extends AppCompatActivity {
    public ClaseGlobal G;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    TextView txtsaldofinmes;
    TextView txtsaldovencidofinmes;
    TextView txtmorafinmes;

    TextView txtsaldohoy;
    TextView txtsaldovencidohoy;
    TextView txtmorahoy;

    TextView txtcrecmora;
    TextView txtbono;

    TextView txtmetamarzo;
    TextView txtrecuperadomarzo;
    TextView txtbonomarzo;

    RecyclerView lstvencidos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bonosupervisor);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        txtmetamarzo=(TextView) findViewById(R.id.txtmetamarzo);
        txtmetamarzo.setText("");
        txtrecuperadomarzo=(TextView) findViewById(R.id.txtrecuperadomarzo);
        txtrecuperadomarzo.setText("");
        txtbonomarzo=(TextView) findViewById(R.id.txtbonomarzo);
        txtbonomarzo.setText("");

        txtsaldofinmes=(TextView) findViewById(R.id.txtsaldofinmes);
        txtsaldofinmes.setText("");
        txtsaldovencidofinmes=(TextView) findViewById(R.id.txtsaldovencidofinmes);
        txtsaldovencidofinmes.setText("");
        txtmorafinmes=(TextView) findViewById(R.id.txtmorafinmes);
        txtmorafinmes.setText("");
        txtsaldohoy=(TextView) findViewById(R.id.txtsaldohoy);
        txtsaldohoy.setText("");
        txtsaldovencidohoy=(TextView) findViewById(R.id.txtsaldovencidohoy);
        txtsaldovencidohoy.setText("");
        txtmorahoy=(TextView) findViewById(R.id.txtmorahoy);
        txtmorahoy.setText("");
        txtcrecmora=(TextView) findViewById(R.id.txtcrecmora);
        txtcrecmora.setText("");
        txtbono=(TextView) findViewById(R.id.txtbono);
        txtbono.setText("");

        lstvencidos=(RecyclerView) findViewById(R.id.lstvencidos);

        RecuperaBonoSupervisor();

    }

    public void RecuperaBonoSupervisor(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=80;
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

                    if(oNegResp.oDatosBonoSupvervisor!=null){


                        lstvencidos.setHasFixedSize(true);
                        lstvencidos.setLayoutManager(new LinearLayoutManager(bonosupervisor.this));
                        lstvencidos.setAdapter(new clsAdapterBonosupervisor(oNegResp.oDatosBonoSupvervisor.oCreditosVencidosNuevos));

                        DecimalFormat numberFormat=new DecimalFormat("######,###.##");

                        txtsaldofinmes.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nSaldoFinMes));
                        txtsaldovencidofinmes.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nSaldoVencidoFinMes));
                        txtmorafinmes.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nMoraFinMes));
                        txtsaldohoy.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nSaldoHoy));
                        txtsaldovencidohoy.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nSaldoVencidoHoy));
                        txtmorahoy.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nMoraHoy));
                        txtcrecmora.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nDiferencia));
                        txtbono.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nBono));
                        txtmetamarzo.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nMetaCarMarzo));
                        txtrecuperadomarzo.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nRecupMarzo));
                        txtbonomarzo.setText(numberFormat.format(oNegResp.oDatosBonoSupvervisor.nBonoCarMarzo));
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
