package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eTarifarioMicro;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistraAprobacion extends AppCompatActivity {
    public ClaseGlobal G;
    public String sDNI;
    public String sCodAge;
    public String sCodCred;
    public String sLatitud;
    public String sLongitud;
    public List<String> ArrTamanoNeg;
    public String sValorTamNeg;
    public String sClicTamNeg;
    public String psTarifario;
    public String sProd;

    private ProgressDialog pd = null;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    public void LLamaRecordCliente(View v){

        Intent intent = new Intent(this, recorcliente.class);
        intent.putExtra("onegresp", oNegResp);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);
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
        setContentView(R.layout.activity_registra_aprobacion);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDNI=intent.getStringExtra("sDNI");

        ValidaUsuario("4");

        EditText TxtMontoPres = (EditText) findViewById(R.id.txtprestamo);
        TxtMontoPres.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before,
                                      int count) {
                TextView LblMontoCuota = (TextView) findViewById(R.id.txtMontoCuota);
                LblMontoCuota.setText("0.00");

                TextView txtNetoDesemb = (TextView) findViewById(R.id.txtNetoDesemb);
                txtNetoDesemb.setText("0.00");
            }

            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {

            }

            public void afterTextChanged(Editable s) {

            }
        });



        EditText TxtNumCuotas = (EditText) findViewById(R.id.txtcuotas);
        TxtNumCuotas.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before,
                                      int count) {
                TextView LblMontoCuota = (TextView) findViewById(R.id.txtMontoCuota);
                LblMontoCuota.setText("0.00");
            }

            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {

            }

            public void afterTextChanged(Editable s) {

            }
        });

        CargaDatos();
        CargaRecordCliente();
        //Carga Tamaños de Negocio

        CargaTamanoNegocio();
        Spinner spTamNeg = (Spinner)findViewById(R.id.spTamNeg);
        spTamNeg.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // your code here
                if (position<0){
                    sValorTamNeg="";
                }
                else {
                    sValorTamNeg = ArrTamanoNeg.get(position).substring(ArrTamanoNeg.get(position).length() - 5).trim();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
                sValorTamNeg="";
            }

        });

        sClicTamNeg="0";

        spTamNeg.setOnTouchListener(new View.OnTouchListener(){

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                sClicTamNeg="1";
                return false;
            }

        });

        sValorTamNeg="";

    }

    public void CargaTamanoNegocio(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=64;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    ArrTamanoNeg=new ArrayList<>();

                    Integer i;
                    for (i=0;i<=oNegResp.oCatalogocodigos_2.size()-1 ;i++){

                        ArrTamanoNeg.add(oNegResp.oCatalogocodigos_2.get(i).cDescripcion);
                    }

                    if(ArrTamanoNeg.size()>0) {
                        Spinner spTamNeg = (Spinner) findViewById(R.id.spTamNeg);
                        ArrayAdapter adapterGen = new ArrayAdapter<String>(RegistraAprobacion.this, android.R.layout.simple_spinner_dropdown_item, ArrTamanoNeg);
                        spTamNeg.setAdapter(adapterGen);
                        spTamNeg.setSelection(-1);
                    }

                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(RegistraAprobacion.this);
                    builder.setMessage(S)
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

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {


                if (t instanceof IOException){

                    Toast.makeText(RegistraAprobacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(RegistraAprobacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(RegistraAprobacion.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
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

    public boolean ValidaDatos(){

        if (sClicTamNeg.trim().compareTo("0")==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Hacer Clic en un valor del Tamaño de Negocio")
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

            Spinner spTamNeg = (Spinner)findViewById(R.id.spTamNeg);
            spTamNeg.requestFocus();
            return  false;

        }


        if (sValorTamNeg.trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Seleccionar un valor del Tamaño de Negocio")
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

            Spinner spTamNeg = (Spinner)findViewById(R.id.spTamNeg);
            spTamNeg.requestFocus();
            return  false;

        }

        TextView txtprestamo = (TextView)findViewById(R.id.txtprestamo);

        if (!isNumeric(txtprestamo.getText().toString().trim())){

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

            txtprestamo.requestFocus();
            return  false;
        }

        TextView txtpresmax = (TextView)findViewById(R.id.txtpresmax);

        if (Double.parseDouble(txtprestamo.getText().toString())>Double.parseDouble(txtpresmax.getText().toString())){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Prestamo No puede ser mayor al Prestamo Maximo que se puede otorgar")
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

            txtprestamo.requestFocus();
            return  false;
        }


        TextView txtcuotas = (TextView)findViewById(R.id.txtcuotas);


        if (!isNumeric(txtcuotas.getText().toString().trim())){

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

            txtprestamo.requestFocus();
            return  false;
        }


        txtcuotas = (EditText) findViewById(R.id.txtcuotas);
        if ( Double.parseDouble(txtcuotas.getText().toString().trim())!=1 && sProd=="4" ){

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

            txtcuotas.requestFocus();
            return false;
        }


        TextView txtCuotasMax = (TextView)findViewById(R.id.txtCuotasMax);

        if (Double.parseDouble(txtcuotas.getText().toString())>Double.parseDouble(txtCuotasMax.getText().toString())){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Cuotas No puede ser mayor al Numero de Cuotas Maxima permitida")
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

            txtcuotas.requestFocus();
            return  false;
        }


        TextView txtMontoCuota = (TextView)findViewById(R.id.txtMontoCuota);

        if (!isNumeric(txtMontoCuota.getText().toString().trim())){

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

            txtprestamo.requestFocus();
            return  false;
        }

        if (Double.valueOf(txtMontoCuota.getText().toString().trim()).doubleValue()<=0){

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

            txtprestamo.requestFocus();
            return  false;
        }


        return  true;
    }

    public void CargaRecordCliente(){

        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

        restService= new RestService();
        CC= new inNegocio();

        CC.sCodUsu=G.sUser;
        CC.nSolicitud=18;
        CC.sToken="";
        CC.cDoc=sDNI;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, Response<outNegocio> response) {

                String S;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if (RegistraAprobacion.this.pd != null) {
                    RegistraAprobacion.this.pd.dismiss();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable throwable) {
                String E;
                E=throwable.getMessage();
            }


        });



    }
    public void CargaDatos(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=60;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.cDoc=sDNI;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    TextView txtDNI = (TextView)findViewById(R.id.txtDNINomApe);
                    txtDNI.setText(sDNI);

                    TextView txtNomApe = (TextView)findViewById(R.id.txtNomApe);
                    txtNomApe.setText(oNegResp.oDatosAprobacion.cApeNom);

                    TextView txtasesor = (TextView)findViewById(R.id.txtasesor);
                    txtasesor.setText(oNegResp.oDatosAprobacion.cCodUsuCob);

                    TextView txtcomentario = (TextView)findViewById(R.id.txtcomentario);
                    txtcomentario.setText(oNegResp.oDatosAprobacion.psComenVerfi);

                    TextView txtusuverif = (TextView)findViewById(R.id.txtusuverif);
                    txtusuverif.setText(oNegResp.oDatosAprobacion.cCodUsuVerif);

                    TextView txtfecverif = (TextView)findViewById(R.id.txtfecverif);
                    txtfecverif.setText(oNegResp.oDatosAprobacion.dFechaVerif);

                    TextView txtdiasatraso = (TextView)findViewById(R.id.txtdiasatraso);
                    txtdiasatraso.setText(oNegResp.oDatosAprobacion.nDiasAtraso);

                    TextView txtpresmax = (TextView)findViewById(R.id.txtpresmax);
                    txtpresmax.setText(oNegResp.oDatosAprobacion.PrestamoMax);

                    TextView txtCuotasMax = (TextView)findViewById(R.id.txtCuotasMax);
                    txtCuotasMax.setText(oNegResp.oDatosAprobacion.CuotasMax);

                    TextView txttasa = (TextView)findViewById(R.id.txttasa);
                    txttasa.setText(oNegResp.oDatosAprobacion.Tasa);

                    TextView txtDeudaActual = (TextView)findViewById(R.id.txtDeudaActual);
                    txtDeudaActual.setText(oNegResp.oDatosAprobacion.nSaldoActual);

                    TextView txtMontoPagoProm = (TextView)findViewById(R.id.txtMontoPagoProm);
                    txtMontoPagoProm.setText(oNegResp.oDatosAprobacion.nMontoPagoUltimo);

                    TextView txtprestamo = (TextView)findViewById(R.id.txtprestamo);
                    txtprestamo.setText(oNegResp.oDatosAprobacion.nPrestamo);

                    TextView txtcuotas = (TextView)findViewById(R.id.txtcuotas);
                    txtcuotas.setText(oNegResp.oDatosAprobacion.nCuotas);

                    sCodAge=oNegResp.oDatosAprobacion.nCodAge;
                    sCodCred=oNegResp.oDatosAprobacion.nCodCred;
                    sLatitud=oNegResp.oDatosAprobacion.Latitud;
                    sLongitud=oNegResp.oDatosAprobacion.nLongitud;

                    txtcomentario = (TextView)findViewById(R.id.txtrefvecino1);
                    txtcomentario.setText(oNegResp.oDatosAprobacion.cReferVecino1);

                    txtcomentario = (TextView)findViewById(R.id.txtrefvecino2);
                    txtcomentario.setText(oNegResp.oDatosAprobacion.cReferVecino2);

                    txtcomentario = (TextView)findViewById(R.id.txtrefvecino3);
                    txtcomentario.setText(oNegResp.oDatosAprobacion.cReferVecino3);

                    psTarifario=oNegResp.oDatosAprobacion.pnTarifario;

                    txtcomentario = (TextView)findViewById(R.id.txtRespCall);
                    txtcomentario.setText(oNegResp.oDatosAprobacion.cResultadoCall);

                    txtcomentario = (TextView)findViewById(R.id.txtProd);
                    txtcomentario.setText(oNegResp.oDatosAprobacion.cNomProd);

                    TextView txtAmpliacion = (TextView)findViewById(R.id.lblampliacion);
                    txtAmpliacion.setText(oNegResp.oDatosAprobacion.bAmpliado);

                    TextView txtsaldoant = (TextView)findViewById(R.id.lblsaldoant);
                    txtsaldoant.setText("Saldo Vigente: " + oNegResp.oDatosAprobacion.SaldoAnterior);

                    TextView lblcategoria = (TextView)findViewById(R.id.lblcategoria);
                    lblcategoria.setText(oNegResp.oDatosAprobacion.cCategoria2);



                    sProd=oNegResp.oDatosAprobacion.nProd;


                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(RegistraAprobacion.this);
                    builder.setMessage(S)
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

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {


                if (t instanceof IOException){

                    Toast.makeText(RegistraAprobacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(RegistraAprobacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(RegistraAprobacion.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });



    }

    public void CerrarVentana(){
        this.finish();
    }

    public void RecuperaCuotaSimulada2(View view){
        String sTasa;

        TextView lblcategoria = (TextView)findViewById(R.id.lblcategoria);
        EditText txtprestamotarif = (EditText) findViewById(R.id.txtprestamo);

        sTasa="0.00";
        List<eTarifarioMicro> T;
        appDatabase = AppDatabas.getIntance(this);
        T=appDatabase.GetTarifariomicroDAO().ListaTarifario(Integer.valueOf(G.sCodAge),lblcategoria.getText().toString().trim(),Double.parseDouble(txtprestamotarif.getText().toString().trim()));
        if(T!=null){
            if(T.size()>0){
                sTasa=String.valueOf(T.get(0).nTasaComp);
            }
        }

        TextView txttasa = (TextView) findViewById(R.id.txttasa);
        txttasa.setText(sTasa);



        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=61;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        EditText txtData = (EditText) findViewById(R.id.txtprestamo);
        String sPrestamo=txtData.getText().toString();
        CC.nPrestamo=Double.valueOf(sPrestamo);
        String sCuotas;
        txtData = (EditText) findViewById(R.id.txtcuotas);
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

        DecimalFormat D;
        D=new DecimalFormat("#0");
        sCuotas=D.format(Double.valueOf(sCuotas));

        CC.nCuotas=Integer.valueOf(sCuotas);

        txttasa = (TextView) findViewById(R.id.txttasa);
        sTasa=txttasa.getText().toString().trim();
        CC.nTasa=Double.valueOf(sTasa);
        CC.nProd= Integer.valueOf(sProd);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    TextView lblData2= (TextView) findViewById(R.id.txtMontoCuota);
                    lblData2.setText(oNegResp.sRespuesta);

                    TextView txtDeudaActual = (TextView) findViewById(R.id.txtDeudaActual);
                    EditText txtprestamo = (EditText) findViewById(R.id.txtprestamo);


                    double nNetoPrestamo = Double.parseDouble(txtprestamo.getText().toString())-Double.parseDouble(txtDeudaActual.getText().toString());


                    TextView txtNetoDesemb = (TextView) findViewById(R.id.txtNetoDesemb);
                    txtNetoDesemb.setText(String.valueOf(nNetoPrestamo));


                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(RegistraAprobacion.this);
                    builder.setMessage(S)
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

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {


                if (t instanceof IOException){

                    Toast.makeText(RegistraAprobacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(RegistraAprobacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(RegistraAprobacion.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });



    }

    public void EjecutaAprobacion(){



        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=62;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.oAprobacion=new clsAprobacionRegistro();
        CC.oAprobacion.psCodage=sCodAge;
        CC.oAprobacion.psCodCred=sCodCred;
        CC.oAprobacion.psComentario="";
        EditText txtprestamo = (EditText)findViewById(R.id.txtprestamo);
        CC.oAprobacion.psPrestamo=txtprestamo.getText().toString().trim();

        EditText txtcuotas = (EditText)findViewById(R.id.txtcuotas);
        CC.oAprobacion.psCuotas=txtcuotas.getText().toString().trim();

        TextView txtMontoCuota = (TextView)findViewById(R.id.txtMontoCuota);
        CC.oAprobacion.psMontoCuota=txtMontoCuota.getText().toString().trim();

        CC.oAprobacion.psCodUsu=G.GetUser();
        CC.oAprobacion.pnCodTamNeg=sValorTamNeg;


        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    AlertDialog.Builder builder = new AlertDialog.Builder(RegistraAprobacion.this);
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            CerrarVentana();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();


                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(RegistraAprobacion.this);
                    builder.setMessage(S)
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

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {


                if (t instanceof IOException){

                    Toast.makeText(RegistraAprobacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(RegistraAprobacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(RegistraAprobacion.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });


    }

    public void RegistraRechazo(View v){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Rechazar el Credíto, Desea continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        //Yes button clicked, do something

                        EjecutaRechazo();

                    }
                })
                .setNegativeButton("No", null)						//Do nothing on no
                .show();



}

    public void EjecutaRechazo(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=63;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.nCodAge=Integer.valueOf(sCodAge);
        CC.nCodcred=Integer.valueOf(sCodCred);

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    AlertDialog.Builder builder = new AlertDialog.Builder(RegistraAprobacion.this);
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            CerrarVentana();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();


                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(RegistraAprobacion.this);
                    builder.setMessage(S)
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

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {


                if (t instanceof IOException){

                    Toast.makeText(RegistraAprobacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(RegistraAprobacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(RegistraAprobacion.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });

    }

    public void RegistraAprobacion(View v){


        if (!ValidaDatos()){

            return;

        }

        TextView txtMontoPagoProm = (TextView) findViewById(R.id.txtMontoPagoProm);
        double nMontoPagoProm = Double.parseDouble(txtMontoPagoProm.getText().toString());

        TextView txtMontoCuota = (TextView) findViewById(R.id.txtMontoCuota);
        double nMontoCuota = Double.parseDouble(txtMontoCuota.getText().toString());

        if (nMontoCuota>nMontoPagoProm){

            //Put up the Yes/No message box
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder
                    .setTitle("Atencion!!!")
                    .setMessage("El Monto de Pago Promedio del Cliente es Menor a la Nueva Cuota que se le va a Dar, Desea continuar con la Aprobacion?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            //Yes button clicked, do something

                            EjecutaAprobacion();

                        }
                    })
                    .setNegativeButton("No", null)						//Do nothing on no
                    .show();


        } else{

            EjecutaAprobacion();
        }




    }

    public void LLamaVerFoto(View v){
        Intent intent = new Intent(this, verfotoverificacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("DNI", sDNI);

        startActivity(intent);

    }


    public void LlamaAMapa(View view){
        String sLatitudAct;
        String sLongitudAct;
        Double dLat;
        Double dLong;
        dLat=Double.valueOf(sLatitud).doubleValue();
        dLong=Double.valueOf(sLongitud).doubleValue();
        dLat=dLat-0.0001;
        sLatitudAct=dLat.toString();
        sLongitudAct=dLong.toString();

        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        //Uri.parse("https://www.google.com/maps/@" +sLatitud+","+sLongitud+",18z"));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        startActivity(intent);


    }

    public void LlamaVerFotos(View view){

        Intent intent = new Intent(this, VerFotos.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("nCodAge", sCodAge);
        intent.putExtra("nCodCred", sCodCred);

        startActivity(intent);



    }

}
