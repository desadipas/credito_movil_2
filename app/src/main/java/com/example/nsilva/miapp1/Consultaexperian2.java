package com.example.nsilva.miapp1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsExperian;
import com.example.nsilva.miapp1.entidad.clsExperianEntDet;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;

public class Consultaexperian2 extends AppCompatActivity {
    public ClaseGlobal G;
    RecyclerView lstentidades;
    TextView txtdni;
    TextView txtnombres;
    TextView txtscore;
    TextView txtnivscore;
    TextView txtcalificacion;
    TextView txtsemaforo;
    TextView txtnument;
    TextView txtdeudatotal;
    TextView txtcapacPago;
    TextView txtresultado;

    ArrayList<clsExperianEntDet> oListaEntidades ;
    clsExperianEntDet oItem;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    public String sDoc;
    int j;
    Date dFechaProc;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consultaexperian2);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDoc= (String) getIntent().getExtras().getSerializable("sDoc");


        lstentidades=(RecyclerView) findViewById(R.id.lstentidades);
        txtdni=(TextView) findViewById(R.id.txtdni);
        txtnombres=(TextView) findViewById(R.id.txtnombres);
        txtscore=(TextView) findViewById(R.id.txtscore);
        txtnivscore=(TextView) findViewById(R.id.txtnivscore);
        txtcalificacion=(TextView) findViewById(R.id.txtcalificacion);
        txtsemaforo=(TextView) findViewById(R.id.txtsemaforo);
        txtnument=(TextView) findViewById(R.id.txtnument);
        txtdeudatotal=(TextView) findViewById(R.id.txtdeudatotal);
        txtcapacPago=(TextView) findViewById(R.id.txtcapacPago);
        txtresultado=(TextView) findViewById(R.id.txtresultado);



        RecuperaDatos();


    }

    public void RecuperaDatos(){
        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=143;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.cDoc=sDoc;

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                if (Consultaexperian2.this.pd != null) {
                    Consultaexperian2.this.pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    if(oNegResp.oBandejaExperian!=null){
                        if(oNegResp.oBandejaExperian.size()>0){

                            txtdni.setText(oNegResp.oBandejaExperian.get(0).cDoc);
                            txtnombres.setText(oNegResp.oBandejaExperian.get(0).cNomApe);
                            txtscore.setText(String.valueOf(oNegResp.oBandejaExperian.get(0).nScore));
                            txtnivscore.setText(oNegResp.oBandejaExperian.get(0).cNivScore);
                            txtcalificacion.setText(oNegResp.oBandejaExperian.get(0).cCalif);
                            txtsemaforo.setText(oNegResp.oBandejaExperian.get(0).cSemaforo);
                            txtnument.setText(String.valueOf(oNegResp.oBandejaExperian.get(0).nNumEnt));
                            DecimalFormat df2 = new DecimalFormat("#,##0.00", new DecimalFormatSymbols(Locale.US));
                            txtdeudatotal.setText(df2.format(oNegResp.oBandejaExperian.get(0).nDeudaTotal));
                            txtcapacPago.setText(oNegResp.oBandejaExperian.get(0).cCapPago);
                            txtresultado.setText(oNegResp.oBandejaExperian.get(0).cResultado);
                            dFechaProc=oNegResp.oBandejaExperian.get(0).dFechaProc;

                            oListaEntidades= new ArrayList<clsExperianEntDet>();

                            if (oNegResp.oBandejaExperian.get(0).oEntidadesDetalle==null){
                                Toast.makeText(Consultaexperian2.this,"No Se encontraron datos",Toast.LENGTH_SHORT).show();
                                return;
                            }

                            for(j=0;j<=oNegResp.oBandejaExperian.get(0).oEntidadesDetalle.size()-1;j++){
                                oItem=new clsExperianEntDet();
                                oItem.cNomEnt=oNegResp.oBandejaExperian.get(0).oEntidadesDetalle.get(j).cNomEnt;
                                oItem.nSaldoDeuda=oNegResp.oBandejaExperian.get(0).oEntidadesDetalle.get(j).nSaldoDeuda;
                                oItem.cCalif=oNegResp.oBandejaExperian.get(0).oEntidadesDetalle.get(j).cCalif;
                                oItem.nDiasVenc=oNegResp.oBandejaExperian.get(0).oEntidadesDetalle.get(j).nDiasVenc;
                                oItem.dFecRepo=oNegResp.oBandejaExperian.get(0).oEntidadesDetalle.get(j).dFecRepo;
                                oItem.dFecProc=oNegResp.oBandejaExperian.get(0).oEntidadesDetalle.get(j).dFecProc;
                                oListaEntidades.add(oItem);

                            }


                            lstentidades.setHasFixedSize(true);
                            lstentidades.setLayoutManager(new LinearLayoutManager(Consultaexperian2.this));
                            lstentidades.setAdapter(new clsAdapterListaEntidades(oListaEntidades,G,dFechaProc));
                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (Consultaexperian2.this.pd != null) {
                    Consultaexperian2.this.pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(Consultaexperian2.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(Consultaexperian2.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }


}
