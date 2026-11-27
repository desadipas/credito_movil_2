package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dFotos;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eNegocioConsumo;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.ePersona;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class EvaluacionConsumo extends AppCompatActivity implements AdapterView.OnItemSelectedListener,LocationListener {
    public ClaseGlobal G;
    public List<String> ArrTiposLab;
    public List<String> ArrDistritos;
    public List<String> ArrActEcon;
    public String psNuevo;
    public String sCodEval;
    public String vDoc;
    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    private String mDirAbsoluto = null;
    Uri selectedImage;
    ArrayList<dFotos> ListaFotos;


    EditText TxtDoc;
    TextView lblCLiente;
    EditText txtNomBanco;
    EditText txtCtaBanco;
    EditText txtNomConyuge;
    EditText TxtDniConuyge;
    EditText TxtNumDep;
    Spinner cboTipoLab;
    EditText TxtNomEmpresa;
    EditText TxtTelefEmpresa;
    EditText TxtDirecEmpresa;
    EditText txtCargo;
    EditText txtSueldo;
    EditText txtFecIngrEmp;
    Spinner cbotipofoto;
    RecyclerView lsfotos;

    public Bitmap StringToBitMap_2(String encodedString){
        try {
            byte [] encodeByte=Base64.decode(encodedString,Base64.DEFAULT);
            Bitmap bitmap=BitmapFactory.decodeByteArray(encodeByte, 0, encodeByte.length);
            return bitmap;
        } catch(Exception e) {
            e.getMessage();
            return null;
        }    }

    public List<String> ArrTiposFotos;

    public void RecuperaNegocio(View v){
        RecuperaDatoCliente();
    }

    public void RecuperaDatoCliente() {

        try{
        int i;
        appDatabase = AppDatabas.getIntance(this);

        List<ePersona> P;
        P = appDatabase.GetPersonaDAO().ListaPersona(TxtDoc.getText().toString().trim());
        List<eNegocioConsumo> E;
        E = appDatabase.GetNegocioconsumoDAO().ListaEvaluacion(TxtDoc.getText().toString().trim());

        if (P != null) {
            if (P.size() > 0) {


                lblCLiente.setText("Cliente : " + P.get(0).cNombres + " " + P.get(0).cApellidos);
                TxtDoc.setEnabled(false);

                if (E.size()>0){
                    txtNomBanco.setText(E.get(0).cNomBanco);
                    txtCtaBanco.setText(E.get(0).cCtaBanco);
                    txtNomConyuge.setText(E.get(0).cNomConyuge);
                    TxtDniConuyge.setText(E.get(0).cDNIConyuge);
                    TxtNumDep.setText(String.valueOf(E.get(0).nNumDep));


                    for (i = 0; i < cboTipoLab.getCount(); i++) {

                        if (cboTipoLab.getItemAtPosition(i).toString().trim().compareTo(E.get(0).cTipoRelaLab) == 0) {
                            cboTipoLab.setSelection(i);
                            break;
                        }
                    }

                    TxtNomEmpresa.setText(E.get(0).cNomEmp);
                    TxtTelefEmpresa.setText(E.get(0).cTelefEmp);
                    TxtDirecEmpresa.setText(E.get(0).cDirecEmp);
                    txtCargo.setText(E.get(0).cCargo);
                    txtSueldo.setText(String.valueOf(E.get(0).nSueldoBruto));
                    SimpleDateFormat FIng;
                    FIng = new SimpleDateFormat("dd/MM/yyyy");
                    txtFecIngrEmp.setText(FIng.format(E.get(0).dFechaIngEmp));
                }

                List<eNegocioImagenes> iFotos;
                iFotos = appDatabase.GetNegocioimagenDAO().ListaNegocioImagenes(TxtDoc.getText().toString().trim());

                ListaFotos = new ArrayList<dFotos>();
                dFotos F;
                for (i = 0; i <= iFotos.size() - 1; i++) {
                    try {

                        F = new dFotos();

                        F.iFoto=StringToBitMap_2(iFotos.get(i).nImagen);
                        F.cCodTipo = iFotos.get(i).cCodTipo;
                        F.uploadBuffer = iFotos.get(i).nImagen;
                        F.cTipo=iFotos.get(i).cNomTipo;

                        ListaFotos.add(F);

                    }
                    catch(Exception e){

                    }

                }

                lsfotos.setHasFixedSize(true);
                lsfotos.setLayoutManager(new LinearLayoutManager(this));
                lsfotos.setAdapter(new clsAdapterListaFotos(ListaFotos));


            }
        }

    } catch (Exception e) {
        Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();


    }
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
                    appDatabase = AppDatabas.getIntance(EvaluacionConsumo.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();



                    EvaluacionConsumo.this.finish();
                    Toast.makeText(EvaluacionConsumo.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("1",EvaluacionConsumo.this);
                    if (R.compareTo("1")!=0){
                        EvaluacionConsumo.this.finish();
                        Toast.makeText(EvaluacionConsumo.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("1",EvaluacionConsumo.this);
                    if (R.compareTo("1")!=0){
                        EvaluacionConsumo.this.finish();
                        Toast.makeText(EvaluacionConsumo.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(EvaluacionConsumo.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(EvaluacionConsumo.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    public void CargaTiposDeFotos(){



        appDatabase = AppDatabas.getIntance(EvaluacionConsumo.this);
        List<eCatalogocodigos> Cat;
        Cat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1034,"1034");

        ArrTiposFotos=new ArrayList<>();

        Integer i;
        for (i=0;i<=Cat.size()-1;i++){

            ArrTiposFotos.add(String.format("%1$-100s",Cat.get(i).cDescripcion)+Cat.get(i).cValor);
        }

        Spinner spData = (Spinner)findViewById(R.id.cbotipofoto);
        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrTiposFotos);
        spData.setAdapter(adapter);

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluacion_consumo);

         TxtDoc=(EditText)findViewById(R.id.TxtDoc);
        lblCLiente=(TextView)findViewById(R.id.lblCLiente);
        txtNomBanco=(EditText)findViewById(R.id.txtNomBanco);
        txtCtaBanco=(EditText)findViewById(R.id.txtCtaBanco);
        txtNomConyuge=(EditText)findViewById(R.id.txtNomConyuge);
        TxtDniConuyge=(EditText)findViewById(R.id.TxtDniConuyge);
        TxtNumDep=(EditText)findViewById(R.id.TxtNumDep);
        cboTipoLab=(Spinner)findViewById(R.id.cboTipoLab);
        TxtNomEmpresa=(EditText)findViewById(R.id.TxtNomEmpresa);
        TxtTelefEmpresa=(EditText)findViewById(R.id.TxtTelefEmpresa);
        TxtDirecEmpresa=(EditText)findViewById(R.id.TxtDirecEmpresa);
        txtCargo=(EditText)findViewById(R.id.txtCargo);
        txtSueldo=(EditText)findViewById(R.id.txtSueldo);
        txtFecIngrEmp=(EditText)findViewById(R.id.txtFecIngrEmp);
        cbotipofoto=(Spinner)findViewById(R.id.cbotipofoto);
        lsfotos=(RecyclerView)findViewById(R.id.lsfotos);


        try {

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");

        CargaTiposDeFotos();
        ValidaUsuario();

        ListaFotos=new ArrayList<dFotos>();
        cbotipofoto=(Spinner)findViewById(R.id.cbotipofoto);

        ArrTiposLab=new ArrayList<>();
        Spinner spZonas = (Spinner)findViewById(R.id.cboTipoLab);
        ArrTiposLab.add("DEPENDIENTE");
        ArrTiposLab.add("INDEPENDIENTE");
        ArrayAdapter adapterGen = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrTiposLab);
        spZonas.setAdapter(adapterGen);

        EditText txtData;


        LimpiaPantalla();
        HabilitaPantalla(true);
        txtData = (EditText)findViewById(R.id.TxtDoc);
        txtData.setText(vDoc);
        txtData.setEnabled(false);
        txtData = (EditText)findViewById(R.id.txtNomBanco);
        txtData.requestFocus();
        RecuperaDatoCliente();
        psNuevo="1";

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            final AlertDialog.Builder dialog = new AlertDialog.Builder(this);
            dialog.setTitle("Habilitar Localizacion")
                    .setMessage("Su ubicación esta desactivada.\npor favor active su ubicación " +
                            "usa esta app")
                    .setPositiveButton("Configuración de ubicación", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                            Intent myIntent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                            startActivity(myIntent);
                            finish();
                        }
                    })
                    .setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface paramDialogInterface, int paramInt) {
                            finish();
                        }
                    });
            dialog.show();

        }

        Criteria criteria = new Criteria();
        criteria.setAccuracy(Criteria.ACCURACY_FINE);
        criteria.setAltitudeRequired(false);
        criteria.setBearingRequired(false);
        criteria.setCostAllowed(true);
        criteria.setPowerRequirement(Criteria.POWER_LOW);
        String provider = locationManager.getBestProvider(criteria, true);

        locationManager.requestLocationUpdates(provider,
                2000, 1, this);

        Latitud=locationManager.getLastKnownLocation(provider).getLatitude();
        Longitud=locationManager.getLastKnownLocation(provider).getLongitude();

        } catch (Exception e) {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();


        }

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Integer i;


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }


    public void HabilitaPantalla(Boolean b){

        EditText TxtData = (EditText)findViewById(R.id.txtNomBanco);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.txtCtaBanco);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.txtNomConyuge);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtDniConuyge);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtNumDep);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtNomEmpresa);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtTelefEmpresa);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtDirecEmpresa);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.txtCargo);
        TxtData.setEnabled(b);


        TxtData = (EditText)findViewById(R.id.txtSueldo);
        TxtData.setEnabled(b);


        Button Boton = (Button) findViewById(R.id.cmdAceptar);
        Boton.setEnabled(b);

        Boton = (Button) findViewById(R.id.cmdCancelar);
        Boton.setEnabled(b);


        Boton = (Button) findViewById(R.id.cmdBuscar);
        Boton.setEnabled(!b);

    }

    public void LimpiaPantalla(){

        TextView LbltData = (TextView)findViewById(R.id.lblCLiente);
        LbltData.setText("");

        EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
        TxtData.setText("");


        TxtData = (EditText)findViewById(R.id.txtNomBanco);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.txtCtaBanco);
        TxtData.setText("");


        TxtData = (EditText)findViewById(R.id.txtNomConyuge);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtDniConuyge);
        TxtData.setText("0");

        TxtData = (EditText)findViewById(R.id.TxtNumDep);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtNomEmpresa);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtTelefEmpresa);
        TxtData.setText("");


        TxtData = (EditText)findViewById(R.id.TxtDirecEmpresa);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.txtCargo);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.txtSueldo);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.txtFecIngrEmp);
        TxtData.setText("");

    }

    public Boolean ValidaDatos(){

        EditText TxtData = (EditText)findViewById(R.id.txtNomConyuge);
        EditText TxtData2 = (EditText)findViewById(R.id.TxtDniConuyge);

        if (TxtData.getText().toString().trim().length()>0 && TxtData2.getText().toString().trim().length()==0  ){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese el DNI del Conyuge")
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

            TxtData.requestFocus();
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtNumDep);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Direccion del Negocio")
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

            TxtData.requestFocus();
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtNomEmpresa);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Nombre de la Empresa donde Labora")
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

            TxtData.requestFocus();
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtTelefEmpresa);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Telefono de la Empresa donde Labora")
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

            TxtData.requestFocus();
            return false;

        }

        TxtData = (EditText)findViewById(R.id.TxtDirecEmpresa);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Direccion de la Empresa donde Labora")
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

            TxtData.requestFocus();
            return false;

        }

        TxtData = (EditText)findViewById(R.id.txtCargo);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Cargo que Desempeña en la Empresa donde Labora")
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

            TxtData.requestFocus();
            return false;

        }



        TxtData = (EditText)findViewById(R.id.txtFecIngrEmp);
        if (validarFecha(TxtData.getText().toString())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Fecha de Inicio de Labores en la Empresa ")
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

            TxtData.requestFocus();
            return false;

        }

        TxtData = (EditText)findViewById(R.id.txtSueldo);
        if (isNumeric(TxtData.getText().toString().trim())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Sueldo Bruto Invalido")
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

            TxtData.requestFocus();
            return false;

        }

        EditText TxtNomBanco;
        TxtNomBanco = (EditText)findViewById(R.id.txtNomBanco);

        if (TxtNomBanco.getText().toString().trim().length()==0 ){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("El Producto es un Empeño deberá registrar el banco y el numero de la Cuenta de Ahorros")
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

            TxtData.requestFocus();
            return false;

        }

        int i, nNumFotos;
        //Valida 2 fotos de DNI
        nNumFotos=0;
        for(i=0;i<=ListaFotos.size()-1;i++){
            if(ListaFotos.get(i).cCodTipo.compareTo("1")==0){
                nNumFotos=nNumFotos+1;
            }
        }
        if (nNumFotos<2){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe tomar por lo menos 2 fotos del DNI, Anverso y Reverso")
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

        nNumFotos=0;
        for(i=0;i<=ListaFotos.size()-1;i++){
            if(ListaFotos.get(i).cCodTipo.compareTo("2")==0){
                nNumFotos=nNumFotos+1;
            }
        }
        if (nNumFotos<5){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe tomar por lo menos 5 fotos del Negocio o Domiclio si es Consumo")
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

    public void NuevoRegistro(View view){

        LimpiaPantalla();
        HabilitaPantalla(true);
        psNuevo="1";
        sCodEval="0";
    }

    public void GrabaDatos(View view){

        if (ValidaDatos()==false){
            return;
        }

        //GRABAR DATA
        //final String Metodo = "RegistraEvaluacionConsumo";

        try {

            eNegocioConsumo oNeg;
            oNeg=new eNegocioConsumo();

            EditText txtData = (EditText)findViewById(R.id.TxtDoc);
            oNeg.cDoc= txtData.getText().toString().trim();

            txtData = (EditText)findViewById(R.id.txtNomBanco);
            oNeg.cNomBanco= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.txtCtaBanco);
            oNeg.cCtaBanco= txtData.getText().toString().trim();
            txtData =  (EditText)findViewById(R.id.txtNomConyuge);
            oNeg.cNomConyuge= txtData.getText().toString().trim();
            txtData =  (EditText)findViewById(R.id.TxtDniConuyge);
            oNeg.cDNIConyuge= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtNumDep);
            oNeg.nNumDep=Integer.valueOf(txtData.getText().toString().trim());
            Spinner spTipoLab = (Spinner)findViewById(R.id.cboTipoLab);
            oNeg.cTipoRelaLab= spTipoLab.getSelectedItem().toString();
            txtData = (EditText)findViewById(R.id.TxtNomEmpresa);
            oNeg.cNomEmp= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtTelefEmpresa);
            oNeg.cTelefEmp= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtDirecEmpresa);
            oNeg.cDirecEmp= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.txtCargo);
            oNeg.cCargo= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.txtSueldo);
            oNeg.nSueldoBruto=Double.valueOf(txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.txtFecIngrEmp);
            SimpleDateFormat FD;
            FD=new SimpleDateFormat("dd/MM/yyyy");
            oNeg.dFechaIngEmp=  FD.parse(txtData.getText().toString().trim());

            oNeg.cUser= G.GetUser();

            if (Latitud==null){
                Latitud=0.0;
            }
            if (Longitud==null){
                Longitud=0.0;
            }
            oNeg.nLatitud= Latitud;
            oNeg.nLongitud= Longitud;
            oNeg.nActualizado=1;

            appDatabase = AppDatabas.getIntance(EvaluacionConsumo.this);
            appDatabase.GetNegocioconsumoDAO().insert(oNeg);


            //Graba fotos
            int i;
            java.util.Date FHoy;
            FHoy=new java.util.Date();

            appDatabase.GetNegocioimagenDAO().DeleteDocumento(oNeg.cDoc);

            eNegocioImagenes F;
            for(i=0;i<=ListaFotos.size()-1;i++){
                F=new eNegocioImagenes();
                F.cCodTipo=ListaFotos.get(i).cCodTipo;
                F.nImagen=ListaFotos.get(i).uploadBuffer;
                txtData = (EditText)findViewById(R.id.TxtDoc);
                F.cDoc= txtData.getText().toString().trim();
                F.cUser=G.GetUser();
                F.nEnviado=0;
                F.dFechareg=FHoy;
                F.cNomTipo=ListaFotos.get(i).cTipo;

                appDatabase.GetNegocioimagenDAO().insert(F);
            }

            Toast.makeText(EvaluacionConsumo.this,"Registro de Evaluacion Correcto",Toast.LENGTH_SHORT).show();
            this.finish();




        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void Cancelar(View view){
        LimpiaPantalla();
        psNuevo="1";
        HabilitaPantalla(false);
    }

    @Override
    public void onLocationChanged(Location location) {
        Latitud=location.getLatitude();
        Longitud=location.getLongitude();

        //  String msg = "New Latitude: " + location.getLatitude()
        //          + "New Longitude: " + location.getLongitude();

        //  Toast.makeText(getBaseContext(), msg, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {
        Toast.makeText(getBaseContext(), "Gps Encendido!! ",
                Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onProviderDisabled(String provider) {
        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
        startActivity(intent);
        Toast.makeText(getBaseContext(), "Gps Esta Apagado!! ",
                Toast.LENGTH_SHORT).show();
    }


    private String getCurrentDateAndTime() {
        Calendar c = Calendar.getInstance();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd-HH-mm-­ss");
        String formattedDate = df.format(c.getTime());
        return formattedDate;
    }

    private Bitmap rotarBitmap(String Url, Bitmap bitmap) {
        try {
            ExifInterface exifInterface = new ExifInterface(Url);
            int orientacion = exifInterface.getAttributeInt(
                    ExifInterface.TAG_ORIENTATION, 1);
            Matrix matrix = new Matrix();

            if (orientacion == 6) {
                matrix.postRotate(90);
            } else if (orientacion == 3) {
                matrix.postRotate(180);
            } else if (orientacion == 8) {
                matrix.postRotate(270);
            }

            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(),
                    bitmap.getHeight(), matrix, true); // rotating bitmap
        } catch (Exception e) {

        }
        return bitmap;
    }

    public Bitmap escalarBitmap(String uri, Integer factor) {
        BitmapFactory.Options bmOptions = new BitmapFactory.Options();
        bmOptions.inJustDecodeBounds = true;
        bmOptions.inJustDecodeBounds = false;
        bmOptions.inSampleSize = factor;
        bmOptions.inPurgeable = true;
        return rotarBitmap(uri, BitmapFactory.decodeFile(uri, bmOptions));
    }

    public void TomarFoto(View view){
        final int REQUEST_IMAGE_CAPTURE = 1;

        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        String CurrentDateAndTime = getCurrentDateAndTime();
        File file = new File(getExternalFilesDir(null),CurrentDateAndTime + ".jpg");
        //selectedImage = Uri.fromFile(file);
        selectedImage = FileProvider.getUriForFile(getApplicationContext(),getApplicationContext().getApplicationContext().getPackageName() + ".provider",file);
        mDirAbsoluto = file.getAbsolutePath();
        takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, selectedImage);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }

    }

    public void SeleccionarGaleria(View view){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            try {
                Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
                gallery.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
                startActivityForResult(gallery, 1);
            }catch(Exception e){
                Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
                startActivityForResult(gallery, 1);
            }

        }
        else{
            Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
            startActivityForResult(gallery, 1);
        }

    }

    private static int getPowerOfTwoForSampleRatio(double ratio){
        int k = Integer.highestOneBit((int)Math.floor(ratio));
        if(k==0) return 1;
        else return k;
    }
    //Pequeños pnTamanio = 80
    //Grande pnTamanio = 640

    public  Bitmap getThumbnail(Uri uri, int pnTamanio) throws FileNotFoundException, IOException{
        InputStream input = this.getContentResolver().openInputStream(uri);

        BitmapFactory.Options onlyBoundsOptions = new BitmapFactory.Options();
        onlyBoundsOptions.inJustDecodeBounds = true;
        onlyBoundsOptions.inDither=true;//optional
        onlyBoundsOptions.inPreferredConfig=Bitmap.Config.ARGB_8888;//optional
        BitmapFactory.decodeStream(input, null, onlyBoundsOptions);
        input.close();

        if ((onlyBoundsOptions.outWidth == -1) || (onlyBoundsOptions.outHeight == -1)) {
            return null;
        }

        int originalSize = (onlyBoundsOptions.outHeight > onlyBoundsOptions.outWidth) ? onlyBoundsOptions.outHeight : onlyBoundsOptions.outWidth;

        double ratio = (originalSize > pnTamanio) ? (originalSize / pnTamanio) : 1.0;

        BitmapFactory.Options bitmapOptions = new BitmapFactory.Options();
        bitmapOptions.inSampleSize = getPowerOfTwoForSampleRatio(ratio);
        bitmapOptions.inDither = true; //optional
        bitmapOptions.inPreferredConfig=Bitmap.Config.ARGB_8888;//
        input = this.getContentResolver().openInputStream(uri);
        Bitmap bitmap = BitmapFactory.decodeStream(input, null, bitmapOptions);
        input.close();
        return bitmap;
    }

    private String getRealPathFromURI(Uri contentUri)
    {
        try
        {
            String[] proj = { MediaStore.Images.Media.DATA };
            Cursor cursor = managedQuery(contentUri, proj, null, null, null);
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            return cursor.getString(column_index);
        }
        catch (Exception e)
        {
            return contentUri.getPath();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        try{

            final int REQUEST_IMAGE_CAPTURE = 1;
            //final int THUMBNAIL_SIZE = 1024;
            final int THUMBNAIL_SIZE = 640;
            final int THUMBNAIL_SIZE_2 = 360;

            super.onActivityResult(requestCode, resultCode, data);
            if (resultCode == RESULT_OK) {
                if (requestCode == 1) {
                    if (data.getClipData() == null) {

                        selectedImage = data.getData();

                        Bitmap bmp;
                        Bitmap bmpTempo;
                        bmpTempo = getThumbnail(selectedImage, 80);


                        bmp = getThumbnail(selectedImage, 640);
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                        bmp.recycle();
                        byte bitmapBytes[] = baos.toByteArray();
                        String uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                        dFotos F;
                        F = new dFotos();
                        F.iFoto = bmpTempo;
                        F.cTipo = cbotipofoto.getSelectedItem().toString().substring(0, cbotipofoto.getSelectedItem().toString().length() - 15).trim();
                        F.cCodTipo = cbotipofoto.getSelectedItem().toString().substring(cbotipofoto.getSelectedItem().toString().length() - 15).trim();
                        F.uploadBuffer = uploadBuffer;
                        F.cRutaFoto = getRealPathFromURI(selectedImage);
                        //F.cRutaFoto=data.getDataString();

                        ListaFotos.add(F);

                        RecyclerView ListaData = (RecyclerView) findViewById(R.id.lsfotos);
                        ListaData.setHasFixedSize(true);
                        ListaData.setLayoutManager(new LinearLayoutManager(this));
                        ListaData.setAdapter(new clsAdapterListaFotos(ListaFotos));
                    } else {
                        ClipData clipData = data.getClipData();

                        if (clipData != null) {
                            for (int i = 0; i < clipData.getItemCount(); i++) {
                                ClipData.Item item = clipData.getItemAt(i);

                                selectedImage = item.getUri();

                                Bitmap bmp;
                                Bitmap bmpTempo;
                                bmpTempo = getThumbnail(selectedImage, 80);


                                bmp = getThumbnail(selectedImage, 640);
                                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                                bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                                bmp.recycle();
                                byte bitmapBytes[] = baos.toByteArray();
                                String uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                                dFotos F;
                                F = new dFotos();
                                F.iFoto = bmpTempo;
                                F.cTipo = cbotipofoto.getSelectedItem().toString().substring(0, cbotipofoto.getSelectedItem().toString().length() - 15).trim();
                                F.cCodTipo = cbotipofoto.getSelectedItem().toString().substring(cbotipofoto.getSelectedItem().toString().length() - 15).trim();
                                F.uploadBuffer = uploadBuffer;
                                F.cRutaFoto = getRealPathFromURI(selectedImage);
                                //F.cRutaFoto=data.getDataString();

                                ListaFotos.add(F);

                                RecyclerView ListaData = (RecyclerView) findViewById(R.id.lsfotos);
                                ListaData.setHasFixedSize(true);
                                ListaData.setLayoutManager(new LinearLayoutManager(this));
                                ListaData.setAdapter(new clsAdapterListaFotos(ListaFotos));

                            }

                        }


                    }

                }

            }
            else{


            }//onCaptureImageResult(data);
        } catch (Exception e) {
            Toast.makeText(EvaluacionConsumo.this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }


    }


}
