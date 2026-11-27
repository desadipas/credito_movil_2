package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.Activity;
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
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.provider.Settings;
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

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dFotos;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eZona;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class Negocio extends AppCompatActivity implements AdapterView.OnItemSelectedListener,LocationListener {

    public ClaseGlobal G;
    public List<String> ArrZonas;
    public List<String> ArrDistritos;
    public List<String> ArrProv;
    public List<String> ArrDpto;
    public List<String> ArrActEcon;
    public List<String> ArrTiposFotos;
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
    Spinner cbotipofoto;

    TextView TxtDoc;
    TextView lblCLiente;
    EditText TxtRazonSoc;
    EditText TxtDirNeg;
    EditText txtRef;
    Spinner cbodep;
    Spinner cboprov;
    Spinner cboDist;
    Spinner cboZona;
    Spinner cboActEcon;
    EditText TxtFecNeg;
    EditText TxtNumTrab;
    EditText TxtGastoMenFam;
    EditText TxtGastoMenNeg;
    RecyclerView lsfotos;

    public boolean bCargaDatos=false;

    public static final int MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE = 123;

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
                    appDatabase = AppDatabas.getIntance(Negocio.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    Negocio.this.finish();
                    Toast.makeText(Negocio.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    Toast.makeText(Negocio.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(Negocio.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    public void RecuperaNegocio(View v){
        //RecuperaDatoCliente();
        HabilitaPantalla(true);
        EditText txtData = (EditText)findViewById(R.id.TxtDoc);
        txtData.setEnabled(false);

        bCargaDatos=false;

    }

    public Bitmap StringToBitMap(byte[] encodedString){
        try{
            //byte [] encodeByte = Base64.decode(encodedString,Base64.DEFAULT);
            Bitmap bitmap = BitmapFactory.decodeByteArray(encodedString, 0, encodedString.length);
            return bitmap;
        }
        catch(Exception e){

            return null;
        }
    }

    public Bitmap StringToBitMap_2(String encodedString){
        try {
            byte [] encodeByte=Base64.decode(encodedString,Base64.DEFAULT);
            Bitmap bitmap=BitmapFactory.decodeByteArray(encodeByte, 0, encodeByte.length);
            return bitmap;
        } catch(Exception e) {
            e.getMessage();
            return null;
        }    }

    private Bitmap getBitmapFromUri ( Uri uri ) throws IOException {
        ParcelFileDescriptor parcelFileDescriptor =
                getContentResolver (). openFileDescriptor ( uri , "r" );
        FileDescriptor fileDescriptor = parcelFileDescriptor . getFileDescriptor ();
        Bitmap image = BitmapFactory . decodeFileDescriptor ( fileDescriptor );
        parcelFileDescriptor . close ();
        return image ;
    }
    public Bitmap DevuelveImagenDesdeRuta(String sRuta){

        Bitmap iFoto = null;
        File f;

        Uri uriImage = Uri.parse(sRuta);

        try {

            iFoto=getThumbnail(uriImage,80);
        } catch (IOException e) {

        }


        return iFoto;
    }

    public boolean checkPermissionREAD_EXTERNAL_STORAGE(
            final Context context) {
        int currentAPIVersion = Build.VERSION.SDK_INT;
        if (currentAPIVersion >= android.os.Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(context,
                    Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(
                        (Activity) context,
                        Manifest.permission.READ_EXTERNAL_STORAGE)) {
                    showDialog("External storage", context,Manifest.permission.READ_EXTERNAL_STORAGE);

                } else {
                    ActivityCompat
                            .requestPermissions(
                                    (Activity) context,
                                    new String[] { Manifest.permission.READ_EXTERNAL_STORAGE },
                                    MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE);
                }
                return false;
            } else {
                return true;
            }

        } else {
            return true;
        }
    }

    public void showDialog(final String msg, final Context context,
                           final String permission) {
        AlertDialog.Builder alertBuilder = new AlertDialog.Builder(context);
        alertBuilder.setCancelable(true);
        alertBuilder.setTitle("Permission necessary");
        alertBuilder.setMessage(msg + " permission is necessary");
        alertBuilder.setPositiveButton(android.R.string.yes,
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        ActivityCompat.requestPermissions((Activity) context,
                                new String[] { permission },
                                MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE);
                    }
                });
        AlertDialog alert = alertBuilder.create();
        alert.show();
    }

    public void RecuperaDatoCliente() {
        String sCodZona;


        if (!checkPermissionREAD_EXTERNAL_STORAGE(this)) {
            return;
        }

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);
        appDatabase = AppDatabas.getIntance(this);

        List<ePersona> P;
        P = appDatabase.GetPersonaDAO().ListaPersona(txtDoc.getText().toString().trim());
        List<eNegocio> N;
        N = appDatabase.GetNegocioDAO().ListaNegocio(txtDoc.getText().toString().trim());

        if (P != null) {
            if (P.size() > 0) {

                lblCLiente.setText("Cliente : " + P.get(0).cNombres + " " + P.get(0).cApellidos);

                if (N.size()>0) {
                    TxtRazonSoc.setText(N.get(0).cRazonSocial);
                    TxtDirNeg.setText(N.get(0).cDirecNeg);
                    txtRef.setText(N.get(0).cRefDirecNeg);



                    sCodZona = N.get(0).cCodZona.substring(0, 2) + "0000000000";

                    cbodep.setOnItemSelectedListener(null);
                    CargaDepartamentos();
                    ArrayAdapter adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrDpto);
                    cbodep.setAdapter(adapter);
                    int i;
                    for (i = 0; i < cbodep.getCount(); i++) {

                        if (cbodep.getItemAtPosition(i).toString().substring(cbodep.getItemAtPosition(i).toString().length() - 15).trim().compareTo(sCodZona) == 0) {
                            cbodep.setSelection(i);
                            break;
                        }
                    }


                    sCodZona = N.get(0).cCodZona.substring(0, 4) + "00000000";
                    cboprov.setOnItemSelectedListener(null);
                    CargaProvincias(sCodZona);
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrProv);
                    cboprov.setAdapter(adapter);
                    for (i = 0; i < cboprov.getCount(); i++) {

                        if (cboprov.getItemAtPosition(i).toString().substring(cboprov.getItemAtPosition(i).toString().length() - 15).trim().compareTo(sCodZona) == 0) {
                            cboprov.setSelection(i);
                            break;
                        }
                    }


                    sCodZona = N.get(0).cCodZona.substring(0, 6) + "000000";
                    cboDist.setOnItemSelectedListener(null);
                    CargaDistritos(sCodZona);
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrDistritos);
                    cboDist.setAdapter(adapter);
                    for (i = 0; i < cboDist.getCount(); i++) {

                        if (cboDist.getItemAtPosition(i).toString().substring(cboDist.getItemAtPosition(i).toString().length() - 15).trim().compareTo(sCodZona) == 0) {
                            cboDist.setSelection(i);
                            break;
                        }
                    }

                    sCodZona = N.get(0).cCodZona;
                    cboZona.setOnItemSelectedListener(null);
                    CargaZonas(sCodZona);
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrZonas);
                    cboZona.setAdapter(adapter);
                    for (i = 0; i < cboZona.getCount(); i++) {

                        if (cboZona.getItemAtPosition(i).toString().substring(cboZona.getItemAtPosition(i).toString().length() - 15).trim().compareTo(sCodZona) == 0) {
                            cboZona.setSelection(i);
                            break;
                        }
                    }


                    for (i = 0; i < cboActEcon.getCount(); i++) {

                        if (cboActEcon.getItemAtPosition(i).toString().substring(cboActEcon.getItemAtPosition(i).toString().length() - 15).trim().compareTo(N.get(0).cCodActEcon) == 0) {
                            cboActEcon.setSelection(i);
                            break;
                        }
                    }

                    SimpleDateFormat FM;
                    FM = new SimpleDateFormat("dd/MM/yyyy");
                    TxtFecNeg.setText(FM.format(N.get(0).dFechaIniNeg));

                    TxtNumTrab.setText(String.valueOf(N.get(0).nNumTrab));
                    TxtGastoMenFam.setText(String.valueOf(N.get(0).nGastosMensFam));
                    TxtGastoMenNeg.setText(String.valueOf(N.get(0).nMontoVentasDiarias));

                    List<eNegocioImagenes> iFotos;
                    iFotos = appDatabase.GetNegocioimagenDAO().ListaNegocioImagenes(txtDoc.getText().toString().trim());

                    ListaFotos = new ArrayList<dFotos>();
                    dFotos F;
                    for (i = 0; i <= iFotos.size() - 1; i++) {
                        try {

                            F = new dFotos();

                            //Uri u = Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI,iFotos.get(i).cRutaImagen);
                            //Uri u=Uri.parse(iFotos.get(i).cRutaImagen);
                            //Uri u=Uri.fromFile(new File(iFotos.get(i).cRutaImagen));
                            //F.iFoto=getThumbnail(u,80);
                            F.iFoto=StringToBitMap_2(iFotos.get(i).nImagen);
                            F.cCodTipo = iFotos.get(i).cCodTipo;
                            F.uploadBuffer = iFotos.get(i).nImagen;
                            F.cTipo=iFotos.get(i).cNomTipo;

                            ListaFotos.add(F);

                        }
                        catch(Exception e){
                            String S;
                            S=e.getMessage();
                            S=S;
                        }

                    }

                    RecyclerView ListaData = (RecyclerView) findViewById(R.id.lsfotos);
                    ListaData.setHasFixedSize(true);
                    ListaData.setLayoutManager(new LinearLayoutManager(this));
                    ListaData.setAdapter(new clsAdapterListaFotos(ListaFotos));



                    cbodep.setOnItemSelectedListener(this);
                    cboprov.setOnItemSelectedListener(this);
                    cboDist.setOnItemSelectedListener(this);

                }

            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_negocio);

        bCargaDatos=true;

         TxtDoc=(TextView)findViewById(R.id.TxtDoc);
        lblCLiente=(TextView)findViewById(R.id.lblCLiente);
        TxtRazonSoc=(EditText)findViewById(R.id.TxtRazonSoc);
        TxtDirNeg=(EditText)findViewById(R.id.TxtDirNeg);
        txtRef=(EditText)findViewById(R.id.txtRef);
        cbodep=(Spinner)findViewById(R.id.cbodep);
        cboprov=(Spinner)findViewById(R.id.cboprov);
        cboDist=(Spinner)findViewById(R.id.cboDist);
        cboZona=(Spinner)findViewById(R.id.cboZona);
        cboActEcon=(Spinner)findViewById(R.id.cboActEcon);
        TxtFecNeg=(EditText)findViewById(R.id.TxtFecNeg);
        TxtNumTrab=(EditText)findViewById(R.id.TxtNumTrab);
        TxtGastoMenFam=(EditText)findViewById(R.id.TxtGastoMenFam);
        TxtGastoMenNeg=(EditText)findViewById(R.id.TxtGastoMenNeg);
        lsfotos=(RecyclerView)findViewById(R.id.lsfotos);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");

        ValidaUsuario();

        ListaFotos=new ArrayList<dFotos>();
        cbotipofoto=(Spinner)findViewById(R.id.cbotipofoto);

        Spinner spDpto = (Spinner)findViewById(R.id.cbodep);
        spDpto.setOnItemSelectedListener(this);
        CargaDepartamentos();
        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrDpto);
        spDpto.setAdapter(adapter);


        Spinner spProv = (Spinner)findViewById(R.id.cboprov);
        spProv.setOnItemSelectedListener(this);

        Spinner spDist = (Spinner)findViewById(R.id.cboDist);
        spDist.setOnItemSelectedListener(this);


        CargaActividadEconomica();
        CargaTiposDeFotos();

        psNuevo="0";

        HabilitaPantalla(false);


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

    try{
        Latitud=locationManager.getLastKnownLocation(provider).getLatitude();
        Longitud=locationManager.getLastKnownLocation(provider).getLongitude();

        } catch (Exception e) {

        }
            //NuevoRegistro();

        if (vDoc!=null){
            if (vDoc.length()==8) {


                LimpiaPantalla();
                HabilitaPantalla(false);
                EditText txtData = (EditText)findViewById(R.id.TxtDoc);
                txtData.setText(vDoc);
                txtData.setEnabled(false);
                txtData = (EditText)findViewById(R.id.TxtRazonSoc);
                txtData.requestFocus();
                psNuevo="1";

                RecuperaDatoCliente();
            }

        }



    }

    public void CargaDepartamentos(){



        try {

            appDatabase = AppDatabas.getIntance(this);

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaDepartamentos();

            Integer i;
            ArrDpto= new ArrayList<>();
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrDpto.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }




        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaProvincias(String psCodDep){



        try {

            appDatabase = AppDatabas.getIntance(this);

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaProvincias(psCodDep);
            ArrProv=new ArrayList<>();
            Integer i;
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrProv.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaDistritos(String psCodProv){



        try {

            appDatabase = AppDatabas.getIntance(this);

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaDistritos(psCodProv);
            ArrDistritos=new ArrayList<>();
            Integer i;
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrDistritos.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    public void CargaZonas(String psCodZonas){

        try {

            appDatabase = AppDatabas.getIntance(this);

            List<eZona> ListaDpto;
            ListaDpto=appDatabase.GetZonaDAO().ListaZonas(psCodZonas);
            ArrZonas=new ArrayList<>();
            Integer i;
            for (i=0;i<=ListaDpto.size()-1;i++){

                ArrZonas.add( String.format("%1$-100s",ListaDpto.get(i).cNomZona) +  ListaDpto.get(i).cCodZona);
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        Integer i;
        Spinner spZonas;
        ArrayAdapter adapter;

        if (bCargaDatos){
            return;
        }

        switch (parent.getId()){
            case R.id.cbodep:


                spZonas = (Spinner) findViewById(R.id.cboprov);
                CargaProvincias(ArrDpto.get(position).toString().substring(ArrDpto.get(position).toString().length() - 12).toString());
                if (ArrProv!=null) {
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrProv);
                    spZonas.setAdapter(adapter);
                }
                break;

            case R.id.cboprov:

                spZonas = (Spinner) findViewById(R.id.cboDist);
                CargaDistritos(ArrProv.get(position).toString().substring(ArrProv.get(position).toString().length() - 12).toString());
                if (ArrDistritos!=null) {
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrDistritos);
                    spZonas.setAdapter(adapter);
                }
                break;
            case R.id.cboDist:

                spZonas = (Spinner) findViewById(R.id.cboZona);
                CargaZonas(ArrDistritos.get(position).toString().substring(ArrDistritos.get(position).toString().length() - 12).toString());
                if (ArrZonas!=null) {
                    adapter = new ArrayAdapter<String>(this,
                            android.R.layout.simple_spinner_dropdown_item, ArrZonas);
                    spZonas.setAdapter(adapter);
                }
                break;

        }

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public void CargaTiposDeFotos(){



        appDatabase = AppDatabas.getIntance(Negocio.this);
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

    public void CargaActividadEconomica(){


        appDatabase = AppDatabas.getIntance(Negocio.this);
        List<eCatalogocodigos> Cat;
        Cat=appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1004,"1004");

        ArrActEcon=new ArrayList<>();

        Integer i;
        for (i=0;i<=Cat.size()-1;i++){

            ArrActEcon.add(String.format("%1$-100s",Cat.get(i).cDescripcion)+Cat.get(i).cValor);
        }

        Spinner spData = (Spinner)findViewById(R.id.cboActEcon);
        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrActEcon);
        spData.setAdapter(adapter);

    }

    public void HabilitaPantalla(Boolean b){

        EditText TxtData = (EditText)findViewById(R.id.TxtRazonSoc);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtDirNeg);
        TxtData.setEnabled(b);

        Spinner spData = (Spinner)findViewById(R.id.cboDist);
        spData.setEnabled(b);

        spData = (Spinner)findViewById(R.id.cboprov);
        spData.setEnabled(b);

        spData = (Spinner)findViewById(R.id.cbodep);
        spData.setEnabled(b);

        spData = (Spinner)findViewById(R.id.cboZona);
        spData.setEnabled(b);

        spData = (Spinner)findViewById(R.id.cboActEcon);
        spData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtFecNeg);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtNumTrab);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
        TxtData.setEnabled(b);

        TxtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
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


        TxtData = (EditText)findViewById(R.id.TxtRazonSoc);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtDirNeg);
        TxtData.setText("");

        Spinner cboDist = (Spinner)findViewById(R.id.cboDist);
        cboDist.setOnItemSelectedListener(this);

        TxtData = (EditText)findViewById(R.id.TxtFecNeg);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtNumTrab);
        TxtData.setText("0");

        TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
        TxtData.setText("");

        TxtData = (EditText)findViewById(R.id.txtRef);
        TxtData.setText("");
    }

    public Boolean ValidaDatos(){

        try {
        String cCodZona;
        Spinner spData = (Spinner)findViewById(R.id.cboZona);
        cCodZona=spData.getSelectedItem().toString();

        if (cCodZona.trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Codigo de Zona Incorrecto")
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

            spData.requestFocus();
            return false;

        }

        EditText TxtData = (EditText)findViewById(R.id.TxtRazonSoc);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Nombre del Negocio")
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

        TxtData = (EditText)findViewById(R.id.TxtDirNeg);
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

        TxtData = (EditText)findViewById(R.id.txtRef);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese Referencia como llegar al Negocio")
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

        TxtData = (EditText)findViewById(R.id.TxtFecNeg);
        if (validarFecha(TxtData.getText().toString())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Fecha de Inicio de Negocio Invalido")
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

        TxtData = (EditText)findViewById(R.id.TxtNumTrab);
        if (isNumeric(TxtData.getText().toString().trim())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Trabajadores Invalido")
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

        TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
        if (isNumeric(TxtData.getText().toString().trim())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Gasto Familiar Incorrecto")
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

        TxtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
        if (isNumeric(TxtData.getText().toString().trim())==false){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Gasto Mensual del Negocio Incorrecto")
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
            builder.setMessage("Debe tomar por lo menos 5 fotos del Negocio")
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

    } catch (Exception e) {
        Toast.makeText(Negocio.this,e.getMessage(),Toast.LENGTH_SHORT).show();
            return  false;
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

    public void NuevoRegistro(){

        LimpiaPantalla();
        HabilitaPantalla(true);
        psNuevo="1";
        sCodEval="0";
    }

    public void EditaRegistro(View view){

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

        TextView lblData = (TextView)findViewById(R.id.lblCLiente);
        if (lblData.getText().toString().trim().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe primero Buscar el DNI")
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

        Spinner cboDist = (Spinner)findViewById(R.id.cboDist);
        cboDist.setOnItemSelectedListener(this);

        HabilitaPantalla(true);
        psNuevo="0";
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

        if (cbotipofoto.getSelectedItem()==null){
            Toast.makeText(Negocio.this, "Debe Seleccionar un tipo de foto", Toast.LENGTH_SHORT).show();
            return;
        }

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
            Toast.makeText(Negocio.this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }


    }


    public void GrabaDatos(View view){

        if (ValidaDatos()==false){
            return;
        }

        //GRABAR DATA
        //final String Metodo = "RegistraNegocio";

        try {

            eNegocio oNeg;
            oNeg=new eNegocio();

            EditText txtData = (EditText)findViewById(R.id.TxtDoc);
            oNeg.cDoc= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtRazonSoc);
            oNeg.cRazonSocial= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.TxtDirNeg);
            oNeg.cDirecNeg= txtData.getText().toString().trim();
            Spinner spData = (Spinner)findViewById(R.id.cboZona);
            oNeg.cCodZona= spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim();
            spData = (Spinner)findViewById(R.id.cboActEcon);
            oNeg.cCodActEcon= spData.getSelectedItem().toString().substring(spData.getSelectedItem().toString().length()-15).trim();
            txtData = (EditText)findViewById(R.id.TxtFecNeg);
            SimpleDateFormat FD;
            FD=new SimpleDateFormat("dd/MM/yyyy");
            oNeg.dFechaIniNeg= FD.parse(txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.TxtNumTrab);
            oNeg.nNumTrab=Integer.valueOf(txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.TxtGastoMenFam);
            oNeg.nGastosMensFam=Double.valueOf(txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.TxtGastoMenNeg);
            oNeg.nMontoVentasDiarias= Double.valueOf(txtData.getText().toString().trim());
            txtData = (EditText)findViewById(R.id.txtRef);
            oNeg.cRefDirecNeg= txtData.getText().toString().trim();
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

            appDatabase = AppDatabas.getIntance(Negocio.this);
            appDatabase.GetNegocioDAO().insert(oNeg);

            //Graba fotos
            int i;
            Date FHoy;
            FHoy=new Date();

            appDatabase.GetNegocioimagenDAO().DeleteDocumento(oNeg.cDoc);
            eNegocioImagenes F;
            for(i=0;i<=ListaFotos.size()-1;i++){
                F=new eNegocioImagenes();
                F.cCodTipo=ListaFotos.get(i).cCodTipo;
                F.nImagen=ListaFotos.get(i).uploadBuffer;
                F.cRutaImagen=ListaFotos.get(i).cRutaFoto;
                txtData = (EditText)findViewById(R.id.TxtDoc);
                F.cDoc= txtData.getText().toString().trim();
                F.cUser=G.GetUser();
                F.nEnviado=0;
                F.dFechareg=FHoy;
                F.cNomTipo=ListaFotos.get(i).cTipo;


                appDatabase.GetNegocioimagenDAO().insert(F);
            }

            Toast.makeText(Negocio.this,"Registro de Negocio Correcto",Toast.LENGTH_SHORT).show();
            this.finish();


        } catch (Exception e) {
            Toast.makeText(Negocio.this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }


    }

    public void Cancelar(View view){
        LimpiaPantalla();
        psNuevo="1";
        HabilitaPantalla(false);
    }

    public void LlamaProductos(View view){

        Intent intent = new Intent(this, SubirProducto.class);
        intent.putExtra("DatosGloables", G);
        TextView TxtData = (TextView)findViewById(R.id.lblCLiente);
        intent.putExtra("Cliente", TxtData.getText().toString());
        intent.putExtra("CodEval", sCodEval);
        startActivity(intent);

    }

    public void LlamaSubirFotos(View view){
        Intent intent = new Intent(this, SubirFotos.class);
        intent.putExtra("DatosGloables", G);
        EditText txtData = (EditText)findViewById(R.id.TxtDoc);
        intent.putExtra("vDoc", txtData.getText().toString().trim());
        startActivity(intent);
        //this.finish();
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

}
