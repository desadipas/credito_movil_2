package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eNegocioConsumo;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eSolicitud;
import com.example.nsilva.miapp1.entidad.eTarifarioAgencia;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import retrofit2.Call;
import retrofit2.Callback;


public class SolCred extends AppCompatActivity {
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

    EditText TxtMontoPres;
    EditText TxtNumCuotas;
    EditText TxtFecPago;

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
                    appDatabase = AppDatabas.getIntance(SolCred.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();



                    SolCred.this.finish();
                    Toast.makeText(SolCred.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("1",SolCred.this);
                    if (R.compareTo("1")!=0){
                        SolCred.this.finish();
                        Toast.makeText(SolCred.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("1",SolCred.this);
                    if (R.compareTo("1")!=0){
                        SolCred.this.finish();
                        Toast.makeText(SolCred.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(SolCred.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(SolCred.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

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

                        appDatabase = AppDatabas.getIntance(SolCred.this);
                        appDatabase.GetSolicitudDAO().AnulaSolicitud(cDoc);

                    }
                })
                .setNegativeButton("NO", null)						//Do nothing on no
                .show();


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sol_cred);

        TxtMontoPres=(EditText) findViewById(R.id.TxtMontoPres);
        TxtNumCuotas=(EditText) findViewById(R.id.TxtNumCuotas);
        TxtFecPago=(EditText) findViewById(R.id.TxtFecPago);


        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");
        sProd=intent.getStringExtra("sProd");


        ValidaUsuario();


        if (vDoc!=null){
            if (vDoc.length()==8) {
                EditText txtData = (EditText)findViewById(R.id.TxtDoc);
                txtData.setText(vDoc);
            }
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
            appDatabase = AppDatabas.getIntance(SolCred.this);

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



                        sTasa = "23.00";
                        List<eTarifarioAgencia> T;
                        T = appDatabase.GetTarifarioagenciaDAO().ListaTarifario(Integer.valueOf(G.sCodAge), 4);
                        if (T != null) {
                            if (T.size() > 0) {
                                sTasa = String.valueOf(T.get(0).nTasaComp);
                            }
                        }


                    if (S.size()>0){
                        TxtMontoPres.setText(String.valueOf(S.get(0).nPrestamo));
                        TxtNumCuotas.setText(String.valueOf(S.get(0).nNumCuotas));
                        TxtFecPago.setText(S.get(0).sFechaPago);
                    }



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

                    Toast.makeText(SolCred.this,"No se encontró a la persona",Toast.LENGTH_SHORT).show();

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

                Toast.makeText(SolCred.this,"No se encontró a la persona",Toast.LENGTH_SHORT).show();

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



            nMontCuota=G.MontoCuota_2(Double.valueOf(sPrestamo),Integer.valueOf(sCuotas),Double.valueOf(sTasa),1,G.GetTarifario(),4,Integer.valueOf(psPlazo));

            TextView lblData2= (TextView) findViewById(R.id.LblMontoCuota);
            DecimalFormat FD;
            FD=new DecimalFormat("#0.00");
            lblData2.setText(FD.format(nMontCuota));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public Boolean ValidaDatos(){

        EditText txtData = (EditText) findViewById(R.id.TxtMontoPres);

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


        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
        appDatabase = AppDatabas.getIntance(this);

        List<ePersona> P;
        P=appDatabase.GetPersonaDAO().ListaPersona(txtDocB.getText().toString().trim());
        if (P !=null){
            if (P.size()==0){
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
            }else {
                if (P.get(0).nActualizado == 0) {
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
            }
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


        List<eNegocioConsumo> E;
        E=appDatabase.GetNegocioconsumoDAO().ListaEvaluacion(txtDocB.getText().toString().trim());
        if (E !=null){
            if(E.size()==0){
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("No se encontró la Evaluacion Economica con el Documento digitado, por favor debe registrar la evaluacion del Negocio antes de registrar la Solicitud")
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
            }else {
                if (E.get(0).nActualizado == 0) {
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
                }
            }
        }else{
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No se encontró la Evaluacion Economica con el Documento digitado, por favor debe registrar la evaluacion del Negocio antes de registrar la Solicitud")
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

    public void RegistraSolCred(View view){

        if (ValidaDatos()==false){

            return;
        }

        eSolicitud S;
        S=new eSolicitud();


        //final String Metodo = "RegistraSolicitudCreditoXProducto";

        try {


            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
            S.cDoc= txtDoc.getText().toString();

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

            S.cNomProd="CONSUMO";

            appDatabase = AppDatabas.getIntance(SolCred.this);
            appDatabase.GetSolicitudDAO().DeleteDocumento(S.cDoc);
            appDatabase.GetSolicitudDAO().insert(S);

            Toast.makeText(SolCred.this,"Registro de Solicitud Correcto",Toast.LENGTH_SHORT).show();
            this.finish();



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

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
