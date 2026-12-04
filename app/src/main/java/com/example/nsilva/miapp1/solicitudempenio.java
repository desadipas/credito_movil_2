package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dFotos;
import com.example.nsilva.miapp1.entidad.dSolPyme;
import com.example.nsilva.miapp1.entidad.dTasacion;
import com.example.nsilva.miapp1.entidad.dTasacionimagenes;
import com.example.nsilva.miapp1.entidad.eNegocioConsumo;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eSolicitud;
import com.example.nsilva.miapp1.entidad.eTarifarioAgencia;
import com.example.nsilva.miapp1.entidad.eTasacion;
import com.example.nsilva.miapp1.entidad.eTasacionimagenes;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import retrofit2.Call;
import retrofit2.Callback;

public class solicitudempenio extends AppCompatActivity {

    public ClaseGlobal G;
    public String sTasa;
    public String sPrestamo;
    public String sCuotas;
    public String sFecPriPago;
    public String vDoc;
    public String sProd;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    private String mDirAbsoluto = null;
    Uri selectedImage;
    ArrayList<dFotos> ListaFotos;
    Spinner cbotipofoto;
    public List<String> ArrTiposFotos;
    public List<eTasacion> ListaTasacion;

    TextView LblMontoMax;

    EditText TxtMontoPres;
    EditText TxtNumCuotas;
    EditText TxtFecPago;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;

    @Override
    protected void onStart() {
        super.onStart();

        CargaTasaciones();
    }


    public void CargaTasaciones(){

        EditText txtData = (EditText)findViewById(R.id.TxtDoc);
        vDoc=txtData.getText().toString().trim();

        if(vDoc.trim().length()!=8){
           return;
        }
        appDatabase = AppDatabas.getIntance(this);

        ListaTasacion=appDatabase.GetTasacionDAO().ListaTasacion(vDoc);


        RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstTasaciones);
        ListaData.setHasFixedSize(true);
        ListaData.setLayoutManager(new LinearLayoutManager(this));
        ListaData.setAdapter(new clsAdaptaerListatasacion(ListaTasacion,LblMontoMax,this));

