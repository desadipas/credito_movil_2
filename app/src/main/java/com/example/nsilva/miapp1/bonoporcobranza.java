package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class bonoporcobranza extends AppCompatActivity {
    public ClaseGlobal G;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    TextView txtmontocobranza;
    TextView txtbonomes;
    RecyclerView lstlistabonoxcob;

    TextView txtporccomi;
    TextView txtmorafinmes;
    TextView txtincremora;
    TextView txtmoractual;

    TextView txtsaldofinmes;
    TextView txtsaldohoy;
    TextView txtsaldovencfinmes;
    TextView txtsaldovenchoy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bonoporcobranza);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        txtmontocobranza=(TextView) findViewById(R.id.txtmontocobranza);
        txtbonomes=(TextView) findViewById(R.id.txtbonomes);
        lstlistabonoxcob=(RecyclerView) findViewById(R.id.lstlistabonoxcob);
        txtporccomi=(TextView) findViewById(R.id.txtporccomi);
        txtmorafinmes=(TextView) findViewById(R.id.txtmorafinmes);
        txtincremora=(TextView) findViewById(R.id.txtincremora);
        txtmoractual=(TextView) findViewById(R.id.txtmoractual);

        txtsaldofinmes=(TextView) findViewById(R.id.txtsaldofinmes);
        txtsaldohoy=(TextView) findViewById(R.id.txtsaldohoy);
        txtsaldovencfinmes=(TextView) findViewById(R.id.txtsaldovencfinmes);
        txtsaldovenchoy=(TextView) findViewById(R.id.txtsaldovenchoy);


        RecuperaBonoXCobranza();

    }

    public void RecuperaBonoXCobranza(){

        txtmontocobranza.setText("0.00");
        txtbonomes.setText("0.00");

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=48;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                SimpleDateFormat simpleDateFormat;
                simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");

                DecimalFormat numberFormat = new DecimalFormat("#.00");

                S=response.body().sRespuesta;
                oNegResp=response.body();


                if(oNegResp.nResultado==1){

                    if (oNegResp.oBonosXCobranza!=null) {
                        if (oNegResp.oBonosXCobranza.size()>0) {
                            RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstlistabonoxcob);
                            ListaData.setHasFixedSize(true);
                            ListaData.setLayoutManager(new LinearLayoutManager(bonoporcobranza.this));
                            ListaData.setAdapter(new clsAdapterItemBonoCobranza(oNegResp.oBonosXCobranza));

                            int i;
                            Double nMonto;
                            Double nBono;
                            nMonto = 0.0;
                            nBono = 0.0;
                            for (i = 0; i <= oNegResp.oBonosXCobranza.size() - 1; i++) {
                                nMonto = nMonto + oNegResp.oBonosXCobranza.get(i).nMontoCobrado;
                                nBono = nBono + oNegResp.oBonosXCobranza.get(i).nBonoGenerado;

                            }

                            txtmontocobranza.setText(numberFormat.format(nMonto));
                            txtbonomes.setText(numberFormat.format(nBono));

                            txtporccomi.setText(String.valueOf(oNegResp.nPorcComision));
                            txtmorafinmes.setText(String.valueOf(oNegResp.nMoraAnt));
                            txtincremora.setText(String.valueOf(oNegResp.nIncreMora));
                            txtmoractual.setText(String.valueOf(oNegResp.nMorahoy));
                            DecimalFormat D;
                            D=new DecimalFormat("###,###.00");
                            txtsaldofinmes.setText(D.format(oNegResp.nSaldoFinMes));
                            txtsaldohoy.setText(D.format(oNegResp.nSaldoHoy));
                            txtsaldovencfinmes.setText(D.format(oNegResp.nSaldoVencidoFinMes));
                            txtsaldovenchoy.setText(D.format(oNegResp.nSaldoVencidoHoy));

                            if(oNegResp.nSaldoHoy<oNegResp.nSaldoFinMes){
                                txtsaldohoy.setTextColor(Color.RED);

                            }
                        }
                    }

                }else{
                    AlertDialog.Builder dialog = new AlertDialog.Builder(bonoporcobranza.this);
                    dialog.setTitle("Aviso")
                            .setMessage(S)
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                                    return;
                                }
                            });
                    dialog.show();
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(bonoporcobranza.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(bonoporcobranza.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }



}
