package com.example.nsilva.miapp1.ui;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.nsilva.miapp1.AprobacionCredito;
import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.aprobacionnueva;
import com.example.nsilva.miapp1.clsAprobacion;
import com.example.nsilva.miapp1.clsAprobacionAdpater;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsAprobacionNueva;
import com.example.nsilva.miapp1.entidad.eAprobacion;
import com.example.nsilva.miapp1.entidad.eAprobacionimagenes;
import com.example.nsilva.miapp1.entidad.eGestoresCobranza;
import com.example.nsilva.miapp1.entidad.eRecordcliente;
import com.example.nsilva.miapp1.entidad.eSBSHist;
import com.example.nsilva.miapp1.entidad.eSBSHistDet;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.utils.Utilidades;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class BandejaAprobacionGrupo extends BaseActivity implements AdapterView.OnItemSelectedListener, AdapterView.OnItemClickListener {
    AppDatabas appDatabase;
    List<eAprobacion> oListaAprobacion;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    List<eAprobacion> oAprobacion;

    public ClaseGlobal G;
    public clsAprobacion oAprob;
    public ArrayList<clsAprobacion> ArrAprob;

    Timer timer;
    TimerTask Mitarea;

    Spinner spGrupo;
    int idSpinnerGrupo = 0;
    public static final int REQUEST_ID_GRUPO = 300;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bandeja_aprobacion_grupo);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");
        spGrupo = findViewById(R.id.spGrupo);


        spGrupo.setOnItemSelectedListener(this);
        ListView ListaData = findViewById(R.id.lstSolicitudes);
        ListaData.setOnItemClickListener(this);

        //ValidaUsuario("4");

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
                oNegResp = response.body();
                if (oNegResp.nResultado==0 ){
                    if (oNegResp.sRespuesta.compareTo("0")==0 ) {
                        System.exit(0);
                    }
                    else{
                        finish();
                    }
                }else{
                    CargaSolicitudes();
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

    @Override
    protected void onStart() {
        super.onStart();
        //CargaSolicitudes();
        ValidaUsuario("4");
    }

    public void cargaCreditos(){
        int i;
        AppDatabas appDatabase;
        appDatabase = AppDatabas.getIntance(BandejaAprobacionGrupo.this);
        oAprobacion=appDatabase.GetAprobacionDAO().ListaAprobaciones(1);
        ListView ListaData = findViewById(R.id.lstSolicitudes);
        ListaData.setAdapter(new clsAprobacionAdpater(BandejaAprobacionGrupo.this, oAprobacion));
    }

    public void CargaSolicitudes(){

        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.nSolicitud = 112;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                if( response.nResultado == 1 ) {
                    Log.i("Experian2",String.valueOf( response.nResultado ));
                    oNegResp = response;
                    if( response.oCatalogocodigos_2 != null ) {

                        try{
                        List<String> ArrDpto;
                        Integer i;
                        ArrDpto= new ArrayList<>();
                        for ( i=0;i <= response.oCatalogocodigos_2.size()-1; i++){
                            ArrDpto.add( String.format("%1$-100s",response.oCatalogocodigos_2.get(i).cDescripcion) +
                                    response.oCatalogocodigos_2.get(i).cValor);
                        }

                        ArrayAdapter adapter = new ArrayAdapter<>(BandejaAprobacionGrupo.this,
                                android.R.layout.simple_spinner_dropdown_item, ArrDpto);
                        spGrupo.setAdapter(adapter);

                            // mdipas 09.05.2024
                            if ( idSpinnerGrupo > 0 ) {
                                for ( i = 0; i < spGrupo.getCount(); i++ ) {
                                    if (spGrupo.getItemAtPosition(i).toString().substring(spGrupo.getItemAtPosition(i).toString().length() - 3).trim().compareTo( String.valueOf( idSpinnerGrupo ) ) == 0) {
                                        spGrupo.setSelection(i);
                                        break;
                                    }
                                }
                            }
                            // end

                        } catch (Exception e) {
                            Log.e("ERROR", e.getMessage());
                        }
                        //Utilidades.setSpinnerArrayAdapter( spGrupo, response.oCatalogocodigos_2 );
                    }
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });


    }

    public void RecuperaDatosBandejaAprobacion(){

        restService= new RestService();
        CC= new inNegocio();

        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(this);
        List<eAprobacion> oBDAprobaciones;
        oBDAprobaciones=appDatabase.GetAprobacionDAO().ListaAprobaciones();
        int i;
        CC.oBandejaAprobacion=new ArrayList<clsAprobacionNueva>();
        clsAprobacionNueva oAprobacion;
        for(i=0;i<=oBDAprobaciones.size()-1;i++){
            oAprobacion= new clsAprobacionNueva();
            oAprobacion.ncodcred =oBDAprobaciones.get(i).ncodcred;
            CC.oBandejaAprobacion.add(oAprobacion);
        }

        CC.nSolicitud = 113;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.nCodAge=Integer.valueOf(G.sCodAge);
        CC.nCodRol = idSpinnerGrupo; // Integer.valueOf( spGrupo.getSelectedItem().toString().substring(spGrupo.getSelectedItem().toString().length()-15).trim() );

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;
                int j;
                int k;

                if (BandejaAprobacionGrupo.this.pd != null) {
                    BandejaAprobacionGrupo.this.pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (oNegResp.nResultado==1) {

                    appDatabase = AppDatabas.getIntance(BandejaAprobacionGrupo.this);
                    eGestoresCobranza oGestoresCobranza;

                    appDatabase.GetGestoresCobranzaDAO().TruncateTable();

                    if(oNegResp.oUsuariosEquipo!=null) {
                        for (j = 0; j <= oNegResp.oUsuariosEquipo.size() - 1; j++) {
                            oGestoresCobranza = new eGestoresCobranza();
                            oGestoresCobranza.cCodUsu = oNegResp.oUsuariosEquipo.get(j).cCodUsu;
                            appDatabase.GetGestoresCobranzaDAO().insert(oGestoresCobranza);
                        }
                    }

                    if(oNegResp.oAprobaciones!=null){
                        if(oNegResp.oAprobaciones.size()>0){
                            appDatabase = AppDatabas.getIntance(BandejaAprobacionGrupo.this);
                            eAprobacion oAprobacion;
                            eAprobacionimagenes oAprobacionimagenes;
                            eRecordcliente oRecordcliente;
                            eSBSHist oSBSHist;
                            eSBSHistDet oSBSHistDet;



                            for(j=0;j<=oNegResp.oAprobaciones.size()-1;j++){
                                oAprobacion= new eAprobacion();
                                oAprobacion.cActividadEcon=oNegResp.oAprobaciones.get(j).cActividadEcon;
                                oAprobacion.cCategoria2=oNegResp.oAprobaciones.get(j).cCategoria2;
                                oAprobacion.cCliente=oNegResp.oAprobaciones.get(j).cCliente;
                                oAprobacion.ccodusu=oNegResp.oAprobaciones.get(j).ccodusu;
                                oAprobacion.cCodUsuCob=oNegResp.oAprobaciones.get(j).cCodUsuCob;
                                oAprobacion.cComentarioSustento=oNegResp.oAprobaciones.get(j).cComentarioSustento;
                                oAprobacion.cDirecccionDom=oNegResp.oAprobaciones.get(j).cDirecccionDom;
                                oAprobacion.cDireccionNeg=oNegResp.oAprobaciones.get(j).cDireccionNeg;
                                oAprobacion.cDistritoDom=oNegResp.oAprobaciones.get(j).cDistritoDom;
                                oAprobacion.cDoc=oNegResp.oAprobaciones.get(j).cDoc;
                                oAprobacion.cDistritoNeg=oNegResp.oAprobaciones.get(j).cDistritoNeg;
                                oAprobacion.cEstadoCiv=oNegResp.oAprobaciones.get(j).cEstadoCiv;
                                oAprobacion.cGenero=oNegResp.oAprobaciones.get(j).cGenero;
                                oAprobacion.cMovil1=oNegResp.oAprobaciones.get(j).cMovil1;
                                oAprobacion.cRazonSocial=oNegResp.oAprobaciones.get(j).cRazonSocial;
                                oAprobacion.cResultadoCall=oNegResp.oAprobaciones.get(j).cResultadoCall;
                                oAprobacion.cResultadoVerif=oNegResp.oAprobaciones.get(j).cResultadoVerif;
                                oAprobacion.cUsuVerificador=oNegResp.oAprobaciones.get(j).cUsuVerificador;
                                oAprobacion.cTipoAprobacion=oNegResp.oAprobaciones.get(j).cTipoAprobacion;
                                oAprobacion.cZonaDom=oNegResp.oAprobaciones.get(j).cZonaDom;
                                oAprobacion.cZonaNeg=oNegResp.oAprobaciones.get(j).cZonaNeg;
                                oAprobacion.dFecha=oNegResp.oAprobaciones.get(j).dFecha;
                                oAprobacion.dFechaCall=oNegResp.oAprobaciones.get(j).dFechaCall;
                                oAprobacion.ncodcred=oNegResp.oAprobaciones.get(j).ncodcred;
                                oAprobacion.nCuotas=oNegResp.oAprobaciones.get(j).nCuotas;
                                oAprobacion.nLatitud=oNegResp.oAprobaciones.get(j).nLatitud;
                                oAprobacion.nLongitud=oNegResp.oAprobaciones.get(j).nLongitud;
                                oAprobacion.nLatNeg=oNegResp.oAprobaciones.get(j).nLatNeg;
                                oAprobacion.nLongNeg=oNegResp.oAprobaciones.get(j).nLongNeg;
                                oAprobacion.nMontoCuota=oNegResp.oAprobaciones.get(j).nMontoCuota;
                                oAprobacion.nPrestamo=oNegResp.oAprobaciones.get(j).nPrestamo;
                                oAprobacion.nPrestamoMaximo=oNegResp.oAprobaciones.get(j).nPrestamoMaximo;
                                oAprobacion.nTasaAsignada=oNegResp.oAprobaciones.get(j).nTasaAsignada;
                                oAprobacion.nVentasDiarias=oNegResp.oAprobaciones.get(j).nVentasDiarias;
                                oAprobacion.nPagoPromedio=oNegResp.oAprobaciones.get(j).nPagoPromedio;
                                oAprobacion.nMontoCuotaAnt=oNegResp.oAprobaciones.get(j).nMontoCuotaAnt;
                                oAprobacion.nPrestamoAnt=oNegResp.oAprobaciones.get(j).nPrestamoAnt;
                                oAprobacion.nProd=oNegResp.oAprobaciones.get(j).nProd;
                                oAprobacion.nCodAge=oNegResp.oAprobaciones.get(j).nCodAge;
                                oAprobacion.cProducto=oNegResp.oAprobaciones.get(j).cProducto;
                                oAprobacion.nVerificacion=oNegResp.oAprobaciones.get(j).nVerificacion;
                                oAprobacion.nGrupo = 1;

                                appDatabase.GetAprobacionDAO().DeleteDocumento(oNegResp.oAprobaciones.get(j).cDoc);
                                appDatabase.GetAprobacionDAO().insert(oAprobacion);

                                //Carga Imagneres
                                if(oNegResp.oAprobaciones.get(j).oImagenes!=null){
                                    if(oNegResp.oAprobaciones.get(j).oImagenes.size()>0){
                                        appDatabase.GetAprobacionimagenesDAO().DeleteAprobacionimagenesDoc(oNegResp.oAprobaciones.get(j).cDoc);

                                        for (k=0;k<=oNegResp.oAprobaciones.get(j).oImagenes.size()-1;k++){
                                            oAprobacionimagenes= new eAprobacionimagenes();
                                            oAprobacionimagenes.cTipo=oNegResp.oAprobaciones.get(j).oImagenes.get(k).cTipo;
                                            oAprobacionimagenes.iImagen=oNegResp.oAprobaciones.get(j).oImagenes.get(k).iImagen;
                                            oAprobacionimagenes.nCodCred=oNegResp.oAprobaciones.get(j).ncodcred;
                                            oAprobacionimagenes.cDoc=oNegResp.oAprobaciones.get(j).cDoc;

                                            appDatabase.GetAprobacionimagenesDAO().insert(oAprobacionimagenes);
                                        }
                                    }
                                }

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
                                            oRecordcliente.nTasaComp=oNegResp.oAprobaciones.get(j).oRecord.get(k).nTasaComp;
                                            oRecordcliente.nCuotasPag=oNegResp.oAprobaciones.get(j).oRecord.get(k).nCuotasPag;
                                            oRecordcliente.nCuotasPend=oNegResp.oAprobaciones.get(j).oRecord.get(k).nCuotasPend;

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
                            cargaCreditos();
                            //CargaSolicitudes();
                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (BandejaAprobacionGrupo.this.pd != null) {
                    BandejaAprobacionGrupo.this.pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(BandejaAprobacionGrupo.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(BandejaAprobacionGrupo.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long l) {
        switch ( parent.getId() ){
            case R.id.spGrupo:
                if( Integer.valueOf( spGrupo.getSelectedItem().toString().substring(spGrupo.getSelectedItem().toString().length()-15).trim() ) > 0){
                    idSpinnerGrupo = Integer.valueOf( spGrupo.getSelectedItem().toString().substring(spGrupo.getSelectedItem().toString().length()-15).trim() );
                    RecuperaDatosBandejaAprobacion();
                }
                else {
                    ListView ListaData = findViewById(R.id.lstSolicitudes);
                    ListaData.setAdapter(null);
                }
                break;
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long l) {
        Integer i;
        try{
            switch (parent.getId()){
                case R.id.lstSolicitudes:
                    Intent intent = new Intent(this, aprobacionnueva.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("sdoc", oAprobacion.get(position).cDoc);
                    intent.putExtra("nIdGrupo", idSpinnerGrupo );
                    //startActivity(intent);
                    startActivityForResult( intent, REQUEST_ID_GRUPO );
                    break;
            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if ( resultCode == RESULT_OK ) {
            if ( requestCode == REQUEST_ID_GRUPO ) {
                idSpinnerGrupo = data.getIntExtra("nIdGrupo",0); // Integer.parseInt( data.getStringExtra("nIdGrupo") );
            }
        }
    }

}
