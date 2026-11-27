package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsAprobacionNueva;
import com.example.nsilva.miapp1.entidad.eAprobacion;
import com.example.nsilva.miapp1.entidad.eAprobacionimagenes;
import com.example.nsilva.miapp1.entidad.eRecordcliente;
import com.example.nsilva.miapp1.entidad.eSBSHist;
import com.example.nsilva.miapp1.entidad.eSBSHistDet;
import com.example.nsilva.miapp1.fragment.frarecordcliente;
import com.example.nsilva.miapp1.fragment.frasbs;
import com.example.nsilva.miapp1.fragment.frasbsdet;
import com.example.nsilva.miapp1.fragment.frasimuladorlibre;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class simuladorlibre extends AppCompatActivity {
    Fragment fragment;
    public ClaseGlobal G;
    Button cmdsbs;
    Button cmdsbsdet;
    Button cmdprecalif;
    Button cmdrecord;
    EditText txtdni;
    String sUltDNIBuscado="";
    private ProgressDialog pd = null;
    int nTipoOpcion;
    AppDatabas appDatabase;
    String sTipoPrecalif;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    String sDoc="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simuladorlibre);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sTipoPrecalif = (String) getIntent().getExtras().getSerializable("sTipoPrecalif");
        sDoc= (String) getIntent().getExtras().getSerializable("sDoc");

        if(sDoc==null){
            sDoc="";
        }

        cmdprecalif = (Button)  findViewById(R.id.cmdprecalif);
        cmdsbsdet = (Button)  findViewById(R.id.cmdsbsdet);
        cmdsbs = (Button)  findViewById(R.id.cmdsbs);
        cmdrecord= (Button)  findViewById(R.id.cmdrecord);
        txtdni = (EditText)  findViewById(R.id.txtdni);

        txtdni.setText(sDoc);

        cmdsbs.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                if( txtdni.getText().toString().trim().length()<=0){
                    Toast.makeText(simuladorlibre.this,"DNI Incorrecto",Toast.LENGTH_SHORT).show();
                    return;
                }
                nTipoOpcion=1;
                RecuperaDatosBandejaAprobacion();

            }
        });

        cmdsbsdet.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                if( txtdni.getText().toString().trim().length()<=0){
                    Toast.makeText(simuladorlibre.this,"DNI Incorrecto",Toast.LENGTH_SHORT).show();
                    return;
                }
                nTipoOpcion=3;
                RecuperaDatosBandejaAprobacion();

            }
        });


        cmdrecord.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                if( txtdni.getText().toString().trim().length()<=0){
                    Toast.makeText(simuladorlibre.this,"DNI Incorrecto",Toast.LENGTH_SHORT).show();
                    return;
                }
                nTipoOpcion=2;
                RecuperaDatosBandejaAprobacion();

            }
        });

        cmdprecalif.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if( txtdni.getText().toString().trim().length()<=0){
                    Toast.makeText(simuladorlibre.this,"DNI Incorrecto",Toast.LENGTH_SHORT).show();
                    return;
                }

                fragment = new frasimuladorlibre();
                Bundle args = new Bundle();
                args.putString("sdoc", txtdni.getText().toString());
                args.putString("sTipoPrecalif", sTipoPrecalif);
                args.putSerializable("claseglobal", G);
                fragment.setArguments(args);
                insertarfragmento();


            }
        });


    }

    public void insertarfragmento() {

        if (fragment != null) {

            FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
            transaction.replace(R.id.contenido, fragment);
            transaction.addToBackStack(null);
            transaction.commit();

        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            this.finish();
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }


    public void RecuperaDatosBandejaAprobacion(){

        if(sUltDNIBuscado.trim().length()!=0){
            if(sUltDNIBuscado.trim().compareTo(txtdni.getText().toString().trim())==0){
                if(nTipoOpcion==1){
                    //SBS
                    fragment = new frasbs();
                    Bundle args = new Bundle();
                    args.putString("sdoc", txtdni.getText().toString());
                    args.putSerializable("claseglobal", G);
                    fragment.setArguments(args);
                    insertarfragmento();

                }
                if(nTipoOpcion==3){
                    //SBS DETALLE
                    fragment = new frasbsdet();
                    Bundle args = new Bundle();
                    args.putString("sdoc", txtdni.getText().toString());
                    args.putSerializable("claseglobal", G);
                    fragment.setArguments(args);
                    insertarfragmento();

                }

                if(nTipoOpcion==2){
                    //RECORD
                    fragment = new frarecordcliente();
                    Bundle args = new Bundle();
                    args.putString("sdoc", txtdni.getText().toString());
                    args.putSerializable("claseglobal", G);
                    fragment.setArguments(args);
                    insertarfragmento();

                }

                return;
            }
        }

        restService= new RestService();
        CC= new inNegocio();

        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(this);
        List<eAprobacion> oBDAprobaciones;
        oBDAprobaciones=appDatabase.GetAprobacionDAO().ListaAprobaciones();
        int i;
        CC.oBandejaAprobacion=new ArrayList<clsAprobacionNueva>();
        clsAprobacionNueva oAprobacion;

        CC.nSolicitud=84;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.nCodAge=Integer.valueOf(G.sCodAge);
        CC.cDoc=txtdni.getText().toString().trim();
        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                if (pd != null) {
                    pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    if(oNegResp.oAprobaciones!=null){
                        if(oNegResp.oAprobaciones.size()>0){
                            appDatabase = AppDatabas.getIntance(simuladorlibre.this);
                            eAprobacion oAprobacion;
                            eAprobacionimagenes oAprobacionimagenes;
                            eRecordcliente oRecordcliente;
                            eSBSHist oSBSHist;
                            eSBSHistDet oSBSHistDet;

                            int j;
                            int k;

                            for(j=0;j<=oNegResp.oAprobaciones.size()-1;j++){


                                //Carga record de cliente
                                if(oNegResp.oAprobaciones.get(j).oRecord!=null){
                                    if(oNegResp.oAprobaciones.get(j).oRecord.size()>0){
                                        appDatabase.GetRecordclienteDAO().DeleterecordclienteDoc(oNegResp.oAprobaciones.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oAprobaciones.get(j).oRecord.size()-1;k++){

                                            oRecordcliente= new eRecordcliente();
                                            oRecordcliente.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                            oRecordcliente.cEstado=oNegResp.oAprobaciones.get(j).oRecord.get(k).cEstado;
                                            oRecordcliente.dFecUltPago=oNegResp.oAprobaciones.get(j).oRecord.get(k).dFecUltPago;
                                            oRecordcliente.dFecVig=oNegResp.oAprobaciones.get(j).oRecord.get(k).dFecVig;
                                            oRecordcliente.ncodcred=oNegResp.oAprobaciones.get(j).oRecord.get(k).ncodcred;
                                            oRecordcliente.nDiasAtraso=oNegResp.oAprobaciones.get(j).oRecord.get(k).nDiasAtraso;
                                            oRecordcliente.nDiasAtrasoProm=oNegResp.oAprobaciones.get(j).oRecord.get(k).nDiasAtrasoProm;
                                            oRecordcliente.nMontoCuota=oNegResp.oAprobaciones.get(j).oRecord.get(k).nMontoCuota;
                                            oRecordcliente.nMontoPagoPromedio=oNegResp.oAprobaciones.get(j).oRecord.get(k).nMontoPagoPromedio;
                                            oRecordcliente.nPrestamo=oNegResp.oAprobaciones.get(j).oRecord.get(k).nPrestamo;

                                            appDatabase.GetRecordclienteDAO().insert(oRecordcliente);
                                        }
                                    }
                                }

                                //Carga SBS Historico
                                if(oNegResp.oAprobaciones.get(j).oSBS!=null){
                                    if(oNegResp.oAprobaciones.get(j).oSBS.size()>0){
                                        appDatabase.GetSBSHistDAO().DeleteSBSHistoricoDoc(oNegResp.oAprobaciones.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oAprobaciones.get(j).oSBS.size()-1;k++){

                                            oSBSHist= new eSBSHist();
                                            oSBSHist.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                            oSBSHist.Calif_0=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_0;
                                            oSBSHist.Calif_1=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_1;
                                            oSBSHist.Calif_2=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_2;
                                            oSBSHist.Calif_3=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_3;
                                            oSBSHist.Calif_4=oNegResp.oAprobaciones.get(j).oSBS.get(k).Calif_4;
                                            oSBSHist.Can_Ents=oNegResp.oAprobaciones.get(j).oSBS.get(k).Can_Ents;
                                            oSBSHist.Fec_rep=oNegResp.oAprobaciones.get(j).oSBS.get(k).Fec_rep;

                                            appDatabase.GetSBSHistDAO().insert(oSBSHist);
                                        }
                                    }
                                }

                                //Carga SBS Historico Detalle
                                if(oNegResp.oAprobaciones.get(j).oSBSDetalle!=null){
                                    if(oNegResp.oAprobaciones.get(j).oSBSDetalle.size()>0){
                                        appDatabase.GetSBSHistDetDAO().DeleteSBSHistoricoDetDoc(oNegResp.oAprobaciones.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oAprobaciones.get(j).oSBSDetalle.size()-1;k++){

                                            oSBSHistDet= new eSBSHistDet();
                                            oSBSHistDet.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                            oSBSHistDet.clasificacion=oNegResp.oAprobaciones.get(j).oSBSDetalle.get(k).clasificacion;
                                            oSBSHistDet.nDeuda=oNegResp.oAprobaciones.get(j).oSBSDetalle.get(k).nDeuda;
                                            oSBSHistDet.nombre=oNegResp.oAprobaciones.get(j).oSBSDetalle.get(k).nombre;

                                            appDatabase.GetSBSHistDetDAO().insert(oSBSHistDet);
                                        }
                                    }
                                }

                            }


                            sUltDNIBuscado=txtdni.getText().toString();
                            if(nTipoOpcion==1){
                                //SBS

                                fragment = new frasbs();
                                Bundle args = new Bundle();
                                args.putString("sdoc", txtdni.getText().toString());
                                args.putSerializable("claseglobal", G);
                                fragment.setArguments(args);
                                insertarfragmento();

                            }
                            if(nTipoOpcion==3){
                                //SBS

                                fragment = new frasbsdet();
                                Bundle args = new Bundle();
                                args.putString("sdoc", txtdni.getText().toString());
                                args.putSerializable("claseglobal", G);
                                fragment.setArguments(args);
                                insertarfragmento();

                            }
                            if(nTipoOpcion==2){
                                //RECORD
                                fragment = new frarecordcliente();
                                Bundle args = new Bundle();
                                args.putString("sdoc", txtdni.getText().toString());
                                args.putSerializable("claseglobal", G);
                                fragment.setArguments(args);
                                insertarfragmento();

                            }
                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (pd != null) {
                    pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(simuladorlibre.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(simuladorlibre.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });

    }


}