        int i;
        Double nMonto=0.0;
        for(i=0;i<=ListaTasacion .size()-1;i++){
            nMonto=nMonto+ListaTasacion.get(i).nMontoTasado;
        }
        LblMontoMax.setText(String.valueOf(nMonto));


    }

    public void LLamaATasacion(View v){
        TextView textdoc= (TextView)findViewById(R.id.TxtDoc);
        vDoc = textdoc.getText().toString().trim();
        if(vDoc.trim().length()!=8){

            Toast.makeText(this,"Numero de documento incorrecto",Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, offtasacionempenio.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("vDoc", vDoc);

        startActivity(intent);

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
                    appDatabase = AppDatabas.getIntance(solicitudempenio.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    solicitudempenio.this.finish();
                    Toast.makeText(solicitudempenio.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("1",solicitudempenio.this);
                    if (R.compareTo("1")!=0){
                        solicitudempenio.this.finish();
                        Toast.makeText(solicitudempenio.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("1",solicitudempenio.this);
                    if (R.compareTo("1")!=0){
                        solicitudempenio.this.finish();
                        Toast.makeText(solicitudempenio.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(solicitudempenio.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(solicitudempenio.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_solicitudempenio);

        TxtMontoPres=(EditText) findViewById(R.id.TxtMontoPres);
        TxtNumCuotas=(EditText) findViewById(R.id.TxtNumCuotas);
        TxtFecPago=(EditText) findViewById(R.id.TxtFecPago);


        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");
        sProd=intent.getStringExtra("sProd");


        ListaFotos=new ArrayList<dFotos>();
        cbotipofoto=(Spinner)findViewById(R.id.cbotipofoto);

        ValidaUsuario();

        if (vDoc!=null){
            if (vDoc.length()==8) {
                EditText txtData = (EditText)findViewById(R.id.TxtDoc);
                txtData.setText(vDoc);
            }
        }else{
            vDoc="";
        }

        //Agregar 30 dias al calendario y pone la fecha
        CalendarView C= (CalendarView) findViewById(R.id.calendarView);

        C.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month,
                                            int dayOfMonth) {

                EditText txtFecPago = (EditText)findViewById(R.id.TxtFecPago);
                CalendarView C2 = view;
                long lnFecha = C2.getDate();
                String dateFormat="dd/MM/yyyy";
                SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
                String dFechaNueva;
                dFechaNueva=formatter.format(lnFecha);

                String sDia;
                String sMes;
                String sAnio;
                sDia= "00" + String.valueOf(dayOfMonth);
                sDia=sDia.substring(sDia.length()-2);
                sMes= "00" + String.valueOf(month+1);
                sMes=sMes.substring(sMes.length()-2);
                sAnio= "0000" + String.valueOf(year);
                sAnio=sAnio.substring(sAnio.length()-4);

                txtFecPago.setText(sDia+"/"+sMes+"/"+sAnio);
                //txtFecPago.setText(dFechaNueva);
            }
        });



        HabilitaPantalla(false);

        TextView lblfecpago = (TextView)findViewById(R.id.lblfecpago);
        EditText txtFecPago = (EditText)findViewById(R.id.TxtFecPago);
        CalendarView txtCalendar = (CalendarView)findViewById(R.id.calendarView);

        LblMontoMax=(TextView)findViewById(R.id.LblMontoMax);
        LblMontoMax.setText("0.00");

        TextView lblPlazoMax;
        lblPlazoMax=(TextView)findViewById(R.id.lblPlazoMax);
        lblPlazoMax.setText("1");

        if (sProd.compareTo("3")==0){

            lblfecpago.setVisibility(View.INVISIBLE);
            txtFecPago.setVisibility(View.INVISIBLE);
            txtCalendar.setVisibility(View.INVISIBLE);
            txtCalendar.setScaleY(0);

        }
        else{
            lblfecpago.setVisibility(View.VISIBLE);
            txtFecPago.setVisibility(View.VISIBLE);
            txtCalendar.setVisibility(View.VISIBLE);
        }

        EditText txtprestamo = (EditText)findViewById(R.id.TxtMontoPres);
        txtprestamo.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before,
                                      int count) {
                TextView LblMontoCuota = (TextView)findViewById(R.id.LblMontoCuota);
                LblMontoCuota.setText("0.00");

            }

            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {

            }

            public void afterTextChanged(Editable s) {

            }
        });

        EditText TxtNumCuotas = (EditText)findViewById(R.id.TxtNumCuotas);
        TxtNumCuotas.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before,
                                      int count) {
                TextView LblMontoCuota = (TextView)findViewById(R.id.LblMontoCuota);
                LblMontoCuota.setText("0.00");

            }

            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {

            }

            public void afterTextChanged(Editable s) {

            }
        });


    }

    public void RecuperaDataSolCred(View view){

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


        try {

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
            appDatabase = AppDatabas.getIntance(solicitudempenio.this);

            List<ePersona> P;
            P=appDatabase.GetPersonaDAO().ListaPersona(txtDoc.getText().toString().trim());
            List<eSolicitud> S;
            S=appDatabase.GetSolicitudDAO().ListaSolicitud(txtDoc.getText().toString().trim());

            if (P!=null){
                if(P.size()>0){

                    TextView lblData2= (TextView) findViewById(R.id.LblCliente);
                    lblData2.setText(P.get(0).cNombres + " " + P.get(0).cApellidos);

                    if(P.get(0).nMontoMaximo==0.0){
                        lblData2= (TextView) findViewById(R.id.LblMontoMax);
                        lblData2.setText("0.00");
                    }else{
                        lblData2= (TextView) findViewById(R.id.LblMontoMax);
                        lblData2.setText(String.valueOf(P.get(0).nMontoMaximo));
                    }
                    if(P.get(0).nPlazoMaximo==0){
                        lblData2= (TextView) findViewById(R.id.lblPlazoMax);
                        lblData2.setText("1");
                    }else{
                        lblData2= (TextView) findViewById(R.id.lblPlazoMax);
                        lblData2.setText(String.valueOf(P.get(0).nPlazoMaximo));
                    }

                    sTasa="23.00";
                    List<eTarifarioAgencia> T;
                    T=appDatabase.GetTarifarioagenciaDAO().ListaTarifario(Integer.valueOf(G.sCodAge),5);
                    if(T!=null){
                        if(T.size()>0){
                            sTasa=String.valueOf(T.get(0).nTasaComp);
                        }
                    }

                    if (S.size()>0){
                        TxtMontoPres.setText(String.valueOf(S.get(0).nPrestamo));
                        TxtNumCuotas.setText(String.valueOf(S.get(0).nNumCuotas));
                        TxtFecPago.setText(S.get(0).sFechaPago);
                    }

                    CargaTasaciones();

                    HabilitaPantalla(true);

                }else{

                    TextView lblData2= (TextView) findViewById(R.id.LblCliente);
                    lblData2.setText("");

                    if(P.get(0).nMontoMaximo==0.0){
                        lblData2= (TextView) findViewById(R.id.LblMontoMax);
                        lblData2.setText("1200");
                    }else{
                        lblData2= (TextView) findViewById(R.id.LblMontoMax);
                        lblData2.setText(String.valueOf(P.get(0).nMontoMaximo));
                    }
                    if(P.get(0).nPlazoMaximo==0){
                        lblData2= (TextView) findViewById(R.id.lblPlazoMax);
                        lblData2.setText("60");
                    }else{
                        lblData2= (TextView) findViewById(R.id.lblPlazoMax);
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

                    Toast.makeText(solicitudempenio.this,"No se encontró a la persona",Toast.LENGTH_SHORT).show();

                }
            }else{


                TextView lblData2= (TextView) findViewById(R.id.LblCliente);
                lblData2.setText("");

                if(P.get(0).nMontoMaximo==0.0){
                    lblData2= (TextView) findViewById(R.id.LblMontoMax);
                    lblData2.setText("1200");
                }else{
                    lblData2= (TextView) findViewById(R.id.LblMontoMax);
                    lblData2.setText(String.valueOf(P.get(0).nMontoMaximo));
                }
                if(P.get(0).nPlazoMaximo==0){
                    lblData2= (TextView) findViewById(R.id.lblPlazoMax);
                    lblData2.setText("60");
                }else{
                    lblData2= (TextView) findViewById(R.id.lblPlazoMax);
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

                Toast.makeText(solicitudempenio.this,"No se encontró a la persona",Toast.LENGTH_SHORT).show();

            }




        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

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

    public void RecuperaCuotaSimulada(View view){

        Double nMontCuota;
        nMontCuota=0.0;

        //final String Metodo = "MontoCuotaPorProd";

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

            txtData = (EditText) findViewById(R.id.TxtFecPago);
            sFecPriPago=txtData.getText().toString();
            if (validarFecha(sFecPriPago) == false){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Fecha de Primer Pago Incorrecta")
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


            Date currentTime = Calendar.getInstance().getTime();
            String dateString;
            EditText txtFechaPrimPago = (EditText) findViewById(R.id.TxtFecPago);
            dateString=txtFechaPrimPago.getText().toString();
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            Date convertedDate = new Date();
            Date convertedDateFecPago = new Date();
            try {
                convertedDate = dateFormat.parse(dateFormat.format(currentTime));
                convertedDateFecPago= dateFormat.parse(dateString);
            } catch (ParseException e) {

                e.printStackTrace();
            }

            long diffInMillisec = convertedDateFecPago.getTime() - convertedDate.getTime();
            long diffInDays = TimeUnit.MILLISECONDS.toDays(diffInMillisec);
            String psPlazo;
            psPlazo=Long.toString(diffInDays);

            //Validar Plazo sea mayor o igual a 7 dias
            if (Integer.parseInt(psPlazo)<7 || Integer.parseInt(psPlazo)>40 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("El Plazo debe ser mayor o igual a 7 dias y Menor de 40 dias, Seleccione una Fecha de Primer Pago mayor")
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
            D= new DecimalFormat("#.##");
            nMontCuota=G.MontoCuota_2(Double.valueOf(sPrestamo),Integer.valueOf(sCuotas),Double.valueOf(sTasa),1,G.GetTarifario(),5,Integer.valueOf(psPlazo));

            TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
            lblData2.setText(D.format(nMontCuota));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public Boolean ValidaDatos(){

        EditText txtData ;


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

            Button Boton=(Button) findViewById(R.id.cmdBuscar);

            Boton.requestFocus();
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

        int i, nNumFotos;


        //Validar que halla actualizado la persona y la evaluacion
        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        appDatabase = AppDatabas.getIntance(solicitudempenio.this);

        List<ePersona> P;
        P=appDatabase.GetPersonaDAO().ListaPersona(txtDocB.getText().toString().trim());
        if (P !=null){

            /*
            if (P.get(0).nActualizado==0){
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
            }
            */
        }else{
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



        return  true;
    }

    public void CerrarVentana(){
        this.finish();
    }

    public void EnviaSolicitudEmpenio(){

        dSolPyme T;
        T= new dSolPyme ();
        String cDoc;

        List<ePersona> P;
        List<eNegocioConsumo> E;
        List<eTasacion> TZ;
        List<eTasacionimagenes> TZI;
        List<eSolicitud> S;


        this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);


        appDatabase = AppDatabas.getIntance(solicitudempenio.this);

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
        cDoc=txtDoc.getText().toString().trim();

            P=appDatabase.GetPersonaDAO().ListaPersona(cDoc);
            E=appDatabase.GetNegocioconsumoDAO().ListaEvaluacion(cDoc);


            //Persona
            T.cDoc=cDoc;
            T.cNombres=P.get(0).cNombres;
            T.cApellidos=P.get(0).cApellidos;
            T.cApeMaterno = P.get(0).cApeMaterno == null ? "" : P.get(0).cApeMaterno;
            T.cApeCasado = P.get(0).cApeCasado == null ? "" : P.get(0).cApeCasado;
            SimpleDateFormat F= new SimpleDateFormat("dd/MM/yyyy");
            T.dFechaNac = F.format(P.get(0).dFechaNac);
            T.cGenero=P.get(0).cCodGenero;
            T.cDireccionDom=P.get(0).cDirecDom;
            T.cReferenciaDom=P.get(0).cRefDirDom;
            T.cCodZonaDom=P.get(0).cZonaDom;
            T.cMovil1=P.get(0).cMovil1;
            T.cDocConyuge=P.get(0).cDocConyuge;
            T.cTelFijo=P.get(0).cTelefFijo;
            T.sEstadoCiv=String.valueOf(P.get(0).nCodEstadoCiv).trim();
            T.sNumDep=String.valueOf(P.get(0).nNumDep);
            T.psNomBanco=P.get(0).cNomBanco;
            T.psNroCuenta=P.get(0).cNroCtaAho;
            T.psTipoTarifario=P.get(0).sTipoTarifario;
            T.psProd=P.get(0).sProd;
            T.nActualizado=P.get(0).nActualizado;

            //Negocio
            T.nCodEval=0;
            T.psNuevo="1";
            T.cNomBanco="";
            T.cCtaBanco="";
            T.cNomConyuge="";
            T.cIndepDep="";
            T.cNomEmpresa="";
            T.cTelefEmpresa="";
            T.cDirecEmpresa="";
            T.cCargo="";
            T.nSueldoBruto="0";
            SimpleDateFormat FF;
            FF=new SimpleDateFormat("dd/MM/yyyy");
            Date objDate = new Date();
            T.dFechaIngresoEmpresa=FF.format(objDate);
            T.cUser=G.sUser;
            T.cLatitud="0.0";
            T.cLong="0.0";;
            T.nActualizadoNeg=1;

            //tasaciones
            TZ=appDatabase.GetTasacionDAO().ListaTasacion(cDoc);

            int i,j;

            T.oTasacion= new ArrayList<dTasacion>();
            dTasacion TZ1;
            dTasacionimagenes TZ1I;

            for(i=0;i<=TZ.size()-1;i++){
                TZ1= new dTasacion ();
                TZ1.nID=TZ.get(i).nID;
                TZ1.cDoc=TZ.get(i).cDoc;
                TZ1.nCodFamilia=TZ.get(i).nCodFamilia;
                TZ1.cNomFamilia=TZ.get(i).cNomFamilia;
                TZ1.nCodMarca=TZ.get(i).nCodMarca;
                TZ1.cNomMarca=TZ.get(i).cNomMarca;
                TZ1.nCodModelo=TZ.get(i).nCodModelo;
                TZ1.cNomModelo=TZ.get(i).cNomModelo;
                TZ1.nMontoTasado=TZ.get(i).nMontoTasado;
                TZ1.dFechareg=TZ.get(i).dFechareg;
                TZ1.nEnviado=0;
                TZ1.cUser=TZ.get(i).cUser;

                TZI=appDatabase.GetTasacionimagenesDAO().ListaTasacionImagenes(cDoc,TZ1.nID);
                TZ1.oImagenes=new ArrayList<dTasacionimagenes>();
                for(j=0;j<=TZI.size()-1;j++){

                    TZ1I= new dTasacionimagenes();
                    TZ1I.nIDtasacion=TZI.get(j).nIDtasacion;
                    TZ1I.cDoc=TZI.get(j).cDoc;
                    TZ1I.cCodTipo=TZI.get(j).cCodTipo;
                    TZ1I.nImagen=TZI.get(j).nImagen;
                    TZ1I.nEnviado=TZI.get(j).nEnviado;
                    TZ1I.dFechareg=TZI.get(j).dFechareg;

                    TZ1.oImagenes.add(TZ1I);
                }

                T.oTasacion.add(TZ1);

            }



            //Datos de Solicitud
            txtDoc = (EditText) findViewById(R.id.TxtMontoPres);
            T.nPrestamo=txtDoc.getText().toString().trim();
            txtDoc = (EditText) findViewById(R.id.TxtNumCuotas);
            T.nNumCuotas=String.valueOf(txtDoc.getText().toString().trim());
            T.cCodUsuAna=G.GetUser();
            TextView LblData = (TextView) findViewById(R.id.LblMontoCuota);
            T.nMontoCuota=LblData.getText().toString().trim();
            T.pnTipoPlazo="1";
            EditText txtFecPago = (EditText) findViewById(R.id.TxtFecPago);
            T.psFechaPago=txtFecPago.getText().toString().trim();


            restService_Pagos= new RestService();
            CC_Pagos= new inNegocio();

            CC_Pagos.nSolicitud=29;
            CC_Pagos.sToken="";
            CC_Pagos.sCodUsu=G.GetUser();
            CC_Pagos.oSolicitudPyme=T;
            CC_Pagos.cDoc=cDoc;

            Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);
            Response.enqueue(new Callback<outNegocio>() {
                @Override
                public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                    String S;
                    DateFormat df;


                    S=response.body().sRespuesta;
                    oNegResp_Pagos=response.body();

                    Toast.makeText(solicitudempenio.this,oNegResp_Pagos.sRespuesta,Toast.LENGTH_SHORT).show();
                    if (oNegResp_Pagos.nResultado==1){
                        RegisraSolicitudOffline(true,oNegResp_Pagos.sRespuesta);
                        if (solicitudempenio.this.pd != null) {
                            solicitudempenio.this.pd.dismiss();
                        }
                        CerrarVentana();
                    }
                    if (solicitudempenio.this.pd != null) {
                        solicitudempenio.this.pd.dismiss();
                    }



                }

                @Override
                public void onFailure(Call<outNegocio> call, Throwable t) {

                    RegisraSolicitudOffline(false,t.getMessage());
                    if (t instanceof IOException){

                        Toast.makeText(solicitudempenio.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(solicitudempenio.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                        Toast.makeText(solicitudempenio.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                    }
                    if (solicitudempenio.this.pd != null) {
                        solicitudempenio.this.pd.dismiss();
                    }
                    CerrarVentana();

                }
            });

    }


    public void RegisraSolicitudOffline(boolean bAplicaOnLine, String cRespuesta){

        eSolicitud S;
        String cDoc;
        S=new eSolicitud();

        try {


            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
            S.cDoc= txtDoc.getText().toString().trim();
            cDoc= txtDoc.getText().toString().trim();

            txtDoc = (EditText) findViewById(R.id.TxtMontoPres);
            S.nPrestamo= Double.valueOf(txtDoc.getText().toString());

            txtDoc = (EditText) findViewById(R.id.TxtNumCuotas);
            S.nNumCuotas= Integer.valueOf(txtDoc.getText().toString());

            S.cCodUsuAna= G.GetUser();

            TextView LblData = (TextView) findViewById(R.id.LblMontoCuota);
            S.nMontoCuota=Double.valueOf(LblData.getText().toString());

            S.nTipoPlazo =1;
            S.nProd=Integer.valueOf(sProd);

            EditText txtFecPago = (EditText) findViewById(R.id.TxtFecPago);
            S.sFechaPago= txtFecPago.getText().toString();

            LblData = (TextView) findViewById(R.id.LblCliente);
            S.cCliente=LblData.getText().toString().trim();

            S.cNomProd="EMPEÑO";


            appDatabase = AppDatabas.getIntance(solicitudempenio.this);
            appDatabase.GetSolicitudDAO().DeleteDocumento(S.cDoc);
            appDatabase.GetSolicitudDAO().insert(S);

            eNegocioConsumo oNeg;
            oNeg=new eNegocioConsumo();

            EditText txtData = (EditText)findViewById(R.id.TxtDoc);
            oNeg.cDoc= txtData.getText().toString().trim();


            oNeg.cNomBanco= "";
            oNeg.cCtaBanco= "";
            oNeg.cNomConyuge= "";
            oNeg.cDNIConyuge= "";
            oNeg.nNumDep=0;
            oNeg.cTipoRelaLab= "";
            oNeg.cNomEmp= "";
            oNeg.cTelefEmp= "";
            oNeg.cDirecEmp= "";
            oNeg.cCargo= "";
            oNeg.nSueldoBruto=0.0;
            oNeg.dFechaIngEmp=null;

            oNeg.cUser= G.GetUser();

            oNeg.nLatitud= 0.0;
            oNeg.nLongitud= 0.0;

            appDatabase = AppDatabas.getIntance(solicitudempenio.this);
            appDatabase.GetNegocioconsumoDAO().insert(oNeg);

            if(bAplicaOnLine){
                appDatabase.GetSolicitudDAO().ActualizarComoEnviado(cDoc,1,"Registro Correcto ONLINE");
                Toast.makeText(solicitudempenio.this,"Registro Correcto ONLINE",Toast.LENGTH_SHORT).show();
            }else{
                appDatabase.GetSolicitudDAO().ActualizarComoEnviado(cDoc,0,cRespuesta);
                Toast.makeText(solicitudempenio.this,cRespuesta,Toast.LENGTH_SHORT).show();
            }

            this.finish();



        } catch (Exception e) {
            Toast.makeText(solicitudempenio.this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }


    }

    public void RegistraSolCred(View view){

        if (ValidaDatos()==false){

            return;
        }

        EnviaSolicitudEmpenio();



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
