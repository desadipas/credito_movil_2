package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsAprobacionNueva;
import com.example.nsilva.miapp1.entidad.clsDesembolsoNuevo;
import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eAprobacion;
import com.example.nsilva.miapp1.entidad.eAprobacionimagenes;
import com.example.nsilva.miapp1.entidad.eRecordcliente;
import com.example.nsilva.miapp1.entidad.eSBSHist;
import com.example.nsilva.miapp1.entidad.eSBSHistDet;
import com.example.nsilva.miapp1.entidad.eGestoresCobranza;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.model.response.clsConsultaSolicitudes;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.ui.bandejasolicitudes;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import retrofit2.Call;
import retrofit2.Callback;

public class AprobacionCredito extends BaseActivity implements AdapterView.OnItemClickListener {
    AppDatabas appDatabase;
    List<eAprobacion> oListaAprobacion;

    Button cmdlimpiar;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    List<eAprobacion> oAprobacion;
    List<eVerificacionClienteImagenes> oVerificacionImg;
    eVerificacionClienteImagenes oImagen;

    public ClaseGlobal G;
    public clsAprobacion oAprob;
    public ArrayList<clsAprobacion> ArrAprob;

    Timer timer;
    TimerTask Mitarea;
    EditText etFiltroDoc;
    List<eAprobacion> temp;
    outNegocio oNegRespVerif;
    boolean bCargar = false;

    public void DetenerTimer(){

        if (timer!=null){
            timer.cancel();
            timer = null;
        }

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
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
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
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aprobacion_credito);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        etFiltroDoc = findViewById(R.id.etFiltroDoc);

        ListView ListaData = (ListView)findViewById(R.id.lstSolicitudes);
        ListaData.setOnItemClickListener(this);

