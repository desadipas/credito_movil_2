package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsPagoLoteItem;
import com.example.nsilva.miapp1.entidad.dCalendarioPago;
import com.example.nsilva.miapp1.entidad.dPagoCredito;
import com.example.nsilva.miapp1.entidad.dTransacPago;
import com.example.nsilva.miapp1.entidad.ePagogrupalcabecera;
import com.example.nsilva.miapp1.entidad.ePagogrupalcabeceraDetalle;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class Pagogrupalcabecera extends AppCompatActivity {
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
    TextView lblfecvenmin;
    TextView lbldiasatraso;
    TextView lblnumsocios;
    TextView lblprestamo;
    TextView lblsaldo;
    TextView lblnumcuotas;
    TextView lblnumcuotaspagadas;
    TextView lblmontoApagar;

    Button cmdpagar;

    List<ePagogrupalcabecera> oListaGrupos;
    List<ePagogrupalcabeceraDetalle> oListaGrupoCreditos;
    ArrayList<clsPagoLoteItem> oListaPagos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pagogrupalcabecera);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");


        cbogrupos = (Spinner)findViewById(R.id.cbogrupos);
        lblfecvenmin = (TextView) findViewById(R.id.lblfecvenmin);
        lbldiasatraso = (TextView) findViewById(R.id.lbldiasatraso);

        lblnumsocios = (TextView) findViewById(R.id.lblnumsocios);
        lblprestamo = (TextView) findViewById(R.id.lblprestamo);
        lblsaldo = (TextView) findViewById(R.id.lblsaldo);
        lblnumcuotas = (TextView) findViewById(R.id.lblnumcuotas);
        lblnumcuotaspagadas = (TextView) findViewById(R.id.lblnumcuotaspagadas);
        lblmontoApagar= (TextView) findViewById(R.id.lblmontoApagar);


        cmdpagar = (Button)findViewById(R.id.cmdpagar);

        cbogrupos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                RecuperaDatosDeGrupo(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });

        RecuperaData();


    }

    public void RecuperaDatosDeGrupo(int npos){

        Double nMontoPagoGrupo;

        if(cbogrupos.getCount()==0){
            return;
        }
        int nDiasAtraso;
        Date dFecMin;

        nMontoPagoGrupo = oListaGrupos.get(npos).nMontoCuota;
        if(nMontoPagoGrupo==null){
            nMontoPagoGrupo=0.0;
        }
        DecimalFormat DF=new DecimalFormat("###,###.##");

        nDiasAtraso = oListaGrupos.get(npos).nDiasAtraso;
        lbldiasatraso.setText(String.valueOf(nDiasAtraso));

        dFecMin = oListaGrupos.get(npos).dFechaVenc;
        if(dFecMin == null){
            dFecMin= new Date();
        }
        SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy");
        lblfecvenmin.setText(F.format(dFecMin));

        lblnumsocios.setText(String.valueOf(oListaGrupos.get(npos).nNumSocios));
        lblprestamo.setText(DF.format(oListaGrupos.get(npos).nPrestamo));
        lblsaldo.setText(DF.format(oListaGrupos.get(npos).nSaldok));
        lblnumcuotas.setText(String.valueOf(oListaGrupos.get(npos).nNumcuotas));
        lblnumcuotaspagadas.setText(String.valueOf(oListaGrupos.get(npos).nCuotasPagadas));

        appDatabase = AppDatabas.getIntance(this);
        oListaGrupoCreditos = appDatabase.GetPagogrupalcabeceraDetalleDAO().ListaCreditos(oListaGrupos.get(npos).nID);

        int i;
        Double nSuma=0.00;
        for(i=0;i<=oListaGrupoCreditos.size()-1;i++){
            nSuma=nSuma+oListaGrupoCreditos.get(i).nMontoPago;
        }

        lblmontoApagar.setText(DF.format(nSuma));


        RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstcreditos);
        ListaData.setHasFixedSize(true);
        ListaData.setLayoutManager(new LinearLayoutManager(Pagogrupalcabecera.this));
        ListaData.setAdapter(new clsAdapterListaPagogrupalcredito(oListaGrupoCreditos,G,lblmontoApagar));

    }

    public void RecuperaData(){
        int i;
        String S;
        SimpleDateFormat DF;
        DF=new SimpleDateFormat("dd/MM/yyyy");

        appDatabase = AppDatabas.getIntance(this);
        oListaGrupos = appDatabase.GetPagogrupalcabDAO().ListaGrupos();

        ArrGrupo= new ArrayList<>();
        for (i=0;i<=oListaGrupos.size()-1;i++){

            ArrGrupo.add( String.format("%1$-100s",oListaGrupos.get(i).cNombre + "   " + DF.format(oListaGrupos.get(i).dFechaVenc) ) + oListaGrupos.get(i).nID);
        }

        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrGrupo);
        cbogrupos.setAdapter(adapter);

        RecuperaDatosDeGrupo(0);


    }

    public void PagarEnLote(View V){

        String sMensaje;
        sMensaje="Se va a Realizar el Pago en Lote por el monto de ";
        sMensaje= sMensaje + lblmontoApagar.getText().toString();
        sMensaje=sMensaje + ", Desea Continuar?";


        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage(sMensaje)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        cmdpagar.setEnabled(false);
                        int nIDGrupo;
                        nIDGrupo=Integer.valueOf(cbogrupos.getSelectedItem().toString().substring(cbogrupos.getSelectedItem().toString().length()-15).trim());
                        PagarOnline(nIDGrupo);

                    }
                })
                .setNegativeButton("No", null)						//Do nothing on no
                .show();


    }

    public void PagarOnline(int nIDGrupo){


        dTransacPago T;
        T= new dTransacPago();
        long nID;
        Double nMontoPago;
        nMontoPago=0.0;

        nID=-1;
        T.nId=nID;
        T.cUser=G.sUser;
        T.psMetLiquid="GMIC";
        T.sCodAge="";
        T.sCodCred=String.valueOf(nIDGrupo).trim();
        T.sLat="0";
        T.sLong="0";
        T.sMontoPago="0";

        //Carga Pagos grabados
        ArrayList<clsPagoLoteItem> oListaPagoLoteCreditos;
        clsPagoLoteItem oPagoLoteItem;
        int i;
        appDatabase = AppDatabas.getIntance(this);
        oListaGrupoCreditos = appDatabase.GetPagogrupalcabeceraDetalleDAO().ListaCreditos(nIDGrupo);
        oListaPagoLoteCreditos=new ArrayList<clsPagoLoteItem>();

        for(i=0;i<=oListaGrupoCreditos.size()-1;i++){
            if(oListaGrupoCreditos.get(i).nPagoConfirmado==0){
                Toast.makeText(this,"Cliente " + oListaGrupoCreditos.get(i).cCliente + " NO HA CONFIRMADO PAGO",Toast.LENGTH_SHORT).show();
                Toast.makeText(this,"Cliente " + oListaGrupoCreditos.get(i).cCliente + " NO HA CONFIRMADO PAGO",Toast.LENGTH_SHORT).show();
                cmdpagar.setEnabled(true);
                return;
            }
        }

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        for(i=0;i<=oListaGrupoCreditos.size()-1;i++){
            oPagoLoteItem=new clsPagoLoteItem();
            oPagoLoteItem.nID=oListaGrupoCreditos.get(i).nID;
            oPagoLoteItem.nCodAge=oListaGrupoCreditos.get(i).nCodAge;
            oPagoLoteItem.nCodCred=oListaGrupoCreditos.get(i).nCodCred;
            oPagoLoteItem.nMontoPago=oListaGrupoCreditos.get(i).nMontoPago;

            oListaPagoLoteCreditos.add(oPagoLoteItem);
        }


        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=100;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.TranPago=T;
        CC_Pagos.oListaPagoLoteCreditos=oListaPagoLoteCreditos;

        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
        appDatabase.GetKardexpagoDAO().UpdatePago(Integer.valueOf(T.sCodCred), T.nId, 1, "",0);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                if (Pagogrupalcabecera.this.pd != null) {
                    Pagogrupalcabecera.this.pd.dismiss();
                }

                Toast.makeText(Pagogrupalcabecera.this,"Pago en Lote Realizado con Exito",Toast.LENGTH_SHORT).show();

                CerrarVentana();

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(Pagogrupalcabecera.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(Pagogrupalcabecera.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }

                if (Pagogrupalcabecera.this.pd != null) {
                    Pagogrupalcabecera.this.pd.dismiss();
                }

            }
        });


    }


    public void CerrarVentana(){
        this.finish();
    }

}
