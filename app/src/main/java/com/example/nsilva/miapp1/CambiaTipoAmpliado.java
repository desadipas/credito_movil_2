package com.example.nsilva.miapp1;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dSolPyme;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.fraaprobacion;

import org.w3c.dom.Text;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class CambiaTipoAmpliado extends AppCompatActivity {
    public ClaseGlobal G;

    EditText txtcred;

    TextView lblDoc;
    TextView Lblcliente;
    TextView lblprestamo;
    TextView lblanalista;
    TextView lblestado;
    TextView lbptipocred;
    Switch swampliado;
    Button cmdactualizar;
    TextView lbproducto;
    Spinner spproducto;
    Button cmdcambiaprod;
    TextView lbltasa;
    EditText txttasa;
    Button cmdsolicitartasa;
    Button cmdlinkkeynua;
    TextView lbllinkkeynua;
    EditText txtdni;
    Button cmdbuscarcliente;
    Spinner spcreditos;
    ArrayAdapter adapterGenCred;

    int nEstado;
    AppDatabas appDatabase;
    public List<String> ArrProductos;
    public List<String> ArrCreditos;

    public String sCodCred;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambia_tipo_ampliado);

        Intent intent = getIntent();
        G = (ClaseGlobal) getIntent().getExtras().getSerializable("DatosGloables");


        sCodCred=(String)getIntent().getStringExtra("sCodCred");

        if(sCodCred == null){
            sCodCred="";
        }


        ValidaUsuario("4");

        txtcred= (EditText)findViewById(R.id.txtcred);

        lblDoc= (TextView)findViewById(R.id.lblDoc);
        Lblcliente= (TextView)findViewById(R.id.Lblcliente);
        lblprestamo= (TextView)findViewById(R.id.lblprestamo);
        lblanalista= (TextView)findViewById(R.id.lblanalista);
        lblestado= (TextView)findViewById(R.id.lblestado);
        lbptipocred= (TextView)findViewById(R.id.lbptipocred);
        swampliado= (Switch)findViewById(R.id.swampliado);
        cmdactualizar= (Button)findViewById(R.id.cmdactualizar);
        lbproducto= (TextView)findViewById(R.id.lbproducto);
        spproducto= (Spinner)findViewById(R.id.spproducto);
        cmdcambiaprod= (Button)findViewById(R.id.cmdcambiaprod);
        lbltasa= (TextView)findViewById(R.id.lbltasa);
        txttasa= (EditText)findViewById(R.id.txttasa);
        cmdsolicitartasa= (Button)findViewById(R.id.cmdsolicitartasa);
        cmdlinkkeynua= (Button)findViewById(R.id.cmdlinkkeynua);
        lbllinkkeynua= (TextView)findViewById(R.id.lbllinkkeynua);
        txtdni= (EditText)findViewById(R.id.txtdni);
        cmdbuscarcliente= (Button) findViewById(R.id.cmdbuscarcliente);
        spcreditos= (Spinner) findViewById(R.id.spcreditos);


        CargaProductos();
        ArrayAdapter adapterGen = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrProductos);
        spproducto.setAdapter(adapterGen);


        cmdbuscarcliente.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                RecupeaCreditosDelCliente();

            }
        });



        cmdactualizar.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(!ValidaDatos()){
                    return;
                }
                ActualizaTipoAmpliado();

            }
        });

        cmdcambiaprod.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(!ValidaDatos()){
                    return;
                }

                CambioProd();

            }
        });

        cmdsolicitartasa.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(!ValidaDatos()){
                    return;
                }

                CambioTasa();

            }
        });

        cmdlinkkeynua.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                EjecutaLinkKeybua();

            }
        });

        lbllinkkeynua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("texto", lbllinkkeynua.getText().toString());
                clipboard.setPrimaryClip(clip);

                Toast.makeText(CambiaTipoAmpliado.this, "Texto copiado", Toast.LENGTH_SHORT).show();
            }
        });

        spcreditos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String seleccionado = parent.getItemAtPosition(position).toString();
                Toast.makeText(CambiaTipoAmpliado.this, "Seleccionaste: " + seleccionado, Toast.LENGTH_SHORT).show();
                txtcred.setText(seleccionado);
                RecupeaDatosCredito();
                txtcred.setEnabled(false);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Opcional
            }
        });


        if(sCodCred.trim().length()>0){
            txtcred.setText(sCodCred);
            RecupeaDatosCredito();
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
                    if (oNegResp.nResultado==2 ){
                        Toast.makeText(CambiaTipoAmpliado.this , S, Toast.LENGTH_LONG).show();
                        finish();
                    }

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException) {

                    Toast.makeText(CambiaTipoAmpliado.this , t.getMessage(), Toast.LENGTH_LONG).show();
                    finish();

                } else {
                    Toast.makeText(CambiaTipoAmpliado.this , t.getMessage(), Toast.LENGTH_LONG).show();
                    finish();

                }
            }
        });


    }

    public boolean ValidaDatos(){

        if(nEstado!=1){
            Toast.makeText(CambiaTipoAmpliado.this,"Los Cambios solo se pueden hacer antes de la aprobacion",Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    public void EjecutaLinkKeybua(){


        RestService restService;
        inNegocio CC;


        if(!G.isNumeric( txtcred.getText().toString().trim())){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Credito Incorrecto")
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
            txtcred.requestFocus();
            return;
        }

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();


        CC.nSolicitud = 138;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.nCodcred=Integer.parseInt( txtcred.getText().toString().trim());



        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.nResultado==1 ){

                    lbllinkkeynua.setText(oNegResp.sRespuesta);
                    Toast.makeText(CambiaTipoAmpliado.this,"Se Recuperó el Link Correctamente",Toast.LENGTH_SHORT).show();

                }else{
                    lbllinkkeynua.setText("");
                    Toast.makeText(CambiaTipoAmpliado.this,"Error en la carga de datos",Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                Toast.makeText(CambiaTipoAmpliado.this,t.getMessage(),Toast.LENGTH_SHORT).show();
            }
        });

    }

    public void CargaProductos(){
        appDatabase = AppDatabas.getIntance(CambiaTipoAmpliado.this);

        List<eCatalogocodigos> ListaCat;
        ListaCat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1019,"1019");


        ArrProductos=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaCat.size()-1;i++){

            ArrProductos.add( String.format("%1$-100s",ListaCat.get(i).cDescripcion)+ListaCat.get(i).cValor);
        }

    }

    public void CambioTasa(){

        String sCambio;

        sCambio=spproducto.getSelectedItem().toString().substring(0,50).trim();

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(CambiaTipoAmpliado.this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Solicitar Tasa Preferencial, Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        return;

                    }
                })
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        EjecutaCambioTasa();

                        return;

                    }
                })
                .show();
    }

    public void EjecutaCambioTasa(){


        RestService restService;
        inNegocio CC;


        if(!G.isNumeric( txtcred.getText().toString().trim())){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Credito Incorrecto")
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
            txtcred.requestFocus();
            return;
        }

        if(txttasa.getText().toString().length()==0){
            Toast.makeText(CambiaTipoAmpliado.this,"Valor de la Tasa Incorrecta",Toast.LENGTH_SHORT).show();
            return;
        }
        if(!G.isNumeric(txttasa.getText().toString())){
            Toast.makeText(CambiaTipoAmpliado.this,"Valor de la Tasa Incorrecta",Toast.LENGTH_SHORT).show();
            return;
        }

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();


        CC.nSolicitud = 137;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.nCodcred=Integer.parseInt( txtcred.getText().toString().trim());
        CC.oSolicitudPyme=new dSolPyme();
        CC.oSolicitudPyme.nPrestamo = txttasa.getText().toString();


        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.nResultado==1 ){

                    RecupeaDatosCredito();
                    Toast.makeText(CambiaTipoAmpliado.this,"Actualizacion Correcta",Toast.LENGTH_SHORT).show();

                }else{
                    Toast.makeText(CambiaTipoAmpliado.this,"Error en la carga de datos",Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                Toast.makeText(CambiaTipoAmpliado.this,t.getMessage(),Toast.LENGTH_SHORT).show();
            }
        });

    }

    public void EjecutaCambioProd(){
        //Integer.valueOf(spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim());


        RestService restService;
        inNegocio CC;


        if(!G.isNumeric( txtcred.getText().toString().trim())){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Credito Incorrecto")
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
            txtcred.requestFocus();
            return;
        }

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

        CC.nSolicitud = 136;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.nCodcred=Integer.parseInt( txtcred.getText().toString().trim());
        CC.oSolicitudPyme=new dSolPyme();
        CC.oSolicitudPyme.psProd=spproducto.getSelectedItem().toString().substring(spproducto.getSelectedItem().toString().length()-15).trim();

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.nResultado==1 ){

                    RecupeaDatosCredito();
                    Toast.makeText(CambiaTipoAmpliado.this,"Actualizacion Correcta",Toast.LENGTH_SHORT).show();

                }else{
                    Toast.makeText(CambiaTipoAmpliado.this,"Error en la carga de datos",Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                Toast.makeText(CambiaTipoAmpliado.this,t.getMessage(),Toast.LENGTH_SHORT).show();
            }
        });

    }

    public void CambioProd(){

        String sCambio;

        sCambio=spproducto.getSelectedItem().toString().substring(0,50).trim();

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(CambiaTipoAmpliado.this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Cambiar el Producto " + lbproducto.getText().toString() + " por el Producto" + sCambio + ", Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        return;

                    }
                })
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        EjecutaCambioProd();

                        return;

                    }
                })
                .show();
    }

    public void EjecutarCaambio(){
        RestService restService;
        inNegocio CC;


        if(!G.isNumeric( txtcred.getText().toString().trim())){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Credito Incorrecto")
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
            txtcred.requestFocus();
            return;
        }

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

        CC.nSolicitud = 135;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.nCodcred=Integer.parseInt( txtcred.getText().toString().trim());
        CC.oSolicitudPyme=new dSolPyme();

        if(swampliado.isChecked()){
            CC.oSolicitudPyme.nAmpliado=1;
        }else{
            CC.oSolicitudPyme.nAmpliado=0;
        }

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.nResultado==1 ){

                    RecupeaDatosCredito();
                    Toast.makeText(CambiaTipoAmpliado.this,"Registro de Solicitud de Tasa Preferencial Correcta",Toast.LENGTH_SHORT).show();

                }else{
                    Toast.makeText(CambiaTipoAmpliado.this,"Error en la carga de datos",Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                Toast.makeText(CambiaTipoAmpliado.this,t.getMessage(),Toast.LENGTH_SHORT).show();
            }
        });



    }

    public void ActualizaTipoAmpliado(){

        String sCambio;

        if(swampliado.isChecked()){
            sCambio="AMPLIADO";
        }else{
            sCambio="NUEVO";
        }

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(CambiaTipoAmpliado.this);
        builder
                .setTitle("Atencion!!!")
                .setMessage("Se va a Cambiar a CREDITO" + sCambio + ", Desea Continuar?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        return;

                    }
                })
                .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        EjecutarCaambio();

                        return;

                    }
                })
                .show();


    }

    public void RecupeaDatosCredito(){

        RestService restService;
        inNegocio CC;


        if(!G.isNumeric( txtcred.getText().toString().trim())){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Credito Incorrecto")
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
            txtcred.requestFocus();
            return;
        }

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

        CC.nSolicitud = 134;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.nCodcred=Integer.parseInt( txtcred.getText().toString().trim());

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.nResultado==1 ){

                    lblDoc.setText(oNegResp.oAprobaciones.get(0).cDoc);
                    Lblcliente.setText("Cliente: " + oNegResp.oAprobaciones.get(0).cCliente);
                    lblprestamo.setText("Prestamo: " + String.valueOf( oNegResp.oAprobaciones.get(0).nPrestamo));
                    lblanalista.setText("Analista: " + oNegResp.oAprobaciones.get(0).cCodUsuCob);
                    lblestado.setText("Estado: " + oNegResp.oAprobaciones.get(0).cComentarioSustento);
                    lbptipocred.setText("Tipo de Credito : " + oNegResp.oAprobaciones.get(0).cComentarioExcepcion);
                    nEstado=oNegResp.oAprobaciones.get(0).nExcepcion;
                    lbproducto.setText("Producto Actual: " + oNegResp.oAprobaciones.get(0).cProducto);
                    lbltasa.setText("Tasa Compensatoria: " + String.valueOf(oNegResp.oAprobaciones.get(0).nTasaAsignada));

                    if(oNegResp.oAprobaciones.get(0).cComentarioExcepcion.equals("AMPLIADO")){
                        swampliado.setChecked(true);
                    }else{
                        swampliado.setChecked(false);
                    }

                    if(lblDoc.getText().toString().trim().length()==0){
                        Toast.makeText(CambiaTipoAmpliado.this,"No Se Encontraron datos",Toast.LENGTH_SHORT).show();
                    }

                }else{
                    Toast.makeText(CambiaTipoAmpliado.this,"Error en la carga de datos",Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                Toast.makeText(CambiaTipoAmpliado.this,t.getMessage(),Toast.LENGTH_SHORT).show();
            }
        });


    }

    public void RecupeaCreditosDelCliente(){

        RestService restService;
        inNegocio CC;


        if( txtdni.getText().toString().trim().length()!=8){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Dni Incorrecto")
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
            txtdni.requestFocus();
            return;
        }

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

        CC.nSolicitud = 139;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.cDoc= txtdni.getText().toString().trim();

        Call<outNegocio> Response = restService.getServiceNegocio().PostNegocio(CC);
        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S = response.body().sRespuesta;
                oNegResp = response.body();

                if (oNegResp.nResultado==1 ){

                    ArrCreditos=new ArrayList<>();
                    Integer i;
                    for (i=0;i<=oNegResp.ListaDesembolsadoresAbonar.size()-1;i++){

                        ArrCreditos.add( oNegResp.ListaDesembolsadoresAbonar.get(i));
                    }

                    LLenaCombo();



                }else{
                    Toast.makeText(CambiaTipoAmpliado.this,"Error en la carga de datos",Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {
                Toast.makeText(CambiaTipoAmpliado.this,t.getMessage(),Toast.LENGTH_SHORT).show();
            }
        });


    }

    public void LLenaCombo(){

        adapterGenCred = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrCreditos);
        spcreditos.setAdapter(adapterGenCred);
    }


}