        cmdlimpiar= (Button) findViewById(R.id.cmdlimpiar);
        cmdlimpiar.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                appDatabase = AppDatabas.getIntance(AprobacionCredito.this);
                appDatabase.GetAprobacionDAO().TruncateTable();
                CargaSolicitudes();
                RecuperaDatosBandejaAprobacion();


            }
        });

        ValidaUsuario("4");

        //IniciarTimer();
        //CargaSolicitudes();
        etFiltroDoc.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                filter( s.toString() );
            }
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });

    }

    @Override
    protected void onStart() {
        super.onStart();
        RecuperaDatosBandejaAprobacion();

    }

    //Poner en start RecuperaDatosBandejaAprobacion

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

        CC.nSolicitud=78;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();
        CC.nCodAge=Integer.valueOf(G.sCodAge);

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                if (AprobacionCredito.this.pd != null) {
                    AprobacionCredito.this.pd.dismiss();
                }

                S=response.body().sRespuesta;
                oNegResp=response.body();

                int j;
                int k;

                if (oNegResp.nResultado==1) {

                    appDatabase = AppDatabas.getIntance(AprobacionCredito.this);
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
                            appDatabase = AppDatabas.getIntance(AprobacionCredito.this);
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
                                oAprobacion.nSaldoAmpliado=oNegResp.oAprobaciones.get(j).nSaldoAmpliado;
                                oAprobacion.cDesembolsoBanco=oNegResp.oAprobaciones.get(j).cDesembolsoBanco;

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
                                oAprobacion.nCampCuotasSinInt=oNegResp.oAprobaciones.get(j).nCampCuotasSinInt;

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

                            bCargar = true;
                            CargaSolicitudes();
                        }
                    }

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                if (AprobacionCredito.this.pd != null) {
                    AprobacionCredito.this.pd.dismiss();
                }

                if (t instanceof IOException){

                    Toast.makeText(AprobacionCredito.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(AprobacionCredito.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    public String ObtenerCampo(int pNumCampo, String psData){
        int i;
        int nNumCampo;

        String sValor;
        sValor="";
        nNumCampo=1;

        for (i=0;i<psData.length();i++) {

            if (psData.substring(i,i+1).compareTo(";")==0){
                if (nNumCampo==pNumCampo){
                    return sValor;
                }
                else{
                    sValor="";
                    nNumCampo=nNumCampo+1;
                }
            }
            else {
                sValor = sValor.concat(psData.substring(i, i+1));
            }

        }

        return sValor;
    }

    public void CargaSolicitudes(){
        int i;
        AppDatabas appDatabase;
        appDatabase = AppDatabas.getIntance(AprobacionCredito.this);
        oAprobacion=appDatabase.GetAprobacionDAO().ListaAprobaciones();

        temp = oAprobacion;

        ListView ListaData = (ListView) findViewById(R.id.lstSolicitudes);
        ListaData.setAdapter(new clsAprobacionAdpater(AprobacionCredito.this, oAprobacion));

        // mdipas 20.11.2024
        if (bCargar){
            ArrayList<clsDesembolsoNuevo> listData = new ArrayList<>();
            if ( oAprobacion.size() > 0 ){
                int j;
                for (j = 0; j <= oAprobacion.size() - 1; j++){
                    clsDesembolsoNuevo data = new clsDesembolsoNuevo();
                    data.nCodCred = oAprobacion.get(j).ncodcred;
                    listData.add( data );
                }
                CargaDatosVerificacion( listData );
            }
        }
        //

    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Integer i;
        try{
            switch (parent.getId()){
                case R.id.lstSolicitudes:

                    outNegocio oInfo = new outNegocio();
                    oInfo.oConsultaSolicitudes = new ArrayList<>();
                    oInfo.oBandejaVerificacion = new ArrayList<>();
                    clsVerificacionCliente oVerificacion = new clsVerificacionCliente();
                    clsConsultaSolicitudes oData = new clsConsultaSolicitudes();
                    int j;
                    if(oNegRespVerif!= null ) {
                        if (oNegRespVerif.oBandejaVerificacion != null)
                            if (oNegRespVerif.oBandejaVerificacion.size() > 0)
                                for (j = 0; j <= oNegRespVerif.oBandejaVerificacion.size() - 1; j++)
                                    if (oNegRespVerif.oBandejaVerificacion.get(j).cDoc.equals(oAprobacion.size() == temp.size() ? oAprobacion.get(position).cDoc : temp.get(position).cDoc)) {
                                        oVerificacion = oNegRespVerif.oBandejaVerificacion.get(j);

                                    }

                        if (oNegRespVerif.oConsultaSolicitudes != null)
                            if (oNegRespVerif.oConsultaSolicitudes.size() > 0)
                                for (j = 0; j <= oNegRespVerif.oConsultaSolicitudes.size() - 1; j++)
                                    if (oNegRespVerif.oConsultaSolicitudes.get(j).cDoc.equals(oAprobacion.size() == temp.size() ? oAprobacion.get(position).cDoc : temp.get(position).cDoc))
                                        oData = oNegRespVerif.oConsultaSolicitudes.get(j);
                    }

                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(AprobacionCredito.this);

                    appDatabase.GetVerificacionClienteImagenesDAO().DeleteCreditos(oVerificacion.nCodCred);
                    if(oVerificacion.oImagenes!=null) {
                        for (i = 0; i <= oVerificacion.oImagenes.size() - 1; i++) {
                            oImagen = new eVerificacionClienteImagenes();
                            oImagen.nCodCred = oVerificacion.nCodCred;
                            oImagen.cTipo = oVerificacion.oImagenes.get(i).cTipo;
                            oImagen.iImagen = oVerificacion.oImagenes.get(i).iImagen;

                            appDatabase.GetVerificacionClienteImagenesDAO().insert(oImagen);
                        }
                    }
                    oVerificacion.oImagenes=null;
                    oInfo.oConsultaSolicitudes.add( oData );
                    oInfo.oBandejaVerificacion.add( oVerificacion ) ;


                    //Intent intent = new Intent(this, RegistraAprobacion.class);
                    Intent intent = new Intent(this, aprobacionnueva.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("sdoc", oAprobacion.size() == temp.size() ? oAprobacion.get(position).cDoc : temp.get(position).cDoc );
                    intent.putExtra("DatosSolicitud", oInfo );
                    intent.putExtra("nIdGrupo", 0 );
                    startActivity(intent);

                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    void filter(String text){
        temp = new ArrayList();
        for(eAprobacion d: oAprobacion){
            if( d.cDoc.contains(text)){
                temp.add(d);
            }
        }
        ListView ListaData = findViewById(R.id.lstSolicitudes);
        ListaData.setAdapter(new clsAprobacionAdpater(AprobacionCredito.this, temp));
    }

    private void CargaDatosVerificacion( ArrayList<clsDesembolsoNuevo> listData ) {
        restService= new RestService();
        CC = new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 118;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();
        CC.oBandejaDesembolsoNuevo = listData;

        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegRespVerif = response;
                Toast.makeText( AprobacionCredito.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    if( oNegRespVerif.oConsultaSolicitudes != null ){
                        if( oNegRespVerif.oConsultaSolicitudes.size() > 0){
                            //setData( oNegRespVerif.oConsultaSolicitudes );
                        }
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

}
