package com.example.nsilva.miapp1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class BandejaCanceladosHoy extends AppCompatActivity {
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    public ClaseGlobal G;
    RecyclerView lstcancelados;
    public ArrayList<clsLstCancelados> ArrCanc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandeja_cancelados_hoy);

        lstcancelados=(RecyclerView) findViewById(R.id.lstcancelados);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        RecuperaDatosBandejaVerificacion();
    }


    public void RecuperaDatosBandejaVerificacion(){

        restService= new RestService();
        CC= new inNegocio();

        List<eVerificacionCliente> oBDVerificacionCliente;



        CC.nSolicitud=142;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;
                int i;
                clsLstCancelados oCanc;

                if (BandejaCanceladosHoy.this.pd != null) {
                    BandejaCanceladosHoy.this.pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    if(oNegResp.oBandejaCancelados.size()>0){



                        ArrCanc=new ArrayList<>();

                        for (i=0;i<=oNegResp.oBandejaCancelados.size()-1;i++){
                            oCanc=new clsLstCancelados();

                            oCanc.nDiasAtraso=oNegResp.oBandejaCancelados.get(i).nDiasAtraso ;
                            oCanc.ncodcred=oNegResp.oBandejaCancelados.get(i).ncodcred ;
                            oCanc.cCliente=oNegResp.oBandejaCancelados.get(i).cCliente ;
                            oCanc.cDoc=oNegResp.oBandejaCancelados.get(i).cDoc ;
                            oCanc.cDireccion=oNegResp.oBandejaCancelados.get(i).cDireccion ;
                            oCanc.cMovil1=oNegResp.oBandejaCancelados.get(i).cMovil1 ;
                            oCanc.dFecha=oNegResp.oBandejaCancelados.get(i).dFecha ;
                            oCanc.nDiasAtraso=oNegResp.oBandejaCancelados.get(i).nDiasAtraso ;
                            oCanc.nPrestamo=oNegResp.oBandejaCancelados.get(i).nPrestamo ;

                            ArrCanc.add(oCanc);

                        }
                        lstcancelados.setHasFixedSize(true);
                        lstcancelados.setLayoutManager(new LinearLayoutManager(BandejaCanceladosHoy.this));
                        lstcancelados.setAdapter(new clsAdapterCanceladosHoy(ArrCanc));
                    }
                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (BandejaCanceladosHoy.this.pd != null) {
                    BandejaCanceladosHoy.this.pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(BandejaCanceladosHoy.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(BandejaCanceladosHoy.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

}
