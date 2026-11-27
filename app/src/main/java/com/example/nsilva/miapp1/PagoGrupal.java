package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dCalendarioPago;
import com.example.nsilva.miapp1.entidad.dPagoCredito;
import com.example.nsilva.miapp1.entidad.dTransacPago;
import com.example.nsilva.miapp1.entidad.eCalendarioPago;
import com.example.nsilva.miapp1.entidad.ePago;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class PagoGrupal extends AppCompatActivity {
    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;
    public dPagoCredito oPago;
    public dCalendarioPago oCalen;

    int nIDGrupo=0;

    AppDatabas appDatabase;


    public ClaseGlobal G;
    private ProgressDialog pd = null;
    public List<String> ArrGrupo;

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    Spinner cbogrupos;
    TextView lblmontototal;
    TextView lblfecvenmin;
    TextView lbldiasatraso;

    Button cmdactualizamonto;
    Button cmdpagar;

    @Override
    protected void onStart() {
        super.onStart();

        RecuperaDatosDeGrupo();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago_grupal);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");


        cbogrupos = (Spinner)findViewById(R.id.cbogrupos);
        lblmontototal = (TextView) findViewById(R.id.lblmontototal);
        lblfecvenmin = (TextView) findViewById(R.id.lblfecvenmin);
        lbldiasatraso = (TextView) findViewById(R.id.lbldiasatraso);

        cmdactualizamonto = (Button)findViewById(R.id.cmdactualizamonto);
        cmdpagar = (Button)findViewById(R.id.cmdpagar);

        cbogrupos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                RecuperaDatosDeGrupo();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });

        cmdpagar.setEnabled(false);


        RecuperaData();
    }

    public void RecuperaDatosDeGrupo(){

        Double nMontoPagoGrupo;

        if(cbogrupos.getCount()==0){
            return;
        }
        int nDiasAtraso;
        Date dFecMin;

        appDatabase = AppDatabas.getIntance(PagoGrupal.this);
        nIDGrupo=Integer.valueOf(cbogrupos.getSelectedItem().toString().substring(cbogrupos.getSelectedItem().toString().length()-15).trim());
        nMontoPagoGrupo = appDatabase.GetPagoDAO().MontoPagoLoteGrupo(nIDGrupo);
        if(nMontoPagoGrupo==null){
            nMontoPagoGrupo=0.0;
        }
        DecimalFormat DF=new DecimalFormat("###,###.##");
        lblmontototal.setText(DF.format(nMontoPagoGrupo));

        nDiasAtraso = appDatabase.GetPagoDAO().DiasAtrasoMaximo(nIDGrupo);
        lbldiasatraso.setText(String.valueOf(nDiasAtraso));

        dFecMin = appDatabase.GetPagoDAO().FechaVencMinima(nIDGrupo);
        if(dFecMin == null){
            dFecMin= new Date();
        }
        SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy");
        lblfecvenmin.setText(F.format(dFecMin));

    }

    public void RecuperaData(){

        restService= new RestService();
        CC= new inNegocio();

        CC.sCodUsu=G.sUser;
        CC.nSolicitud=6;
        CC.sToken="";


        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                SimpleDateFormat DF;
                DF=new SimpleDateFormat("dd/MM/yyyy");

                S=response.body().sRespuesta;
                oNegResp=response.body();

                Spinner spDpto = (Spinner)findViewById(R.id.cbogrupos);

                Integer i;
                ArrGrupo= new ArrayList<>();
                for (i=0;i<=oNegResp.ListaGrupos.size()-1;i++){

                    ArrGrupo.add( String.format("%1$-100s",oNegResp.ListaGrupos.get(i).cNombre + "   " + DF.format(oNegResp.ListaGrupos.get(i).dFecVenc) ) + oNegResp.ListaGrupos.get(i).nIdGrupo);
                }



                ArrayAdapter adapter = new ArrayAdapter<String>(PagoGrupal.this,
                        android.R.layout.simple_spinner_dropdown_item, ArrGrupo);
                spDpto.setAdapter(adapter);

                RecuperaDatosDeGrupo();

                if (PagoGrupal.this.pd != null) {
                    PagoGrupal.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E=throwable.getMessage();

            }

        });


    }

    public void LLamaBandejaCobranza(View v){

        Intent intent = new Intent(this, offpagocredito.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("nIDGrupo", cbogrupos.getSelectedItem().toString().substring(cbogrupos.getSelectedItem().toString().length()-15).trim());
        startActivity(intent);


    }

    public void PagarOnline(){

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        dTransacPago T;
        T= new dTransacPago();
        long nID;
        Double nMontoPago;
        EditText TxtPago = (EditText)findViewById(R.id.TxtPago);
        nMontoPago=oPago.nMontoCancelaCuota;

        nID=-1;
        T.nId=nID;
        T.cUser=G.sUser;
        T.psMetLiquid="GMIC";
        T.sCodAge=String.valueOf(oPago.nCodAge).trim();
        T.sCodCred=String.valueOf(oPago.nCodCred).trim();
        T.sLat="0";
        T.sLong="0";
        T.sMontoPago=String.valueOf(nMontoPago).trim();

        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=24;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.TranPago=T;

        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
        appDatabase.GetKardexpagoDAO().UpdatePago(Integer.valueOf(T.sCodCred), T.nId, 1, "",0);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                if (PagoGrupal.this.pd != null) {
                    PagoGrupal.this.pd.dismiss();
                }

                Toast.makeText(PagoGrupal.this,oNegResp_Pagos.sRespuesta,Toast.LENGTH_SHORT).show();


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(PagoGrupal.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(PagoGrupal.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }

                if (PagoGrupal.this.pd != null) {
                    PagoGrupal.this.pd.dismiss();
                }

            }
        });


    }

    public void CargaDataDeBD(int inputnCodCred){

        int i,j;

        List<ePago> ListaPagosCredito = null;
        List<eCalendarioPago> ListaCalendario;
        ArrayList<dCalendarioPago> ArrListaCalendario;
        ArrListaCalendario=new ArrayList<dCalendarioPago>();



        appDatabase = AppDatabas.getIntance(this);

        ListaPagosCredito=appDatabase.GetPagoDAO().ListaPagosDeCredito(inputnCodCred);

        i=0;
        oPago= new dPagoCredito();

        oPago.bPagadoHoy= ListaPagosCredito.get(i).bPagadoHoy;
        oPago.cCodUsuCob = ListaPagosCredito.get(i).cCodUsuCob;
        oPago.cDireccionDom = ListaPagosCredito.get(i).cDireccionDom;
        oPago.cDirecNeg = ListaPagosCredito.get(i).cDirecNeg;
        oPago.cDoc = ListaPagosCredito.get(i).cDoc;
        oPago.cMovil = ListaPagosCredito.get(i).cMovil;
        oPago.cMovil2 = ListaPagosCredito.get(i).cMovil2;
        oPago.cNomcliente = ListaPagosCredito.get(i).cNomcliente;
        oPago.cRazonSocial = ListaPagosCredito.get(i).cRazonSocial;
        oPago.cReferencia = ListaPagosCredito.get(i).cReferencia;
        oPago.cZonaNegocio = ListaPagosCredito.get(i).cZonaNegocio;
        oPago.cZonaPersona = ListaPagosCredito.get(i).cZonaPersona;
        oPago.dFechaVenc = ListaPagosCredito.get(i).dFechaVenc;
        oPago.nCodAge = ListaPagosCredito.get(i).nCodAge;
        oPago.nCodCred = ListaPagosCredito.get(i).nCodCred;
        oPago.nDeudaAtrasada = ListaPagosCredito.get(i).nDeudaAtrasada;
        oPago.nDiasAtraso = ListaPagosCredito.get(i).nDiasAtraso;
        oPago.nLatitud = ListaPagosCredito.get(i).nLatitud;
        oPago.nLongitud = ListaPagosCredito.get(i).nLongitud;
        oPago.nMonto = ListaPagosCredito.get(i).nMonto;
        oPago.nPagopromedio = ListaPagosCredito.get(i).nPagopromedio;
        oPago.nMontoCancelaCredito = ListaPagosCredito.get(i).nMontoCancelaCredito;
        oPago.nMontoCancelaCuota = ListaPagosCredito.get(i).nMontoCancelaCuota;
        oPago.nNroProxCuota = ListaPagosCredito.get(i).nNroProxCuota;
        oPago.nPagoMinio = ListaPagosCredito.get(i).nPagoMinio;
        oPago.nPrestamo = ListaPagosCredito.get(i).nPrestamo;
        oPago.sAmpliacion = ListaPagosCredito.get(i).sAmpliacion;
        oPago.UltFecCob = ListaPagosCredito.get(i).UltFecCob;
        oPago.nDistancia=0.0;
        oPago.nCuotasTotales = ListaPagosCredito.get(i).nCuotasTotales;
        oPago.nCuotasPagadas = ListaPagosCredito.get(i).nCuotasPagadas;
        oPago.nCuotasPendientes = ListaPagosCredito.get(i).nCuotasPendientes;
        oPago.nProd = ListaPagosCredito.get(i).nProd;
        oPago.nCiclos = ListaPagosCredito.get(i).nCiclos;
        oPago.cCategoria = ListaPagosCredito.get(i).cCategoria;
        oPago.nIDGrupo = ListaPagosCredito.get(i).nIDGrupo;

        ListaCalendario=appDatabase.GetCalendarioPagoDAO().LIstaCalendario(oPago.nCodCred);

        for(j=0;j<=ListaCalendario.size()-1;j++){
            oCalen=new dCalendarioPago();
            oCalen.dFechaPago=ListaCalendario.get(j).dFechaPago;
            oCalen.dFechaVenc=ListaCalendario.get(j).dFechaVenc;
            oCalen.nCapital=ListaCalendario.get(j).nCapital;
            oCalen.nCapPag=ListaCalendario.get(j).nCapPag;
            oCalen.nCodAge=ListaCalendario.get(j).nCodAge;
            oCalen.nCodCred=ListaCalendario.get(j).nCodCred;
            oCalen.nEstado=ListaCalendario.get(j).nEstado;
            oCalen.nIgv=ListaCalendario.get(j).nIgv;
            oCalen.nIgvPag=ListaCalendario.get(j).nIgvPag;
            oCalen.nInteres=ListaCalendario.get(j).nInteres;
            oCalen.nIntPag=ListaCalendario.get(j).nIntPag;
            oCalen.nNroCuota=ListaCalendario.get(j).nNroCuota;

            ArrListaCalendario.add(oCalen);

        }

        oPago.setCalendario(ArrListaCalendario);

        DecimalFormat DF=new DecimalFormat("###,###.##");


    }

    public void PagarEnLote(View V){


        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Realizar el Pago en Lote, Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something
                        List<ePago> ListaPagosCredito = null;
                        List<eCalendarioPago> ListaCalendario;

                        pd = ProgressDialog.show(PagoGrupal.this, "Procesando", "Espere unos segundos...", true, false);


                        appDatabase = AppDatabas.getIntance(PagoGrupal.this);
                        nIDGrupo=Integer.valueOf(cbogrupos.getSelectedItem().toString().substring(cbogrupos.getSelectedItem().toString().length()-15).trim());
                        ListaPagosCredito = appDatabase.GetPagoDAO().LIstaPagosGrupoGeneral(nIDGrupo);

                        int i;
                        for(i=0;i<=ListaPagosCredito.size()-1;i++){
                            if(ListaPagosCredito.get(i).nMontoCancelaCuota>0) {
                                CargaDataDeBD(ListaPagosCredito.get(i).nCodCred);
                                PagarOnline();
                                //Toast.makeText(PagoGrupal.this, "Pago Realizado : " + ListaPagosCredito.get(i).cNomcliente, Toast.LENGTH_SHORT).show();
                            }
                        }

                        Toast.makeText(PagoGrupal.this,"Pago en Lote Finalizado con Exito ",Toast.LENGTH_SHORT).show();

                        if (PagoGrupal.this.pd != null) {
                            PagoGrupal.this.pd.dismiss();
                        }

                        CerrarVentana();

                    }
                })
                .setNegativeButton("No", null)						//Do nothing on no
                .show();


    }

    public void CerrarVentana(){
        this.finish();
    }

}
