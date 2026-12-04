package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dSolPyme;
import com.example.nsilva.miapp1.entidad.eCalendarioPago;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.ePago;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eSolicitud;
import com.example.nsilva.miapp1.entidad.eTarifarioAgencia;
import com.example.nsilva.miapp1.entidad.eTarifarioMicro;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroJuniorSemanal;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroSemanal;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class solcredpymeexcepcion extends AppCompatActivity {

    public ClaseGlobal G;
    public String sTasa;
    public String sPrestamo;
    public String sCuotas;
    public String sFecPriPago;
    public String vDoc;
    public String sProd;
    public String sComentarioExcepcion;
    public int nAmpliado;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    EditText TxtMontoPres;
    EditText TxtNumCuotas;
    TextView lblcategoria;
    Switch swsietedias;
    Switch swexcepcion;
    TextView lblnumcuotas;
    TextView lbltitulo;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;
    dSolPyme T;
    Button CmdSolicitud;
    int nCancelado;

    TextView lbltasacat;
    Double nPrestamoMax;
    Double nPrestamoMin;
    int nCuotasMax;
    int nCuotasMin;
    Switch swtdesembancobilletera;


    public void AnularSolicitud(View v){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Anular la Solicitud del Cliente, Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something
                        String cDoc;

                        EditText txtData = (EditText)findViewById(R.id.TxtDoc);
                        cDoc=txtData.getText().toString();

                        appDatabase = AppDatabas.getIntance(solcredpymeexcepcion.this);
                        appDatabase.GetSolicitudDAO().AnulaSolicitud(cDoc);

                    }
                })
                .setNegativeButton("NO", null)						//Do nothing on no
                .show();


    }

    public boolean ValidaNoTieneCreditosVigentes(){


        return  true;
    }

    public void ValidaUsuario(){
        //Validar online en caso el usuario ya no exista eliminar todas las tablas

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=22;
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


                if (oNegResp.nExisteUsuario==0){
                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(solcredpymeexcepcion.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();



                    solcredpymeexcepcion.this.finish();
                    Toast.makeText(solcredpymeexcepcion.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(solcredpymeexcepcion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(solcredpymeexcepcion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    public void CerrarVentana(){
        this.finish();
    }

    public void RecuperaDataPersona(){



    }

    public void RecuperaDataOnline(){

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);

        List<ePago> P;
        appDatabase = AppDatabas.getIntance(this);
        P=appDatabase.GetPagoDAO().ListaPagosDeCliente(txtDocB.getText().toString().trim());

        if(P.size()==0){

            if (solcredpymeexcepcion.this.pd != null) {
                solcredpymeexcepcion.this.pd.dismiss();
            }
            ValidaAplicaAmpliacion();
            return;
        }

        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=40;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.nCodAge=Integer.valueOf(G.sCodAge);
        CC_Pagos.nCodcred=P.get(0).nCodCred;


        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;
                int i,j;
                int N;
                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();
                Date dFechaHoy;
                dFechaHoy=new Date();

                ePago oPago;
                eCalendarioPago oCalen;


                N = oNegResp_Pagos.ListaPagosCredito.size();

                for (i = 0; i <= oNegResp_Pagos.ListaPagosCredito.size() - 1; i++) {

                    oPago = new ePago();
                    oPago.dFechaData = dFechaHoy;
                    oPago.bPagadoHoy = false;
                    if (oNegResp_Pagos.ListaPagosCredito.get(i).sAmpliacion.substring(0, 1).compareTo("S") == 0) {
                        oPago.nPorAmpliar = 1;
                    } else {
                        oPago.nPorAmpliar = 0;
                    }
                    oPago.nAmpliado = 0;
                    oPago.cCodUsuCob = oNegResp_Pagos.ListaPagosCredito.get(i).cCodUsuCob;
                    oPago.cDireccionDom = oNegResp_Pagos.ListaPagosCredito.get(i).cDireccionDom;
                    oPago.cDirecNeg = oNegResp_Pagos.ListaPagosCredito.get(i).cDirecNeg;
                    oPago.cDoc = oNegResp_Pagos.ListaPagosCredito.get(i).cDoc;
                    oPago.cMovil = oNegResp_Pagos.ListaPagosCredito.get(i).cMovil;
                    oPago.cMovil2 = oNegResp_Pagos.ListaPagosCredito.get(i).cMovil2;
                    oPago.cNomcliente = oNegResp_Pagos.ListaPagosCredito.get(i).cNomcliente;
                    oPago.cRazonSocial = oNegResp_Pagos.ListaPagosCredito.get(i).cRazonSocial;
                    oPago.cReferencia = oNegResp_Pagos.ListaPagosCredito.get(i).cReferencia;
                    oPago.cZonaNegocio = oNegResp_Pagos.ListaPagosCredito.get(i).cZonaNegocio;
                    oPago.cZonaPersona = oNegResp_Pagos.ListaPagosCredito.get(i).cZonaPersona;
                    oPago.dFechaVenc = oNegResp_Pagos.ListaPagosCredito.get(i).dFechaVenc;
                    oPago.nCodAge = oNegResp_Pagos.ListaPagosCredito.get(i).nCodAge;
                    oPago.nCodCred = oNegResp_Pagos.ListaPagosCredito.get(i).nCodCred;
                    oPago.nDeudaAtrasada = oNegResp_Pagos.ListaPagosCredito.get(i).nDeudaAtrasada;
                    oPago.nDiasAtraso = oNegResp_Pagos.ListaPagosCredito.get(i).nDiasAtraso;
                    oPago.nLatitud = oNegResp_Pagos.ListaPagosCredito.get(i).nLatitud;
                    oPago.nLongitud = oNegResp_Pagos.ListaPagosCredito.get(i).nLongitud;
                    oPago.nMonto = oNegResp_Pagos.ListaPagosCredito.get(i).nMonto;
                    oPago.nMontoCancelaCredito = oNegResp_Pagos.ListaPagosCredito.get(i).nMontoCancelaCredito;
                    oPago.nMontoCancelaCuota = oNegResp_Pagos.ListaPagosCredito.get(i).nMontoCancelaCuota;
                    oPago.nNroProxCuota = oNegResp_Pagos.ListaPagosCredito.get(i).nNroProxCuota;
                    oPago.nPagoMinio = oNegResp_Pagos.ListaPagosCredito.get(i).nPagoMinio;
                    oPago.nPrestamo = oNegResp_Pagos.ListaPagosCredito.get(i).nPrestamo;
                    oPago.sAmpliacion = oNegResp_Pagos.ListaPagosCredito.get(i).sAmpliacion;
                    oPago.UltFecCob = oNegResp_Pagos.ListaPagosCredito.get(i).UltFecCob;

                    appDatabase.GetPagoDAO().update(oPago);

                    for (j = 0; j <= oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().size() - 1; j++) {
                        oCalen = new eCalendarioPago();
                        oCalen.nCapital = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nCapital;
                        oCalen.nCapPag = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nCapPag;
                        oCalen.nCodAge = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nCodAge;
                        oCalen.nCodCred = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nCodCred;
                        oCalen.nEstado = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nEstado;
                        oCalen.nIgv = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nIgv;
                        oCalen.nIgvPag = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nIgvPag;
                        oCalen.nInteres = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nInteres;
                        oCalen.nIntPag = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nIntPag;
                        oCalen.nNroCuota = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).nNroCuota;
                        oCalen.dFechaVenc = oNegResp_Pagos.ListaPagosCredito.get(i).getCalendario().get(j).dFechaVenc;

                        appDatabase.GetCalendarioPagoDAO().update(oCalen);

                    }
                }


                if (solcredpymeexcepcion.this.pd != null) {
                    solcredpymeexcepcion.this.pd.dismiss();
                }

                ValidaAplicaAmpliacion();

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {



                if (t instanceof IOException){

                    Toast.makeText(solcredpymeexcepcion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(solcredpymeexcepcion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }

                if (solcredpymeexcepcion.this.pd != null) {
                    solcredpymeexcepcion.this.pd.dismiss();
                }
                ValidaAplicaAmpliacion();
            }
        });


    }

    public void ValidaAplicaAmpliacion(){
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);

        List<ePago> P;
        appDatabase = AppDatabas.getIntance(this);
        P=appDatabase.GetPagoDAO().ListaPagosDeCliente(txtDocB.getText().toString().trim());


        if (P.size()>0){
            if (P.get(0).nMontoCancelaCredito==0.0){
                nCancelado=1;
            }else{
                nCancelado=0;
            }


            if (P.get(0).sAmpliacion.trim().substring(0,1).compareTo("S")==0 && sProd.trim().compareTo("8")!=0){
                //Cliente Aplica Para Ampliacion
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Cliente Aplica para una Ampliacion, Ofrescale un Nuevo Prestamo!!!, Cliente Desea Ampliar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                nAmpliado=1;
                                RecuperaDatosCliente();

                            }
                        })
                        .setNegativeButton("No",new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something
                                CerrarVentana();
                            }
                        })
                        .show();
            }else{
                nAmpliado=0;
                RecuperaDatosCliente();
            }

        }else{
            nAmpliado=0;
            RecuperaDatosCliente();
        }


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_solcredpymeexcepcion);

        nCancelado=0;
        TxtMontoPres=(EditText) findViewById(R.id.TxtMontoPres);
        TxtNumCuotas=(EditText) findViewById(R.id.TxtNumCuotas);
        lblcategoria=(TextView) findViewById(R.id.lblcategoria);
        lbltitulo=(TextView) findViewById(R.id.lbltitulo);
        lbltasacat=(TextView) findViewById(R.id.lbltasacat);
        CmdSolicitud = (Button) findViewById(R.id.CmdSolicitud);
        swsietedias=(Switch) findViewById(R.id.swsietedias);
        lblnumcuotas=(TextView) findViewById(R.id.lblnumcuotas);
        swexcepcion=(Switch) findViewById(R.id.swexcepcion);
        swtdesembancobilletera=(Switch) findViewById(R.id.swtdesembancobilletera);

        //ACTIVAR
        swexcepcion.setChecked(true);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");
        sProd=intent.getStringExtra("sProd");
        String sAmpliado;
        sAmpliado=intent.getStringExtra("nAmpliado");
        if(sAmpliado==null){
            sAmpliado="0";
        }
        nAmpliado=Integer.valueOf(sAmpliado);


        if (sProd!=null){
            if (sProd.compareTo("6")==0 || sProd.compareTo("7")==0 || sProd.compareTo("8")==0){
                lblnumcuotas.setText("Numero de Cuotas Semanales:");
            }else{
                lblnumcuotas.setText("Numero de Cuotas Diarias:");
            }
        }

        if(sProd.trim().compareTo("8")==0){
            lbltitulo.setText("CREDITO PARALELO SEMANAL");
            lbltitulo.setTextColor(Color.RED);
        }

        if(sProd.trim().compareTo("6")==0){
            lbltitulo.setText("CREDITO SEMANAL PYME GRANDE ");
            lbltitulo.setTextColor(Color.RED);
        }

        if(sProd.trim().compareTo("7")==0){
            lbltitulo.setText("CREDITO SEMANAL PYME PEQUEÑO ");
            lbltitulo.setTextColor(Color.RED);
        }

        ValidaUsuario();

        /*
        if (G.sRol.trim().compareTo("2")!=0 && G.sRol.trim().compareTo("1")!=0  && G.sRol.trim().compareTo("5")!=0){
            Toast.makeText(getApplicationContext(), "Solo Asesores y Promotores pueden acceder a esta opcion", Toast.LENGTH_LONG).show();
            this.finish();
        }*/

        if (vDoc!=null){
            if (vDoc.length()==8) {

                EditText txtData = (EditText)findViewById(R.id.TxtDoc);
                txtData.setText(vDoc);
                RecuperaDatosCliente();

            }
        }

        HabilitaPantalla(true);

    }

    public void RecuperaDatosCliente(){
        TextView lblData = (TextView)findViewById(R.id.LblCliente);
        lblData.setText("");

        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        if (txtDocB.getText().length()!= 8) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento debe ser de 8 digitos")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            txtDocB.requestFocus();
            return;
        }

        //final String Metodo = "RecuperaClienteSolCred";


        try {

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
            appDatabase = AppDatabas.getIntance(solcredpymeexcepcion.this);

            List<ePersona> P;
            P=appDatabase.GetPersonaDAO().ListaPersona(txtDoc.getText().toString().trim());
            List<eSolicitud> oSol;
            oSol=appDatabase.GetSolicitudDAO().ListaSolicitud(txtDoc.getText().toString().trim());

            if (P!=null){
                if(P.size()>0){

                    TextView lblData2= (TextView) findViewById(R.id.LblCliente);
                    lblData2.setText(P.get(0).cNombres + " " + P.get(0).cApellidos);
                    lblcategoria.setText(P.get(0).cCategoria);
                    if(P.get(0).nMontoMaximo==null){
                        lblData2= (TextView) findViewById(R.id.LblMontoMax);
                        lblData2.setText("1200");
                    }else{
                        if(P.get(0).nMontoMaximo==0.0){
                            lblData2= (TextView) findViewById(R.id.LblMontoMax);
                            lblData2.setText("1200");
                        }else{
                            lblData2= (TextView) findViewById(R.id.LblMontoMax);
                            lblData2.setText(String.valueOf(P.get(0).nMontoMaximo));
                        }
                    }

                    if (P.get(0).nPlazoMaximo == 0) {
                        lblData2 = (TextView) findViewById(R.id.lblPlazoMax);
                        lblData2.setText("60");
                    } else {
                        lblData2 = (TextView) findViewById(R.id.lblPlazoMax);
                        lblData2.setText(String.valueOf(P.get(0).nPlazoMaximo));
                    }


                    sTasa="23.00";
                    List<eTarifarioAgencia> T;
                    T=appDatabase.GetTarifarioagenciaDAO().ListaTarifario(Integer.valueOf(G.sCodAge),3);
                    if(T!=null){
                        if(T.size()>0){
                            sTasa=String.valueOf(T.get(0).nTasaComp);
                        }
                    }

                    //Carga Data de Solicitud
                    if(oSol.size()>0){
                        DecimalFormat DF;
                        DF=new DecimalFormat("#.00");
                        TxtMontoPres.setText(DF.format(oSol.get(0).nPrestamo));
                        TxtNumCuotas.setText(String.valueOf(oSol.get(0).nNumCuotas));
                    }


                    HabilitaPantalla(true);

                }else{

                    TextView lblData2= (TextView) findViewById(R.id.LblCliente);
                    lblData2.setText("");
                    lblcategoria.setText("N0");

                    lblData2= (TextView) findViewById(R.id.LblMontoMax);
                    lblData2.setText("1200");

                    lblData2 = (TextView) findViewById(R.id.lblPlazoMax);
                    lblData2.setText("60");


                    sTasa="23.00";
                    List<eTarifarioAgencia> T;
                    T=appDatabase.GetTarifarioagenciaDAO().ListaTarifario(Integer.valueOf(G.sCodAge),3);
                    if(T!=null){
                        if(T.size()>0){
                            sTasa=String.valueOf(T.get(0).nTasaComp);
                        }
                    }

                    Toast.makeText(solcredpymeexcepcion.this,"No se encontró a la persona",Toast.LENGTH_SHORT).show();
                    HabilitaPantalla(true);

                }
            }else{


                TextView lblData2= (TextView) findViewById(R.id.LblCliente);
                lblData2.setText("");
                lblcategoria.setText("N0");
                lblData2= (TextView) findViewById(R.id.LblMontoMax);
                lblData2.setText("1200");

                lblData2= (TextView) findViewById(R.id.lblPlazoMax);
                lblData2.setText("60");


                sTasa="23.00";
                List<eTarifarioAgencia> T;
                T=appDatabase.GetTarifarioagenciaDAO().ListaTarifario(Integer.valueOf(G.sCodAge),3);
                if(T!=null){
                    if(T.size()>0){
                        sTasa=String.valueOf(T.get(0).nTasaComp);
                    }
                }

                HabilitaPantalla(true);

                Toast.makeText(solcredpymeexcepcion.this,"No se encontró a la persona",Toast.LENGTH_SHORT).show();

            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void RecuperaDataSolCred(View view){
        //ValidaAplicaAmpliacion();
        RecuperaDataOnline();
    }

    public static boolean validarFecha(String fecha) {
        try {
            SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
            formatoFecha.setLenient(false);
            formatoFecha.parse(fecha);
        } catch (ParseException e) {
            return false;
        }
        return true;
    }

    public void RecuperaCuotaSimuladaOffLine(){


        try {


            EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);
            sPrestamo=txtData.getText().toString();
            if (isNumeric(sPrestamo)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Prestamo Incorrecto")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                txtData.requestFocus();
                return;
            }


            txtData = (EditText) findViewById(R.id.TxtNumCuotas);
            sCuotas=txtData.getText().toString();
            if (isNumeric(sCuotas)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Cuotas Incorrecto")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                txtData.requestFocus();
                return;
            }

            Double nMontoCuota;
            DecimalFormat df = new DecimalFormat("#.##");
            if (sProd.compareTo("6")==0 || sProd.compareTo("7")==0){
                nMontoCuota=G.MontoCuota_2(Double.valueOf(sPrestamo),Integer.valueOf(sCuotas),Double.valueOf(sTasa),1,G.GetTarifario(),6,7);

            }else{
                nMontoCuota=G.MontoCuota_2(Double.valueOf(sPrestamo),Integer.valueOf(sCuotas),Double.valueOf(sTasa),1,G.GetTarifario(),3,1);
            }
            nMontoCuota=Double.valueOf(df.format(nMontoCuota));
            if (sProd.compareTo("6")==0){
                nMontoCuota=nMontoCuota+4.5;
            }
            //sCodEval=obj1.getProperty(0).toString();
            TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
            lblData2.setText(String.valueOf(df.format(nMontoCuota)));


        } catch (Exception e) {
            Toast.makeText(solcredpymeexcepcion.this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }

    }

    public void RecuperaCuotaSimulada(View view){



        try {


            EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);
            sPrestamo=txtData.getText().toString();
            if (isNumeric(sPrestamo)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Prestamo Incorrecto")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                txtData.requestFocus();
                return;
            }


            txtData = (EditText) findViewById(R.id.TxtNumCuotas);
            sCuotas=txtData.getText().toString();
            if (isNumeric(sCuotas)==false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Cuotas Incorrecto")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                txtData.requestFocus();
                return;
            }


            Double nMontoCuota;
            DecimalFormat df = new DecimalFormat("#.##");
            nMontoCuota=G.MontoCuota_2(Double.valueOf(sPrestamo),Integer.valueOf(sCuotas),Double.valueOf(sTasa),1,G.GetTarifario(),3,1);
            nMontoCuota=Double.valueOf(df.format(nMontoCuota));
            //sCodEval=obj1.getProperty(0).toString();
            TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
            lblData2.setText(String.valueOf(df.format(nMontoCuota)));


        } catch (Exception e) {
            Toast.makeText(solcredpymeexcepcion.this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }

    }

    public Boolean ValidaDatos(){
        sComentarioExcepcion="";

        EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);

        if (sPrestamo==null){
            sPrestamo="0.00";
        }
        if(!isNumeric(sPrestamo.trim())){
            sPrestamo="0.00";
        }
        if (txtData.getText().toString().trim().compareTo(sPrestamo.trim())!=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo a Cambiado, Tiene que Volver a Calcular la Cuota")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            Button Boton=(Button) findViewById(R.id.cmdcalcular);

            Boton.requestFocus();
            return false;

        }
        if (sCuotas==null){
            sCuotas="0.00";
        }

        if(!isNumeric(sCuotas.trim())){
            sCuotas="0.00";
        }
        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        if (txtData.getText().toString().trim().compareTo(sCuotas.trim())!=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas a Cambiado, Tiene que Volver a Calcular la Cuota")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            Button Boton=(Button) findViewById(R.id.cmdcalcular);

            Boton.requestFocus();
            return false;

        }


        //Si existe documento
        txtData = (EditText) findViewById(R.id.TxtDoc);
        if (txtData.getText().toString().trim().length()==0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento Invalido")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            txtData.requestFocus();
            return false;
        }

        TextView lblData = (TextView) findViewById(R.id.LblCliente);
        if (lblData.getText().toString().trim().length()==0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Tiene que Buscar al Cliente")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();


            /*
            Button Boton=(Button) findViewById(R.id.cmdBuscar);
            Boton.setEnabled(true);
            Boton.requestFocus();
            */

            return false;

        }


        txtData = (EditText) findViewById(R.id.TxtMontoPres);
        if ( isNumeric( txtData.getText().toString().trim())==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo Invalido")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            txtData.requestFocus();
            return false;
        }

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        if ( isNumeric( txtData.getText().toString().trim())==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas Invalido ")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            txtData.requestFocus();
            return false;
        }

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        if ( Integer.valueOf(txtData.getText().toString().trim())!=1 && sProd=="4" ){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas de Consumo solo puede ser 1")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            txtData.requestFocus();
            return false;
        }

        TextView LblMontoCuota = (TextView) findViewById(R.id.LblMontoCuota);
        if (Double.parseDouble(LblMontoCuota.getText().toString())<=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Cuota Incorrecto")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            Button Boton=(Button) findViewById(R.id.cmdcalcular);

            Boton.requestFocus();
            return false;

        }

        /*
        lblData = (TextView) findViewById(R.id.LblMontoMax);
        if (Double.parseDouble(sPrestamo) > Double.parseDouble(lblData.getText().toString())){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo no puede ser mayor al establecido")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();
            return false;
        }
        */

        /*
        lblData = (TextView) findViewById(R.id.lblPlazoMax);
        if (Double.parseDouble(sCuotas) > Double.parseDouble(lblData.getText().toString())){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas no puede ser mayor al establecido")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();
            return false;
        }
        */

        //Validar que halla actualizado la persona y la evaluacion
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        appDatabase = AppDatabas.getIntance(solcredpymeexcepcion.this);

        if (nAmpliado==0 && sProd.trim().compareTo("8")!=0 ) {
            List<ePersona> P;
            P = appDatabase.GetPersonaDAO().ListaPersona(txtDocB.getText().toString().trim());
            if (P != null) {
                if (P.size() == 0) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setMessage("No se encontró a la Persona con el Documento digitado, por favor debe crear a la Persona antes de registrar la Solicitud")
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                    return false;
                } else {
                    if (P.get(0).nActualizado == 0) {

                        if(!swexcepcion.isChecked()) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(this);
                            builder.setMessage("No ha Actualizado los Datos de la Persona")
                                    .setTitle("Atención!!")
                                    .setCancelable(false)
                                    .setNeutralButton("Aceptar",
                                            new DialogInterface.OnClickListener() {
                                                public void onClick(DialogInterface dialog, int id) {
                                                    dialog.cancel();
                                                }
                                            });
                            AlertDialog alert = builder.create();
                            alert.show();
                            return false;
                        }else{
                            sComentarioExcepcion=sComentarioExcepcion+"No ha Actualizado los Datos de la Persona, ";
                        }
                    }
                }
            } else {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("No se encontró a la Persona con el Documento digitado, por favor debe crear a la Persona antes de registrar la Solicitud")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                return false;
            }

            List<eNegocio> E;
            E = appDatabase.GetNegocioDAO().ListaNegocio(txtDocB.getText().toString().trim());
            if (E != null) {
                if (E.size() == 0) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setMessage("No se encontró la Evaluacion del Negocio con el Documento digitado, por favor debe registrar la evaluacion del Negocio antes de registrar la Solicitud")
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();
                    return false;
                } else {
                    if (E.get(0).nActualizado == 0) {

                        if(!swexcepcion.isChecked()) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(this);
                            builder.setMessage("No ha Actualizado los Datos del Negocio")
                                    .setTitle("Atención!!")
                                    .setCancelable(false)
                                    .setNeutralButton("Aceptar",
                                            new DialogInterface.OnClickListener() {
                                                public void onClick(DialogInterface dialog, int id) {
                                                    dialog.cancel();
                                                }
                                            });
                            AlertDialog alert = builder.create();
                            alert.show();
                            return false;
                        }else{
                            sComentarioExcepcion=sComentarioExcepcion+"No ha Actualizado los Datos del Negocio, ";
                        }
                    }
                }
            } else {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("No se encontró la Evaluacion del Negocio con el Documento digitado, por favor debe registrar la evaluacion del Negocio antes de registrar la Solicitud")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                return false;
            }

        }

        if (lblcategoria.getText().toString().compareTo("C-") == 0 || lblcategoria.getText().toString().compareTo("B-") == 0  || lblcategoria.getText().toString().compareTo("A-") == 0  || lblcategoria.getText().toString().compareTo("V-") == 0  || lblcategoria.getText().toString().compareTo("N-") == 0  || lblcategoria.getText().toString().compareTo("RN")==0 || lblcategoria.getText().toString().compareTo("RN+")==0) {

            if(!swexcepcion.isChecked()) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("El cliente tiene Categoria Negativa por mal comportamiento de pago o está en Central Negativa")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                return false;
            }else{
                sComentarioExcepcion=sComentarioExcepcion + "CATEGORIA NEGATIVA: " + lblcategoria.getText().toString()+", ";
            }

        }


        //Valida que haya seleccionado un Banco
        if(swtdesembancobilletera.isChecked()){
            List<ePersona> P;
            String cDoc;
            txtDocB = (EditText)findViewById(R.id.TxtDoc);
            cDoc = txtDocB.getText().toString().trim();

            P = appDatabase.GetPersonaDAO().ListaPersona(cDoc);

            if (P.get(0).nCodBanco==0 || P.get(0).nCodBanco==1){
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Ha Seleccionado Desembolso por Banco o Billetera, En el Registro de Persona Debe Seleccionar un Banco o Billetera")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                return false;
            }

            if (P.get(0).cNroCtaAho.toString().length()==0){
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Ha Seleccionado Desembolso por Banco o Billetera, En el Registro de Persona Debe digitar el numero de cuenta del cliente")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                return false;
            }

            if (P.get(0).cNroCtaCCI.toString().length()==0){
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Ha Seleccionado Desembolso por Banco o Billetera, En el Registro de Persona Debe digitar el numero de CCI del cliente")
                        .setTitle("Atención!!")
                        .setCancelable(false)
                        .setNeutralButton("Aceptar",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                });
                AlertDialog alert = builder.create();
                alert.show();
                return false;
            }
        }

        return  true;
    }

    public void RecuperaCuotaONLINE(View v){

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=43;
        CC_Pagos.sToken="";
        CC_Pagos.cDoc=txtDoc.getText().toString().trim();
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.nCodAge=Integer.valueOf(G.sCodAge);


        if (sProd.compareTo("6")==0){
            CC_Pagos.nProd=6;
        }else {
            if(sProd.compareTo("7")==0) {
                CC_Pagos.nProd=7;
            }else{
                if(sProd.compareTo("8")==0) {
                    CC_Pagos.nProd=8;
                }else {
                    CC_Pagos.nProd = 3;
                }
            }
        }

        CC_Pagos.cCodCat=lblcategoria.getText().toString().trim();

        EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);
        sPrestamo=txtData.getText().toString();
        if (isNumeric(sPrestamo)==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo Incorrecto")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();
            txtData.requestFocus();
            return;
        }
        CC_Pagos.nPrestamo=Double.valueOf(sPrestamo);

        //***********************
        //Halla la tasa
        if (sProd.compareTo("6")==0){
            sTasa = "0.00";
            List<eTarifarioMicroSemanal> T;
            appDatabase = AppDatabas.getIntance(this);
            T = appDatabase.GetTarifarioMicroSemanalDAO().ListaTarifario(Integer.valueOf(G.sCodAge), lblcategoria.getText().toString().trim(), CC_Pagos.nPrestamo);
            if (T != null) {
                if (T.size() > 0) {
                    sTasa = String.valueOf(T.get(0).nTasaComp);
                    nPrestamoMax=T.get(0).nPrestamoFin;
                    nPrestamoMin=T.get(0).nPretamoIni;
                    nCuotasMin=T.get(0).nCuotasMin;
                    nCuotasMax=T.get(0).nCuotasMax;
                }
            }

            lbltasacat.setText(sTasa);
        }
        else {

            if (sProd.compareTo("7")==0 || sProd.compareTo("8")==0 ){

                sTasa = "0.00";
                List<eTarifarioMicroJuniorSemanal> T;
                appDatabase = AppDatabas.getIntance(this);
                T = appDatabase.GetTarifarioMicroJuniorSemanalDAO().ListaTarifario(Integer.valueOf(G.sCodAge), lblcategoria.getText().toString().trim(), CC_Pagos.nPrestamo);
                if (T != null) {
                    if (T.size() > 0) {
                        sTasa = String.valueOf(T.get(0).nTasaComp);
                        nPrestamoMax=T.get(0).nPrestamoFin;
                        nPrestamoMin=T.get(0).nPretamoIni;
                        nCuotasMin=T.get(0).nCuotasMin;
                        nCuotasMax=T.get(0).nCuotasMax;
                    }
                }

                lbltasacat.setText(sTasa);

            }
            else{
                sTasa = "0.00";
                List<eTarifarioMicro> T;
                appDatabase = AppDatabas.getIntance(this);
                T = appDatabase.GetTarifariomicroDAO().ListaTarifario(Integer.valueOf(G.sCodAge), lblcategoria.getText().toString().trim(), CC_Pagos.nPrestamo);
                if (T != null) {
                    if (T.size() > 0) {
                        sTasa = String.valueOf(T.get(0).nTasaComp);
                        nPrestamoMax = T.get(0).nPrestamoFin;
                        nPrestamoMin = T.get(0).nPretamoIni;
                        nCuotasMin = T.get(0).nCuotasMin;
                        nCuotasMax = T.get(0).nCuotasMax;

                    }
                }
            }
            lbltasacat.setText(sTasa);
        }
        if (isNumeric(sTasa)==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Tasa Incorrecta")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            return;
        }

        if ( Double.parseDouble(sTasa)<=0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Tasa Incorrecta")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            return;
        }

        //***********************

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        sCuotas=txtData.getText().toString();
        if (isNumeric(sCuotas)==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas Incorrecto")
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();
            txtData.requestFocus();
            return;
        }

        CC_Pagos.nCuotas=Integer.valueOf( sCuotas);

        //Valida Prestamo Maximo y Minimo
        if ( CC_Pagos.nPrestamo<nPrestamoMin || CC_Pagos.nPrestamo>nPrestamoMax){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Prestamo Solo puede estar entre " + String.valueOf(nPrestamoMin) + " y " + String.valueOf(nPrestamoMax))
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            return;
        }

        //Valida Cuotas Maximo y Minimo
        if ( CC_Pagos.nCuotas<nCuotasMin || CC_Pagos.nCuotas>nCuotasMax){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("El Numero de Cuotas solo puede estar entre " + String.valueOf(nCuotasMin) + " y " + String.valueOf(nCuotasMax))
                    .setTitle("Atención!!")
                    .setCancelable(false)
                    .setNeutralButton("Aceptar",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    dialog.cancel();
                                }
                            });
            AlertDialog alert = builder.create();
            alert.show();

            return;
        }


        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
                lblData2.setText(oNegResp_Pagos.sRespuesta);
                lbltasacat.setText(String.valueOf(oNegResp_Pagos.nTasaComp));

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){
                    Toast.makeText(solcredpymeexcepcion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(solcredpymeexcepcion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(solcredpymeexcepcion.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }

                RecuperaCuotaSimuladaOffLine();
            }
        });

    }

    public void EnviaSolisitudOnline( ){

        T= new dSolPyme ();
        List<ePersona> P;
        List<eNegocio> E;
        List<eNegocioImagenes> EI;

        /*
        if (nCancelado==1){
            nAmpliado=0;
        }
        */

        appDatabase = AppDatabas.getIntance(this);

        String cDoc;
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        cDoc = txtDocB.getText().toString().trim();

        P = appDatabase.GetPersonaDAO().ListaPersona(cDoc);
        E = appDatabase.GetNegocioDAO().ListaNegocio(cDoc);
        EI = appDatabase.GetNegocioimagenDAO().ListaNegocioImagenes(cDoc);

        //Persona
        T.cDoc = cDoc;
        T.cNombres = P.get(0).cNombres;
        T.cApellidos = P.get(0).cApellidos;
        T.cApeMaterno = P.get(0).cApeMaterno == null ? "" : P.get(0).cApeMaterno;
        T.cApeCasado = P.get(0).cApeCasado == null ? "" : P.get(0).cApeCasado;
        SimpleDateFormat F = new SimpleDateFormat("dd/MM/yyyy");
        T.dFechaNac = F.format(P.get(0).dFechaNac);
        T.cGenero = P.get(0).cCodGenero;
        T.cDireccionDom = P.get(0).cDirecDom;
        T.cReferenciaDom = P.get(0).cRefDirDom;
        T.cCodZonaDom = P.get(0).cZonaDom;
        T.cMovil1 = P.get(0).cMovil1;
        T.cDocConyuge = P.get(0).cDocConyuge;
        T.cTelFijo = P.get(0).cTelefFijo;
        T.sEstadoCiv = String.valueOf(P.get(0).nCodEstadoCiv).trim();
        T.sNumDep = String.valueOf(P.get(0).nNumDep);
        T.psNomBanco = P.get(0).cNomBanco;

        T.psNroCuenta = P.get(0).cNroCtaAho;

        T.nCodBanco=P.get(0).nCodBanco;

        if(P.get(0).cNroCtaCCI==null){
            T.psNroCuentaCCI="";
        }else{
            T.psNroCuentaCCI=P.get(0).cNroCtaCCI;
        }

        T.psTipoTarifario = P.get(0).sTipoTarifario;
        T.psProd = P.get(0).sProd;
        T.nActualizado = P.get(0).nActualizado;

        T.cNivelEducac = String.valueOf(P.get(0).cNivelEducac).trim();
        T.cTipoVivienda = String.valueOf(P.get(0).cTipoVivienda).trim();
        T.cTiempoResidencia = String.valueOf(P.get(0).cTiempoResidencia).trim();
        T.cExperienActiv = String.valueOf(P.get(0).cExperienActiv).trim();

        //Negocio
        T.nCodEval = 0;
        T.psNuevo = "1";
        if (E.size() > 0) {
            T.cRazonSocial = E.get(0).cRazonSocial;
            T.cDirecNeg = E.get(0).cDirecNeg;
            T.cCodZonaNeg = E.get(0).cCodZona;
            T.cCodActEcon = E.get(0).cCodActEcon;
            T.dFechaIniNeg = F.format(E.get(0).dFechaIniNeg);
            T.nNumTrab = String.valueOf(E.get(0).nNumTrab);
            T.nGastosFam = String.valueOf(E.get(0).nGastosMensFam);
            T.nGastosMen = String.valueOf(E.get(0).nMontoVentasDiarias);
            T.cReferNeg = E.get(0).cRefDirecNeg;
            T.cUser = G.sUser;
            T.cLatitud = String.valueOf(E.get(0).nLatitud);
            T.cLong = String.valueOf(E.get(0).nLongitud);
            T.cLatDomi = String.valueOf(E.get(0).nLatitudDomi);
            T.cLongDomi = String.valueOf(E.get(0).nLongitudDomi);
            T.nActualizadoNeg = E.get(0).nActualizado;
        } else {
            T.nActualizadoNeg = 0;
        }

        int i;
        T.oImagenes = new ArrayList<dFotosNegocio>();
        dFotosNegocio FN;

        for (i = 0; i <= EI.size() - 1; i++) {
            FN = new dFotosNegocio();
            FN.nCodFoto = 1;
            FN.nImg = EI.get(i).nImagen;
            T.oImagenes.add(FN);
        }

        eSolicitud Sol;
        Sol=new eSolicitud();

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
        Sol.cDoc= txtDoc.getText().toString().trim();

        txtDoc = (EditText) findViewById(R.id.TxtMontoPres);
        Sol.nPrestamo= Double.valueOf(txtDoc.getText().toString());

        txtDoc = (EditText) findViewById(R.id.TxtNumCuotas);
        Sol.nNumCuotas= Integer.valueOf(txtDoc.getText().toString());

        Sol.cCodUsuAna= G.GetUser();

        TextView LblData = (TextView) findViewById(R.id.LblMontoCuota);
        Sol.nMontoCuota=Double.valueOf(LblData.getText().toString());

        Sol.nTipoPlazo=1;

        LblData = (TextView) findViewById(R.id.LblCliente);
        Sol.cCliente=LblData.getText().toString().trim();

        Sol.nProd=Integer.valueOf(sProd);

        Sol.cNomProd="MICROEMPRESA";

        Sol.sFechaPago="01/01/2019";
        Sol.nAmpliado=nAmpliado;

        //Datos de Solicitud
        T.nIDSolicitud = -1;
        T.nPrestamo=String.valueOf(Sol.nPrestamo);
        T.nNumCuotas=String.valueOf(Sol.nNumCuotas);
        T.cCodUsuAna=String.valueOf(Sol.cCodUsuAna);
        T.nMontoCuota=String.valueOf(Sol.nMontoCuota);
        T.pnTipoPlazo=String.valueOf(Sol.nTipoPlazo);
        T.psFechaPago=Sol.sFechaPago;
        T.nAmpliado=Sol.nAmpliado;
        T.cUserSolicitud=G.sUser;
        T.psProd=sProd;
        if (swsietedias.isChecked()){
            T.nCampCuotasSinInt=1;
        }else{
            T.nCampCuotasSinInt=0;
        }

        if(swexcepcion.isChecked()){
            T.nExcepcion=1;
            T.cComentarioExcepcion=sComentarioExcepcion;
        }else{
            T.nExcepcion=0;
            T.cComentarioExcepcion="";
        }
        if(swtdesembancobilletera.isChecked()){
            T.bDesemnBanco=1;

        }else{
            T.bDesemnBanco=0;

        }

        restService_Pagos = new RestService();
        CC_Pagos = new inNegocio();

        CC_Pagos.nSolicitud = 86;
        CC_Pagos.sToken = "";
        CC_Pagos.sCodUsu = G.GetUser();
        CC_Pagos.oSolicitudPyme = T;
        CC_Pagos.cDoc = cDoc;

        CmdSolicitud.setEnabled(false);

        Call<outNegocio> Response = restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp_Pagos = response.body();

                Toast.makeText(solcredpymeexcepcion.this, oNegResp_Pagos.sRespuesta, Toast.LENGTH_SHORT).show();

                if(oNegResp_Pagos.nResultado==1) {
                    RegistraSolicitudOffLine(true);
                    CerrarVentana();
                }


                CmdSolicitud.setEnabled(true);

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                RegistraSolicitudOffLine(false);

                CmdSolicitud.setEnabled(true);

                if (t instanceof IOException) {
                    Toast.makeText(solcredpymeexcepcion.this, "No hay conexion a Internet", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(solcredpymeexcepcion.this, t.getMessage().toString(), Toast.LENGTH_SHORT).show();
                    Toast.makeText(solcredpymeexcepcion.this, "Error en el Servidor Principal", Toast.LENGTH_SHORT).show();
                }
                CerrarVentana();
            }
        });

    }

    public void RegistraSolicitudOffLine(Boolean bSalioOnline){
        eSolicitud S;
        S=new eSolicitud();

        try {


            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
            S.cDoc= txtDoc.getText().toString().trim();

            txtDoc = (EditText) findViewById(R.id.TxtMontoPres);
            S.nPrestamo= Double.valueOf(txtDoc.getText().toString());

            txtDoc = (EditText) findViewById(R.id.TxtNumCuotas);
            S.nNumCuotas= Integer.valueOf(txtDoc.getText().toString());

            S.cCodUsuAna= G.GetUser();

            TextView LblData = (TextView) findViewById(R.id.LblMontoCuota);
            S.nMontoCuota=Double.valueOf(LblData.getText().toString());

            S.nTipoPlazo=1;

            LblData = (TextView) findViewById(R.id.LblCliente);
            S.cCliente=LblData.getText().toString().trim();

            S.nProd=Integer.valueOf(sProd);

            S.cNomProd="MICROEMPRESA";

            S.sFechaPago="01/01/2019";
            S.nAmpliado=nAmpliado;

            if (bSalioOnline){
                S.nEnviado=1;
                S.nEnvioCorrecto=1;
            } else{
                S.nEnviado=0;
                S.nEnvioCorrecto=0;
            }

            appDatabase = AppDatabas.getIntance(solcredpymeexcepcion.this);

            List<eSolicitud> dSol;
            dSol=appDatabase.GetSolicitudDAO().ListaSolicitud(S.cDoc);
            if (dSol.size()>0){
                S.nID=dSol.get(0).nID;
                appDatabase.GetSolicitudDAO().update(S);
            }else {
                appDatabase.GetSolicitudDAO().insert(S);
            }
            Toast.makeText(solcredpymeexcepcion.this,"Registro de Solicitud Correcto",Toast.LENGTH_SHORT).show();
            this.finish();



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void RegistraSolCred(View view){


        if (ValidaDatos()==false){

            return;
        }

        EnviaSolisitudOnline();


    }

    public static boolean isNumeric(String str)
    {
        try
        {
            double d = Double.parseDouble(str);
        }
        catch(NumberFormatException nfe)
        {
            return false;
        }
        return true;
    }

    public void HabilitaPantalla(Boolean pHab){

        EditText txtData = (EditText) findViewById(R.id.TxtDoc);
        txtData.setEnabled(!pHab);


        Button Boton= (Button) findViewById(R.id.CmdBuscarCli);
        Boton.setEnabled(!pHab);

        Boton= (Button) findViewById(R.id.CmdNuevaBusqueda);
        Boton.setEnabled(pHab);

        txtData = (EditText) findViewById(R.id.TxtMontoPres);
        txtData.setEnabled(pHab);

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        txtData.setEnabled(pHab);

        if (sProd.compareTo("4")==0){
            txtData.setText("1");
            txtData.setEnabled(false);
        }

        Boton= (Button) findViewById(R.id.cmdcalcular);
        Boton.setEnabled(pHab);

        Boton= (Button) findViewById(R.id.CmdSolicitud);
        Boton.setEnabled(pHab);

        /*
        if (lblcategoria.getText().toString().trim().compareTo("N0")==0 ){
            swsietedias.setEnabled(true);
        }else{
            swsietedias.setChecked(false);
            swsietedias.setEnabled(false);
        }*/
    }

    public void LimpiaPantalla(){
        EditText txtData = (EditText) findViewById(R.id.TxtDoc);
        txtData.setText("");

        TextView lblData = (TextView) findViewById(R.id.LblCliente);
        lblData .setText("");

        lblData = (TextView) findViewById(R.id.LblMontoMax);
        lblData .setText("0.00");

        lblData = (TextView) findViewById(R.id.lblPlazoMax);
        lblData .setText("0");

        txtData = (EditText) findViewById(R.id.TxtMontoPres);
        txtData.setText("");

        txtData = (EditText) findViewById(R.id.TxtNumCuotas);
        txtData.setText("1");

        lblData = (TextView) findViewById(R.id.LblMontoCuota);
        lblData .setText("0.00");


    }

    public void NuevaBusqueda(View view){

        HabilitaPantalla(false);
        LimpiaPantalla();

    }

    public void LlamaPersona(View view){
        Intent intent = new Intent(this, Persona.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", sProd);
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        intent.putExtra("sDoc",txtDocB.getText().toString().trim());
        if(swtdesembancobilletera.isChecked()){
            intent.putExtra("bDesemACuenta",  true); // nsilva 2026
        }else{
            intent.putExtra("bDesemACuenta",  false); // nsilva 2026

        }
        startActivity(intent);

    }

    public void LlamaNegocio(View view){

        if (sProd.compareTo("4")==0){
            Intent intent = new Intent(this, EvaluacionConsumo.class);
            intent.putExtra("DatosGloables", G);
            EditText txtDocB = (EditText) findViewById(R.id.TxtDoc);
            intent.putExtra("vDoc", txtDocB.getText().toString().trim());
            startActivity(intent);
        }
        else {
            Intent intent = new Intent(this, Negocio.class);
            intent.putExtra("DatosGloables", G);
            EditText txtDocB = (EditText) findViewById(R.id.TxtDoc);
            intent.putExtra("vDoc", txtDocB.getText().toString().trim());
            startActivity(intent);
        }
    }

}
