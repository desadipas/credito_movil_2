package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.adaptador.clsAdapterEntidad;
import com.example.nsilva.miapp1.adaptador.clsAdapterRubro;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.Rubro;
import com.example.nsilva.miapp1.entidad.dEntidad;
import com.example.nsilva.miapp1.entidad.dFotos;
import com.example.nsilva.miapp1.entidad.dProductosServ;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.eNegocioEntidades;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.eNegocioRubros;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eProductosServ;
import com.example.nsilva.miapp1.entidad.eZona;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import com.example.nsilva.miapp1.service.EnvioPersonaNegocio;
import java.util.List;
import java.util.Locale;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;

public class EvaluacionNueva extends BaseActivity implements AdapterView.OnItemSelectedListener, LocationListener {

    public static final int REQUEST_OBTENER_UBICACION = 2000;
    public static final int REQUEST_OBTENER_UBICACION_DOMI = 2001;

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
    public boolean bDatosTemporales=false;
    // true cuando se abre desde aprobacionnueva: solo se muestran los datos, sin editar ni grabar
    public boolean bSoloLectura=false;
    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;
    public Double LatitudDomi;
    public Double LongitudDomi;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    private String mDirAbsoluto = null;
    Uri selectedImage;
    ArrayList<dFotos> ListaFotos;
    ArrayList<dProductosServ> ListaProductosServ;
    ArrayList<clsProductoServ> ListaProdServ;
    Spinner cbotipofoto;

    TextView TxtDoc;
    TextView lblCLiente;
    TextView lblFechaEval;
    TextView lbllatitud;
    TextView lbllongitud;
    TextView lbllatdomi;
    TextView lbllongdomi;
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
    RecyclerView  lsventas;

    EditText txtinventario;

    EditText txtefectivo;
    //EditText txtdepmn;
    //EditText txtdepme;
    //EditText txtctaxcob;
    //EditText txtinmuebles;
    EditText txtmaqyequip;
    //EditText txtventassemanales;
    //EditText txtprodserv;
    EditText txtmontobueno;
    EditText txtnumdiabueno;
    EditText txtmontonormal;
    //EditText txtcomprasemanal;
    EditText txtalquiler;
    EditText txtservicios;
    EditText txtotros;
    EditText txthijos;
    EditText txtalimentacion;
    EditText txttransportefam;
    EditText txtalquilerfam;
    EditText txtserviciosfam;
    EditText txtcomentarios;
    //EditText txtdeudas;
    EditText txtotrosingresos;
    EditText txtcomentariosotrosingresos;
    Switch swtrabajoinformal;
    LinearLayout llynroinformales;
    LinearLayout llymontoinformales;
    EditText txtnroinformales;
    EditText txtmontoinformales;
    RecyclerView rvRubros;
    Button btnAgregarRubro;
    clsAdapterRubro adapterRubro;
    EditText etUtilidadBrutaTotal;
    EditText etOtrosIngresos;
    EditText etGasFamOtros;
    EditText etCostOpeTransporte;
    RecyclerView rvFinancieras;
    Button btnAgregarFinancieras;
    clsAdapterEntidad adapterEntidad;
    EditText etDeudasFinTotal;
    EditText etGastosNegocio;
    EditText etGastosTotalFam;
    EditText etUtilidadNetaTotal;
    EditText etEndeudamientoMax;
    TextView tvAsumeCuotaDiaria;
    TextView tvAsumeSemanal;
    TextView tvAsumeCatorcenal;
    TextView tvAsumeMensual;
    ArrayList<dEntidad> ListaEntidades;
    ArrayList<Rubro> ListaNegociosRubro;
    TextView tvEndeudamiento;
    Button cmdtomarfoto;

    private String rutaFotoActual;
    public boolean bCargaDatos=false;

    public static final int MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE = 123;
    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final String KEY_PHOTO_PATH = "photo_path";
    private static final int REQUEST_CAMERA_PERMISSION = 100;
    // Tope de imágenes por tipo de foto (cbotipofoto)
    private static final int MAX_FOTOS_POR_TIPO = 15;
    // Resolución y calidad con que se guarda/envía cada foto (EnviaNegocioOnline)
    private static final int FOTO_LADO_MAX = 800;
    private static final int FOTO_CALIDAD_JPEG = 60;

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
                    appDatabase = AppDatabas.getIntance(EvaluacionNueva.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    EvaluacionNueva.this.finish();
                    Toast.makeText(EvaluacionNueva.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("1",EvaluacionNueva.this);
                    if (R.compareTo("1")!=0){
                        EvaluacionNueva.this.finish();
                        Toast.makeText(EvaluacionNueva.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("1",EvaluacionNueva.this);
                    if (R.compareTo("1")!=0){
                        EvaluacionNueva.this.finish();
                        Toast.makeText(EvaluacionNueva.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(EvaluacionNueva.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(EvaluacionNueva.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    public void RecuperaNegocio(View v){
        if (bSoloLectura) return;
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
            byte [] encodeByte= Base64.decode(encodedString,Base64.DEFAULT);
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
                lblFechaEval.setText("Fecha de Evaluación :");

                if (N.size()>0) {
                    String fEval = N.get(0).dFechaEvaluacion;
                    lblFechaEval.setText("Fecha de Evaluación : " + (fEval == null ? "" : fEval.trim()));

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

                    txtefectivo.setText(String.valueOf(N.get(0).nCajaEfectivo));
                    //txtdepmn.setText(String.valueOf(N.get(0).nDepositosMN));
                    //txtdepme.setText(String.valueOf(N.get(0).nDepositosME));
                    //txtctaxcob.setText(String.valueOf(N.get(0).nCuentasXCob));
                    txtinventario.setText(String.valueOf(N.get(0).nMontoInventario));
                    //txtinmuebles.setText(String.valueOf(N.get(0).nInmuebles));
                    txtmaqyequip.setText(String.valueOf(N.get(0).nMaquinYEquipos));
                    //txtventassemanales.setText(String.valueOf(N.get(0).nVentasSemanal));
                    txtalquiler.setText(String.valueOf(N.get(0).nGastoAlquiler));
                    txtservicios.setText(String.valueOf(N.get(0).nMontoServicios));
                    txtotros.setText(String.valueOf(N.get(0).nOtros));
                    txthijos.setText(String.valueOf(N.get(0).nNumHijos));
                    txtalimentacion.setText(String.valueOf(N.get(0).nGasFamAlimentac));
                    txttransportefam.setText(String.valueOf(N.get(0).nGasFamTransporte));
                    txtalquilerfam.setText(String.valueOf(N.get(0).nGasFamAlquiler));
                    txtserviciosfam.setText(String.valueOf(N.get(0).nGasFamServicios));
                    txtcomentarios.setText(String.valueOf(N.get(0).cComentarios));

                    // mdipas 2024
                    txtmontobueno.setText(String.valueOf(N.get(0).nMontoDBueno));
                    txtnumdiabueno.setText(String.valueOf(N.get(0).nNroDBuenoSeman));
                    txtmontonormal.setText(String.valueOf(N.get(0).nMontoDiaNormal));

                    txtcomentariosotrosingresos.setText(String.valueOf(N.get(0).cComentariosOtrosIngresos));
                    txtotrosingresos.setText(String.valueOf(N.get(0).nOtrosIngresos));

                    lbllatitud.setText(String.valueOf(N.get(0).nLatitud));
                    lbllongitud.setText(String.valueOf(N.get(0).nLongitud));

                    LatitudDomi = N.get(0).nLatitudDomi;
                    LongitudDomi = N.get(0).nLongitudDomi;
                    lbllatdomi.setText(LatitudDomi == null ? "" : String.valueOf(LatitudDomi));
                    lbllongdomi.setText(LongitudDomi == null ? "" : String.valueOf(LongitudDomi));

                    txtnroinformales.setText(String.valueOf(N.get(0).nNroInformales));
                    txtmontoinformales.setText(String.valueOf(N.get(0).nMontoInformales));
                    swtrabajoinformal.setChecked( getChecked( N.get(0).nTrabajaConInformales ) );


                    //CARGA FOTOS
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

                    // mdipas diciembre
                    etGasFamOtros.setText( String.valueOf(N.get(0).nGasFamOtros));
                    etCostOpeTransporte.setText( String.valueOf(N.get(0).nCosOpeTransp));

                    etUtilidadBrutaTotal.setText( String.valueOf(N.get(0).nUtilidadBrutaTotal));
                    etGastosNegocio.setText( String.valueOf(N.get(0).nGastosNegocio));
                    etGastosTotalFam.setText( String.valueOf(N.get(0).nGastosTotalFam));
                    etDeudasFinTotal.setText( String.valueOf(N.get(0).nDeudasFinancieras));
                    etUtilidadNetaTotal.setText( String.valueOf(N.get(0).nUtilidadNetaTotal));
                    etEndeudamientoMax.setText( String.valueOf(N.get(0).nEndeudamientoMax));
                    tvAsumeCuotaDiaria.setText( String.valueOf(N.get(0).nAsumeCuotaDiaria));
                    tvAsumeSemanal.setText( String.valueOf(N.get(0).nAsumeSemanal));
                    tvAsumeCatorcenal.setText( String.valueOf(N.get(0).nAsumeCatorcenal));
                    tvAsumeMensual.setText( String.valueOf(N.get(0).nAsumeMensual));
                    // Cargar rubros
                    List<eNegocioRubros> lista;
                    lista = appDatabase.GetNegociosRubrosDAO().ListaNegocioRubro( txtDoc.getText().toString().trim() );
                    //lista = appDatabase.GetNegociosRubrosDAO().ListaNegocioRubroEval( N.get(0).nCodEval );
                    ListaNegociosRubro = new ArrayList<>();
                    Rubro rubro;
                    for (i = 0; i <= lista.size() - 1; i++) {
                        rubro = new Rubro( lista.get(i).nombre, lista.get(i).ventaDiariaDN, lista.get(i).ventaDiariaDB, lista.get(i).ventaSemanalDN,
                                lista.get(i).ventaSemanalDB,
                                lista.get(i).ventaMensualDN,
                                lista.get(i).ventaMensualDB,
                                lista.get(i).CostoPorcDN,
                                lista.get(i).CostoPorcDB,
                                lista.get(i).CostoDN,
                                lista.get(i).CostoDB,
                                lista.get(i).UtilidadPorcDN,
                                lista.get(i).UtilidadPorcDB,
                                lista.get(i).UtilidadDN,
                                lista.get(i).UtilidadDB,
                                lista.get(i).totalVentaMensual, lista.get(i).totalUtilidadMensual );
                        ListaNegociosRubro.add(rubro);
                    }
                    adapterRubro.addAll( ListaNegociosRubro );
                    rvRubros.scrollToPosition( adapterRubro.getItemCount() - 1);

                    // Cargar deudas financieras
                    List<eNegocioEntidades> listaE;
                    listaE = appDatabase.GetNegociosEntidadesDAO().ListaNegocioEntidad( txtDoc.getText().toString().trim() );
                    //listaE = appDatabase.GetNegociosEntidadesDAO().ListaNegocioEntidadEval( N.get(0).nCodEval );
                    ListaEntidades = new ArrayList<>();
                    dEntidad entidad;
                    for (i = 0; i <= listaE.size() - 1; i++) {
                        entidad = new dEntidad( listaE.get(i).nombre, listaE.get(i).deuda );
                        ListaEntidades.add( entidad );
                    }
                    adapterEntidad.addAll( ListaEntidades );
                    rvFinancieras.scrollToPosition( adapterEntidad.getItemCount() - 1);
                    // end


                }

            }
        }

        // Los datos temporales se cargan aunque la persona no esté en tabla_persona
        // (la sincronización trunca tabla_persona, pero no DatosTemporal/DatosTemporalFotos)
        if (bDatosTemporales) {
            CargaDatosTemporales(txtDoc.getText().toString().trim());
        }

    }

    private void CargaDatosTemporales(String cDoc) {
        try {
            List<com.example.nsilva.miapp1.entidad.eDatosTemporal> D = appDatabase.GetDatosTemporalDAO().GetPorDoc(cDoc);
            List<com.example.nsilva.miapp1.entidad.eDatosTemporalFotos> FT = appDatabase.GetDatosTemporalFotosDAO().ListaFotos(cDoc);
            if (D.size() == 0 && FT.size() == 0) return;

            if (ListaFotos == null) ListaFotos = new ArrayList<dFotos>();

            int nFotosNuevas = 0;
            for (int i = 0; i <= FT.size() - 1; i++) {
                boolean bExiste = false;
                for (dFotos E : ListaFotos) {
                    if (E.uploadBuffer != null && E.uploadBuffer.equals(FT.get(i).nImagen)) {
                        bExiste = true;
                        break;
                    }
                }
                if (bExiste) continue;
                dFotos F = new dFotos();
                F.iFoto = StringToBitMap_2(FT.get(i).nImagen);
                F.cCodTipo = FT.get(i).cCodTipo;
                F.cTipo = FT.get(i).cNomTipo;
                F.uploadBuffer = FT.get(i).nImagen;
                F.cRutaFoto = FT.get(i).cRutaImagen;
                ListaFotos.add(F);
                nFotosNuevas++;
            }
            RecyclerView ListaData = (RecyclerView) findViewById(R.id.lsfotos);
            ListaData.setHasFixedSize(true);
            ListaData.setLayoutManager(new LinearLayoutManager(this));
            ListaData.setAdapter(new clsAdapterListaFotos(ListaFotos));

            if (D.size() > 0) {
                if ((Latitud == null || Latitud == 0.0) && (Longitud == null || Longitud == 0.0)
                        && D.get(0).nLatitud != null && D.get(0).nLongitud != null
                        && (D.get(0).nLatitud != 0.0 || D.get(0).nLongitud != 0.0)) {
                    Latitud = D.get(0).nLatitud;
                    Longitud = D.get(0).nLongitud;
                    lbllatitud.setText(String.valueOf(Latitud));
                    lbllongitud.setText(String.valueOf(Longitud));
                }
                if ((LatitudDomi == null || LatitudDomi == 0.0) && (LongitudDomi == null || LongitudDomi == 0.0)
                        && D.get(0).nLatitudDomi != null && D.get(0).nLongitudDomi != null
                        && (D.get(0).nLatitudDomi != 0.0 || D.get(0).nLongitudDomi != 0.0)) {
                    LatitudDomi = D.get(0).nLatitudDomi;
                    LongitudDomi = D.get(0).nLongitudDomi;
                    lbllatdomi.setText(String.valueOf(LatitudDomi));
                    lbllongdomi.setText(String.valueOf(LongitudDomi));
                }
            }

            Toast.makeText(this, "Se cargaron los Datos Temporales (" + nFotosNuevas + " fotos nuevas)", Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, "No se pudieron cargar los datos temporales: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluacion_nueva);

        bCargaDatos=true;

        TxtDoc=(TextView)findViewById(R.id.TxtDoc);
        lblCLiente=(TextView)findViewById(R.id.lblCLiente);
        lblFechaEval=(TextView)findViewById(R.id.lblFechaEval);
        TxtRazonSoc=(EditText)findViewById(R.id.TxtRazonSoc);
        TxtDirNeg=(EditText)findViewById(R.id.TxtDirNeg);
        txtRef=(EditText)findViewById(R.id.txtRef);
        cbodep=(Spinner)findViewById(R.id.cbodep);
        cboprov=(Spinner)findViewById(R.id.cboprov);
        cboDist=(Spinner)findViewById(R.id.cboDist);
        cboZona=(Spinner)findViewById(R.id.cboZona);
        cboActEcon=(Spinner)findViewById(R.id.cboActEcon);
        TxtFecNeg=(EditText)findViewById(R.id.TxtFecNeg);

        txtefectivo=(EditText)findViewById(R.id.txtefectivo);
        txtinventario=(EditText)findViewById(R.id.txtinventario);
        txtmaqyequip=(EditText)findViewById(R.id.txtmaqyequip);
        txtmontobueno=(EditText)findViewById(R.id.txtmontobueno);
        txtnumdiabueno=(EditText)findViewById(R.id.txtnumdiabueno);
        txtmontonormal=(EditText)findViewById(R.id.txtmontonormal);
        txtalquiler=(EditText)findViewById(R.id.txtalquiler);
        txtservicios=(EditText)findViewById(R.id.txtservicios);
        txtotros=(EditText)findViewById(R.id.txtotros);
        txthijos=(EditText)findViewById(R.id.txthijos);
        txtalimentacion=(EditText)findViewById(R.id.txtalimentacion);
        txttransportefam=(EditText)findViewById(R.id.txttransportefam);
        txtalquilerfam=(EditText)findViewById(R.id.txtalquilerfam);
        txtserviciosfam=(EditText)findViewById(R.id.txtserviciosfam);
        txtcomentarios=(EditText)findViewById(R.id.txtcomentarios);

        lbllongitud=(TextView)findViewById(R.id.lbllongitud);
        lbllatitud=(TextView)findViewById(R.id.lbllatitud);
        lbllongdomi=(TextView)findViewById(R.id.lbllongdomi);
        lbllatdomi=(TextView)findViewById(R.id.lbllatdomi);



        lsfotos=(RecyclerView)findViewById(R.id.lsfotos);
        txtotrosingresos = findViewById(R.id.txtotrosingresos);
        txtcomentariosotrosingresos = findViewById(R.id.txtcomentariosotrosingresos);

        swtrabajoinformal = findViewById( R.id.swtrabajoinformal );
        llynroinformales = findViewById( R.id.llynroinformales );
        llymontoinformales = findViewById( R.id.llymontoinformales );
        txtnroinformales = findViewById( R.id.txtnroinformales );
        txtmontoinformales = findViewById( R.id.txtmontoinformales );
        rvRubros = findViewById(R.id.rvRubros);
        btnAgregarRubro = findViewById( R.id.btnAgregarRubro );
        etUtilidadBrutaTotal = findViewById(R.id.etUtilidadBrutaTotal);
        etOtrosIngresos = findViewById(R.id.etOtrosIngresos);
        etGasFamOtros = findViewById(R.id.etGasFamOtros);
        etCostOpeTransporte = findViewById(R.id.etCostOpeTransporte);
        rvFinancieras = findViewById(R.id.rvFinancieras);
        btnAgregarFinancieras = findViewById( R.id.btnAgregarFinancieras );
        etDeudasFinTotal = findViewById(R.id.etDeudasFin);
        etGastosNegocio = findViewById(R.id.etGastosNegocio);
        etGastosTotalFam = findViewById(R.id.etGastosFam);
        etUtilidadNetaTotal = findViewById(R.id.etUtilidadNetaTotal);
        etEndeudamientoMax = findViewById(R.id.etEndeudamientoMax);
        tvAsumeCuotaDiaria = findViewById(R.id.tvAsumeCuotaDiaria);
        tvAsumeSemanal = findViewById(R.id.tvAsumeSemanal);
        tvAsumeCatorcenal = findViewById(R.id.tvAsumeCatorcenal);
        tvAsumeMensual = findViewById(R.id.tvAsumeMensual);
        tvEndeudamiento = findViewById(R.id.tvEndeudamiento);

        txtcomentarios.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (event == null) {
                    if (actionId == EditorInfo.IME_ACTION_DONE) {
                        // Capture soft enters in a singleLine EditText that is the last EditText
                        // This one is useful for the new list case, when there are no existing ListItems
                        txtcomentarios.clearFocus();
                        InputMethodManager inputMethodManager = (InputMethodManager) getApplicationContext().getSystemService(Context.INPUT_METHOD_SERVICE);
                        inputMethodManager.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.RESULT_UNCHANGED_SHOWN);
                    } else if (actionId == EditorInfo.IME_ACTION_NEXT) {
                        // Capture soft enters in other singleLine EditTexts
                    } else if (actionId == EditorInfo.IME_ACTION_GO) {
                    } else {
                        // Let the system handle all other null KeyEvents
                        return false;
                    }
                } else if (actionId == EditorInfo.IME_NULL) {
                    // Capture most soft enters in multi-line EditTexts and all hard enters;
                    // They supply a zero actionId and a valid keyEvent rather than
                    // a non-zero actionId and a null event like the previous cases.
                    if (event.getAction() == KeyEvent.ACTION_DOWN) {
                        // We capture the event when the key is first pressed.
                    } else {
                        // We consume the event when the key is released.
                        return true;
                    }
                } else {
                    // We let the system handle it when the listener is triggered by something that
                    // wasn't an enter.
                    return false;
                }
                return true;
            }
        });

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");
        bDatosTemporales=intent.getBooleanExtra("bDatosTemporales", false);
        bSoloLectura=intent.getBooleanExtra("bSoloLectura", false);

        // ValidaUsuario(); // mdipas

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

        // En modo solo lectura no se pide ubicación ni se activa el GPS
        if (!bSoloLectura) {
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
        } // fin if (!bSoloLectura)
        //NuevoRegistro();

        swtrabajoinformal.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if( isChecked ){
                    llymontoinformales.setVisibility(View.VISIBLE);
                    llynroinformales.setVisibility(View.VISIBLE);
                    txtnroinformales.requestFocus();
                }
                else {
                    llymontoinformales.setVisibility(View.GONE);
                    llynroinformales.setVisibility(View.GONE);
                    txtnroinformales.setText("0");
                    txtmontoinformales.setText("0");
                }
            }
        });

        // mdipas diciembre
        appDatabase = AppDatabas.getIntance(EvaluacionNueva.this);
        double porc = Double.parseDouble( appDatabase.GetVarnegocioDAO().getVarnegocio( Constantes.VARNEGOCIO_PORC_ENDEUDAMIENTO_MAX ).cCodVal );
        tvEndeudamiento.setText( "Endeudamiento Máximo " + porc + "% :" );
        ListaNegociosRubro = new ArrayList<>();
        ListaEntidades = new ArrayList<>();

        List<Rubro> rubros = new ArrayList<>();
        adapterRubro = new clsAdapterRubro(rubros, new clsAdapterRubro.OnRubroAction() {
            @Override
            public void onEdit(Rubro rubro, int position) {
                if (bSoloLectura) return;
                mostrarDialogoEditar(rubro, position);
            }

            @Override
            public void onDelete(int position) {
                if (bSoloLectura) return;
                new AlertDialog.Builder(EvaluacionNueva.this )
                        .setTitle("Eliminar rubro")
                        .setMessage("¿Deseas eliminar este rubro?")
                        .setPositiveButton("Eliminar", (d, w) -> adapterRubro.remove(position))
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        },data -> {
            Log.d("RV", "Rubros actuales: " + data.size());
            recalcularTotales(data);
        }
        );
        rvRubros.setLayoutManager(new LinearLayoutManager(this));
        rvRubros.setAdapter(adapterRubro);

        List<dEntidad> entidad = new ArrayList<>();
        adapterEntidad = new clsAdapterEntidad(entidad, new clsAdapterEntidad.OnEntidadAction() {
            @Override
            public void onEdit(dEntidad entidad, int position) {
                if (bSoloLectura) return;
                mostrarDialogoEditarEntidad( entidad, position);
            }

            @Override
            public void onDelete(int position) {
                if (bSoloLectura) return;
                new AlertDialog.Builder(EvaluacionNueva.this )
                        .setTitle("Eliminar entidad")
                        .setMessage("¿Deseas eliminar esta entidad?")
                        .setPositiveButton("Eliminar", (d, w) -> adapterEntidad.remove(position))
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        },data -> {
            Log.d("RV", "Entidades actuales: " + data.size());
            recalcularTotalesEntidad(data);
        }
        );
        rvFinancieras.setLayoutManager(new LinearLayoutManager(this));
        rvFinancieras.setAdapter(adapterEntidad);
        //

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

        // mdipas diciembre

        btnAgregarRubro.setOnClickListener(v -> mostrarDialogoAgregar());
        btnAgregarFinancieras.setOnClickListener( view -> mostrarDialogoAgregarFinanciera() );

        TextWatcher watcherGastoNegocio = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }
            private void calcular() {
                double costOpeTransporte = parse( etCostOpeTransporte.getText().toString() );
                double alquilerNego  = parse( txtalquiler.getText().toString() );
                double serviciosNego  = parse( txtservicios.getText().toString() );
                double otrosNego  = parse( txtotros.getText().toString() );
                double gastoNego =  costOpeTransporte + alquilerNego + serviciosNego + otrosNego;
                etGastosNegocio.setText( String.valueOf( gastoNego ) );
            }
            private double parse(String v) {
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
            }
        };

        TextWatcher watcherGastoFamiliares = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }
            private void calcular() {
                double alquilerFam = parse( txtalquilerfam.getText().toString() );
                double otrosFam  = parse( etGasFamOtros.getText().toString() );
                int nroDepend  = parseInt( txthijos.getText().toString() );
                double otrosNego  = parse( txtalimentacion.getText().toString() );
                double transdiario  = parse( txttransportefam.getText().toString() );
                double agualuz  = parse( txtserviciosfam.getText().toString() );
                double totalDepend = 0.;
                /*
                if (nroDepend>0){
                    totalDepend = nroDepend * otrosNego;
                }
                */

                double gastoFam =  otrosNego + alquilerFam + otrosFam + totalDepend +transdiario+agualuz;
                etGastosTotalFam.setText( String.valueOf( gastoFam ) );
            }
            private double parse(String v) {
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
            }
            private int parseInt(String v) {
                if (v == null || v.isEmpty()) return 0;
                return Integer.parseInt(v);
            }
        };

        TextWatcher watcherUtilidadNetaTotal = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }
            private void calcular() {
                double utilBrutaTotal = parse( etUtilidadBrutaTotal.getText().toString() );
                double otrosIng  = parse( txtotrosingresos.getText().toString() );
                double gastosNego  = parse( etGastosNegocio.getText().toString() );
                double gastosFam  = parse( etGastosTotalFam.getText().toString() );
                double deudasFinancieras  = parse( etDeudasFinTotal.getText().toString() );
                double utilidadNetaTotal =  utilBrutaTotal + otrosIng - gastosNego - gastosFam - deudasFinancieras;
                etUtilidadNetaTotal.setText( String.valueOf( utilidadNetaTotal <= 0 ? 0. : utilidadNetaTotal ) );
            }
            private double parse(String v) {
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
            }
        };

        TextWatcher watcherEndeudamientoMax = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }
            private void calcular() {
                appDatabase = AppDatabas.getIntance(EvaluacionNueva.this);
                double porc = Double.parseDouble( appDatabase.GetVarnegocioDAO().getVarnegocio( Constantes.VARNEGOCIO_PORC_ENDEUDAMIENTO_MAX ).cCodVal );
                double utilidadNetaTotal = parse( etUtilidadNetaTotal.getText().toString() );
                double endudamientoMax = 0.;
                if ( utilidadNetaTotal > 0 ) {
                    endudamientoMax = ( utilidadNetaTotal * porc ) / 100 ;
                }
                etEndeudamientoMax.setText( String.valueOf( endudamientoMax <= 0 ? 0. : endudamientoMax ) );
            }
            private double parse(String v) {
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
            }
        };

        TextWatcher watcherAsumir = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }
            private void calcular() {
                double endudamientoMax = parse( etEndeudamientoMax.getText().toString() );
                if ( endudamientoMax > 0 ) {
                    tvAsumeCuotaDiaria.setText( String.valueOf( (endudamientoMax/20 <= 0) ? 0. : endudamientoMax/20 ) );
                    tvAsumeSemanal.setText( String.valueOf( ( endudamientoMax/4 <= 0) ? 0. : endudamientoMax/4 ) );
                    tvAsumeCatorcenal.setText( String.valueOf( ( endudamientoMax/2 <= 0) ? 0. : endudamientoMax/2 ) );
                    tvAsumeMensual.setText( String.valueOf( endudamientoMax ) );
                }
                else{
                    tvAsumeCuotaDiaria.setText( String.valueOf( 0. ) );
                    tvAsumeSemanal.setText( String.valueOf( 0. ) );
                    tvAsumeCatorcenal.setText( String.valueOf( 0. ) );
                    tvAsumeMensual.setText( String.valueOf( 0. ) );
                }
            }
            private double parse(String v) {
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
            }
        };

        etEndeudamientoMax.addTextChangedListener( watcherAsumir );
        etUtilidadNetaTotal.addTextChangedListener( watcherEndeudamientoMax );
        etUtilidadBrutaTotal.addTextChangedListener( watcherUtilidadNetaTotal );
        txtotrosingresos.addTextChangedListener( watcherUtilidadNetaTotal );
        etGastosNegocio.addTextChangedListener( watcherUtilidadNetaTotal );
        etGastosTotalFam.addTextChangedListener( watcherUtilidadNetaTotal );
        etDeudasFinTotal.addTextChangedListener( watcherUtilidadNetaTotal );

        txtalquilerfam.addTextChangedListener( watcherGastoFamiliares );
        etGasFamOtros.addTextChangedListener( watcherGastoFamiliares );
        txthijos.addTextChangedListener( watcherGastoFamiliares );
        txtalimentacion.addTextChangedListener( watcherGastoFamiliares );

        etCostOpeTransporte.addTextChangedListener( watcherGastoNegocio );
        txtalquiler.addTextChangedListener( watcherGastoNegocio );
        txtservicios.addTextChangedListener( watcherGastoNegocio );
        txtotros.addTextChangedListener( watcherGastoNegocio );

        // Si la Activity se recreó (p. ej. al girar el celular), recuperamos la ruta
        if (savedInstanceState != null) {
            rutaFotoActual = savedInstanceState.getString(KEY_PHOTO_PATH);
        }

        //cmdtomarfoto=(Button) findViewById(R.id.cmdtomarfoto);
        //cmdtomarfoto.setOnClickListener(v -> verificarPermisoYAbrirCamara());

        if (bSoloLectura) {
            AplicaSoloLectura();
        }

    }

    // Modo solo lectura (invocado desde aprobacionnueva): muestra los datos cargados sin permitir cambios
    private void AplicaSoloLectura() {
        HabilitaPantalla(false);

        int[] ocultar = { R.id.cmdBuscar, R.id.cmdAceptar, R.id.cmdCancelar, R.id.cmdtomarfoto,
                R.id.cbotipofoto, R.id.GPS, R.id.cmdgpsdomi, R.id.btnAgregarRubro, R.id.btnAgregarFinancieras };
        for (int id : ocultar) {
            View v = findViewById(id);
            if (v != null) v.setVisibility(View.GONE);
        }

        int[] deshabilitar = { R.id.etUtilidadBrutaTotal, R.id.etOtrosIngresos, R.id.etGastosNegocio,
                R.id.etGastosFam, R.id.etDeudasFin, R.id.etUtilidadNetaTotal, R.id.etEndeudamientoMax };
        for (int id : deshabilitar) {
            View v = findViewById(id);
            if (v != null) v.setEnabled(false);
        }

        setTitle("Evaluación (solo lectura)");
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



        appDatabase = AppDatabas.getIntance(EvaluacionNueva.this);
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


        appDatabase = AppDatabas.getIntance(EvaluacionNueva.this);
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

        //TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
        //TxtData.setEnabled(b);


        Button Boton = (Button) findViewById(R.id.cmdAceptar);
        Boton.setEnabled(b);

        Boton = (Button) findViewById(R.id.cmdCancelar);
        Boton.setEnabled(b);

        Boton = (Button) findViewById(R.id.cmdBuscar);
        Boton.setEnabled(!b);

        //TxtGastoMenFam.setEnabled(b);
        txtefectivo.setEnabled(b);
        //txtdepmn.setEnabled(b);
        //txtdepme.setEnabled(b);
        //txtctaxcob.setEnabled(b);
        txtinventario.setEnabled(b);
        //txtinmuebles.setEnabled(b);
        txtmaqyequip.setEnabled(b);
        //txtventassemanales.setEnabled(b);
        //txtprodserv.setEnabled(b);
        txtmontobueno.setEnabled(b);
        txtnumdiabueno.setEnabled(b);
        txtmontonormal.setEnabled(b);
        //txtcomprasemanal.setEnabled(b);
        txtalquiler.setEnabled(b);
        txtservicios.setEnabled(b);
        txtotros.setEnabled(b);
        txthijos.setEnabled(b);
        txtalimentacion.setEnabled(b);
        txttransportefam.setEnabled(b);
        txtalquilerfam.setEnabled(b);
        txtserviciosfam.setEnabled(b);
        txtcomentarios.setEnabled(b);
        txtRef.setEnabled(b);
        txtotrosingresos.setEnabled(b);
        txtcomentariosotrosingresos.setEnabled(b);
        swtrabajoinformal.setEnabled(b);
        txtnroinformales.setEnabled(b);
        txtmontoinformales.setEnabled(b);

        // mdipas diciembre
        etGasFamOtros.setEnabled(b);
        etCostOpeTransporte.setEnabled(b);
        btnAgregarRubro.setEnabled(b);
        btnAgregarFinancieras.setEnabled(b);
        //
    }

    public void LimpiaPantalla(){


        TextView LbltData = (TextView)findViewById(R.id.lblCLiente);
        LbltData.setText("");
        lblFechaEval.setText("Fecha de Evaluación :");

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


        //TxtData = (EditText)findViewById(R.id.TxtGastoMenFam);
        //TxtData.setText("");


        TxtData = (EditText)findViewById(R.id.txtRef);
        TxtData.setText("");

        //TxtGastoMenFam.setText("");
        txtefectivo.setText("");
        //txtdepmn.setText("");
        //txtdepme.setText("");
        //txtctaxcob.setText("");
        txtinventario.setText("");
        //txtinmuebles.setText("");
        txtmaqyequip.setText("");
        //txtventassemanales.setText("");
        //txtprodserv.setText("");
        txtmontobueno.setText("");
        txtnumdiabueno.setText("");
        txtmontonormal.setText("");
        //txtcomprasemanal.setText("");
        txtalquiler.setText("");
        txtservicios.setText("");
        txtotros.setText("");
        txthijos.setText("");
        txtalimentacion.setText("");
        txttransportefam.setText("");
        txtalquilerfam.setText("");
        txtserviciosfam.setText("");
        txtcomentarios.setText("");
        txtRef.setText("");
        txtotrosingresos.setText("");
        txtcomentariosotrosingresos.setText("");
        swtrabajoinformal.setChecked(false);
        txtnroinformales.setText("");
        txtmontoinformales.setText("");

        // mdipas diciembre
        etGasFamOtros.setText("");
        etCostOpeTransporte.setText("");
        etUtilidadBrutaTotal.setText("");
        etEndeudamientoMax.setText("");
        etGastosNegocio.setText("");
        etGastosTotalFam.setText("");
        etDeudasFinTotal.setText("");
        etUtilidadNetaTotal.setText("");
        tvAsumeCuotaDiaria.setText("");
        tvAsumeSemanal.setText("");
        tvAsumeCatorcenal.setText("");
        tvAsumeMensual.setText("");
        // end
    }

    public Boolean ValidaDatos(){

        DecimalFormat D= new DecimalFormat("###,###.00");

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

/*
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
            */


            /*
            if(!isNumeric(txtefectivo.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Caja Efectivo es Incorrecto")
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

                txtefectivo.requestFocus();
                return false;

            }

            if( D.parse(txtefectivo.getText().toString()).doubleValue()<0 ){
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Caja Efectivo es Incorrecto")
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

                txtefectivo.requestFocus();
                return false;

            }

            if(!isNumeric(txtinventario.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Inventario es Incorrecto")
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

                txtinventario.requestFocus();
                return false;

            }

            if( D.parse(txtinventario.getText().toString()).doubleValue()<0 ){
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Inventario es Incorrecto")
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

                txtinventario.requestFocus();
                return false;

            }

            if ( txtmaqyequip.getEditableText().toString().trim().equals("") ) {
                showPopupValidate("Atención!!", "Monto de Maquinaria y Equipos es Incorrecto", "Aceptar");
                txtmaqyequip.requestFocus();
                return false;
            }

            if ( Double.parseDouble( txtmaqyequip.getText().toString().trim() ) < 0 ){
                showPopupValidate("Atención!!", "Monto de Maquinaria y Equipos es Incorrecto", "Aceptar");
                txtmaqyequip.requestFocus();
                return false;
            }

            if(!isNumeric(txtmontobueno.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Dia Bueno es Incorrecto")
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

                txtmontobueno.requestFocus();
                return false;

            }

            if( D.parse(txtmontobueno.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto Dia Bueno es Incorrecto")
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

                txtmontobueno.requestFocus();
                return false;

            }

            if(!isNumeric(txtnumdiabueno.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de dias Buenos es Incorrecto")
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

                txtnumdiabueno.requestFocus();
                return false;

            }

            if( Integer.valueOf(txtnumdiabueno.getText().toString())<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de dias Buenos es Incorrecto")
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

                txtnumdiabueno.requestFocus();
                return false;

            }

            if(!isNumeric(txtmontonormal.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Venta de día Normal es Incorrecto")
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

                txtmontonormal.requestFocus();
                return false;

            }

            if( D.parse(txtmontonormal.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Venta de día Normal es Incorrecto")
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

                txtmontonormal.requestFocus();
                return false;

            }

            */

            if( !isNumeric( txtotrosingresos.getText().toString() ) ){
                showPopupValidate("Monto de Otros Ingresos es Incorrecto");
                txtotrosingresos.requestFocus();
                return false;
            }

            if( D.parse( txtotrosingresos.getText().toString() ).doubleValue() < 0 ){
                showPopupValidate("Monto de Otros Ingresos es Incorrecto");
                txtotrosingresos.requestFocus();
                return false;
            }

            if ( txtcomentariosotrosingresos.getEditableText().toString().trim().equals("") ) {
                showPopupValidate("Ingresar sus Comentarios Otros Ingresos");
                txtcomentariosotrosingresos.requestFocus();
                return false;
            }

            if(!isNumeric(txtalquiler.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Alquiler Negocio es Incorrecto")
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

                txtalquiler.requestFocus();
                return false;

            }

            if( D.parse(txtalquiler.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Alquiler Negocio es Incorrecto")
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

                txtalquiler.requestFocus();
                return false;

            }

            if(!isNumeric(txtservicios.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Servicios es Incorrecto")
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

                txtservicios.requestFocus();
                return false;

            }

            if( D.parse(txtservicios.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Servicios es Incorrecto")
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

                txtservicios.requestFocus();
                return false;

            }

            if(!isNumeric(txtotros.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Otros es Incorrecto")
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

                txtotros.requestFocus();
                return false;

            }

            if( D.parse(txtotros.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Otros es Incorrecto")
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

                txtotros.requestFocus();
                return false;

            }

            if( swtrabajoinformal.isChecked() ){
                if ( !txtnroinformales.getEditableText().toString().trim().equals("") ) {
                    if ( Integer.valueOf( txtnroinformales.getText().toString().trim() ) <= 0 ){
                        showPopupValidate("Ingresar el Numero de Informales.");
                        txtnroinformales.requestFocus();
                        return false;
                    }
                }
                else{
                    showPopupValidate("Ingresar el Numero de Informales.");
                    txtnroinformales.requestFocus();
                    return false;
                }
                if(!isNumeric(txtmontoinformales.getText().toString()) ){
                    showPopupValidate("Ingresar el Monto Total de Informales.");
                    txtmontoinformales.requestFocus();
                    return false;
                }
                else{
                    showPopupValidate("Ingresar el Monto Total de Informales.");
                    txtmontoinformales.requestFocus();
                    return false;
                }
            }

            if(!isNumeric(txthijos.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Hijos es Incorrecto")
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

                txthijos.requestFocus();
                return false;

            }

            if( D.parse(txthijos.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Numero de Hijos es Incorrecto")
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

                txthijos.requestFocus();
                return false;

            }

            if(!isNumeric(txtalimentacion.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Alimentación es Incorrecto")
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

                txtalimentacion.requestFocus();
                return false;

            }

            if( D.parse(txtalimentacion.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Alimentación es Incorrecto")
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

                txtalimentacion.requestFocus();
                return false;

            }

            if(!isNumeric(txttransportefam.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Transporte es Incorrecto")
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

                txttransportefam.requestFocus();
                return false;

            }

            if( D.parse(txttransportefam.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Transporte es Incorrecto")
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

                txttransportefam.requestFocus();
                return false;

            }

            if(!isNumeric(txtalquilerfam.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Alquileres es Incorrecto")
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

                txtalquilerfam.requestFocus();
                return false;

            }

            if( D.parse(txtalquilerfam.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Alquileres es Incorrecto")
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

                txtalquilerfam.requestFocus();
                return false;

            }

            if(!isNumeric(txtserviciosfam.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Servicios Fam. es Incorrecto")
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

                txtserviciosfam.requestFocus();
                return false;

            }

            if( D.parse(txtserviciosfam.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Servicios Fam. es Incorrecto")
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

                txtserviciosfam.requestFocus();
                return false;

            }

            if ( txtcomentarios.getEditableText().toString().trim().equals("") ) {
                showPopupValidate("Ingresar sus Comentarios");
                txtcomentarios.requestFocus();
                return false;
            }


/*
            if(!isNumeric(txtdeudas.getText().toString()) ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Gasto Financiero es Incorrecto")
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

                txtdeudas.requestFocus();
                return false;

            }

            if( D.parse(txtdeudas.getText().toString()).doubleValue()<0 ){

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Monto de Gasto Financiero es Incorrecto")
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

                txtdeudas.requestFocus();
                return false;

            }
*/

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



            if( ListaProdServ != null ){
                if (ListaProdServ.size()<3){
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setMessage("Debe Registrar por lo menos 3 productos o servicios que el Negocio Vende")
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

            if ( Latitud == null || Longitud == null ){
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setMessage("No Se ha Localizado la Ubicación.")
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

            if ( Latitud != null || Longitud != null ){
                if ( Latitud == 0.0 || Longitud == 0.0 ){
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setMessage("No Se ha Localizado la Ubicación.")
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

        } catch (Exception e) {
            Toast.makeText(EvaluacionNueva.this,e.getMessage(),Toast.LENGTH_SHORT).show();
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
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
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
        //bmOptions.inJustDecodeBounds = true;
        bmOptions.inJustDecodeBounds = false;
        bmOptions.inSampleSize = factor;
        bmOptions.inPurgeable = true;
        return rotarBitmap(uri, BitmapFactory.decodeFile(uri, bmOptions));
    }

    // Cuenta las fotos de ListaFotos que pertenecen al tipo indicado
    private int contarFotosPorTipo(String cCodTipo) {
        int n = 0;
        if (ListaFotos == null || cCodTipo == null) return 0;
        for (dFotos f : ListaFotos) {
            if (f.cCodTipo != null && f.cCodTipo.trim().equals(cCodTipo.trim())) n++;
        }
        return n;
    }

    // Devuelve true (y muestra un Toast) si el tipo seleccionado ya llegó al tope de imágenes
    private boolean tipoFotoExcedido() {
        if (cbotipofoto.getSelectedItem() == null) return false;
        String item = cbotipofoto.getSelectedItem().toString();
        if (item.length() < 15) return false;
        String cTipo = item.substring(0, item.length() - 15).trim();
        String cCod = item.substring(item.length() - 15).trim();
        if (contarFotosPorTipo(cCod) >= MAX_FOTOS_POR_TIPO) {
            Toast.makeText(EvaluacionNueva.this,
                    "Se excedió el máximo de " + MAX_FOTOS_POR_TIPO + " imágenes para el tipo " + cTipo,
                    Toast.LENGTH_SHORT).show();
            return true;
        }
        return false;
    }

    // Decodifica la foto ya reducida (lado mayor = ladoMax), corrigiendo la orientación EXIF
    private Bitmap decodificarReducido(String ruta, int ladoMax) {
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(ruta, bounds);
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null;

        int ladoOriginal = Math.max(bounds.outWidth, bounds.outHeight);
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inSampleSize = getPowerOfTwoForSampleRatio((double) ladoOriginal / ladoMax);
        Bitmap bmp = BitmapFactory.decodeFile(ruta, opts);
        if (bmp == null) return null;

        float escala = Math.min(1f, (float) ladoMax / Math.max(bmp.getWidth(), bmp.getHeight()));
        if (escala < 1f) {
            Bitmap reducido = Bitmap.createScaledBitmap(bmp,
                    Math.round(bmp.getWidth() * escala),
                    Math.round(bmp.getHeight() * escala), true);
            if (reducido != bmp) bmp.recycle();
            bmp = reducido;
        }
        Bitmap rotado = rotarBitmap(ruta, bmp);
        if (rotado != bmp) bmp.recycle();
        return rotado;
    }

    private Bitmap estamparFechaHora(Bitmap origen) {
        return com.example.nsilva.miapp1.utils.Utilidades.estamparFechaHora(origen);
    }

    public void TomarFoto(View view){
        if (bSoloLectura) return;
        if (cbotipofoto.getSelectedItem()==null){
            Toast.makeText(EvaluacionNueva.this, "Debe Seleccionar un tipo de foto", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tipoFotoExcedido()) return;
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
            return;
        }
        abrirCamara();
    }

    // Abre la cámara y guarda la foto como <fecha-hora>.jpg en getExternalFilesDir
    private void abrirCamara() {
        try {
            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            File file = new File(getExternalFilesDir(null), getCurrentDateAndTime() + ".jpg");
            selectedImage = FileProvider.getUriForFile(getApplicationContext(), getPackageName() + ".provider", file);
            mDirAbsoluto = file.getAbsolutePath();
            takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, selectedImage);
            takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
            // No usar resolveActivity(): en Android 11+ devuelve null sin <queries> (AGP 3.2.0 no lo soporta)
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No hay app de cámara", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo abrir la cámara: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public void LimpiaProductoServicio(){
        //txtprodserv.setText("");
        //txtcomprasemanal.setText("");
        txtmontobueno.setText("");
        txtmontonormal.setText("");
        txtnumdiabueno.setText("");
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
                    //if (data.getClipData() == null) {

                        // Respaldo: el tipo pudo cambiar mientras la cámara estaba abierta
                        if (tipoFotoExcedido()) return;

                        // Decodificar una sola vez ya reducida (lado mayor = FOTO_LADO_MAX) y con orientación corregida
                        Bitmap bmp = decodificarReducido(mDirAbsoluto, FOTO_LADO_MAX);
                        if (bmp == null) {
                            Toast.makeText(EvaluacionNueva.this, "No se pudo leer la foto", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        // Sello de fecha y hora sobre la imagen reducida
                        bmp = estamparFechaHora(bmp);

                        // Comprimir una sola vez: los mismos bytes se guardan en el .jpg y se envían
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        bmp.compress(Bitmap.CompressFormat.JPEG, FOTO_CALIDAD_JPEG, baos);
                        bmp.recycle();
                        byte[] bytes = baos.toByteArray();
                        try {
                            FileOutputStream fos = new FileOutputStream(mDirAbsoluto);
                            fos.write(bytes);
                            fos.close();
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                        String uploadBuffer =  Base64.encodeToString(bytes, Base64.NO_WRAP);

                        Bitmap bmpTempo;
                        bmpTempo = getThumbnail(selectedImage, 80);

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
                  /*  } else {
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


                    }*/

                }
                else if ( requestCode == REQUEST_OBTENER_UBICACION_DOMI ) {
                    LongitudDomi = data.getDoubleExtra("Longitud", 0);
                    LatitudDomi = data.getDoubleExtra("Latitud", 0);
                    lbllongdomi.setText( String.valueOf( LongitudDomi ) );
                    lbllatdomi.setText( String.valueOf( LatitudDomi ) );
                }
                else if ( requestCode == REQUEST_OBTENER_UBICACION ) {
                    Longitud = data.getDoubleExtra("Longitud", 0);
                    Latitud= data.getDoubleExtra("Latitud", 0);
                    if (Longitud!=null){
                        lbllongitud.setText( String.valueOf( Longitud ) );
                    }
                    if (Latitud!=null){
                        lbllatitud.setText( String.valueOf( Latitud ) );
                    }
                }

            }
            else{


            }//onCaptureImageResult(data);
        } catch (Exception e) {
            Toast.makeText(EvaluacionNueva.this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }


    }

    public void GrabaDatos(View view){
        if (bSoloLectura) return;

        DecimalFormat D= new DecimalFormat("###,###.00");


        if (ValidaDatos()==false){
            return;
        }

        //GRABAR DATA
        //final String Metodo = "RegistraNegocio";

        try {

            eNegocio oNeg;

            EditText txtData = (EditText)findViewById(R.id.TxtDoc);

            // Editar: se parte del registro existente para no perder los campos que no están
            // en el formulario (nCodEval, dFechaEvaluacion, cCodDist, nRefrigerio, nTransporte, dFechareg)
            appDatabase = AppDatabas.getIntance(EvaluacionNueva.this);
            List<eNegocio> lExiste = appDatabase.GetNegocioDAO().ListaNegocio(txtData.getText().toString().trim());
            if (lExiste != null && lExiste.size() > 0) {
                oNeg = lExiste.get(0);
            } else {
                oNeg = new eNegocio();
                oNeg.dFechareg = new Date();
            }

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

            oNeg.nNumTrab=0;

            //oNeg.nGastosMensFam=D.parse(TxtGastoMenFam.getText().toString().trim()).doubleValue();
            oNeg.nVentadialv=0.0;
            oNeg.nVentadiasd=0.0;
            //oNeg.nComprasSemanal=D.parse(txtcomprasemanal.getText().toString().trim()).doubleValue();
            oNeg.nCajaEfectivo=0.0;//D.parse(txtefectivo.getText().toString().trim()).doubleValue();
            oNeg.nMontoInventario=0.0;//D.parse(txtinventario.getText().tohx  String().trim()).doubleValue();
            oNeg.nGastoAlquiler=D.parse(txtalquiler.getText().toString().trim()).doubleValue();
            //oNeg.nGastoFinanciero=D.parse(txtdeudas.getText().toString().trim()).doubleValue();
            oNeg.nGastoPrestamistas=0.0;
            oNeg.nMontoVentasDiarias=0.0;
            //oNeg.nDepositosMN=D.parse(txtdepmn.getText().toString().trim()).doubleValue();
            //oNeg.nDepositosME=D.parse(txtdepme.getText().toString().trim()).doubleValue();
            //oNeg.nCuentasXCob=D.parse(txtctaxcob.getText().toString().trim()).doubleValue();
            //oNeg.nInmuebles=D.parse(txtinmuebles.getText().toString().trim()).doubleValue();
            oNeg.nMaquinYEquipos=0.0;//D.parse(txtmaqyequip.getText().toString().trim()).doubleValue();
            oNeg.nMontoServicios=D.parse(txtservicios.getText().toString().trim()).doubleValue();
            oNeg.nOtros=D.parse(txtotros.getText().toString().trim()).doubleValue();
            //oNeg.nVentasSemanal=D.parse(txtventassemanales.getText().toString().trim()).doubleValue();
            oNeg.nNumHijos=D.parse(txthijos.getText().toString().trim()).intValue();
            oNeg.nGasFamAlimentac=D.parse(txtalimentacion.getText().toString().trim()).doubleValue();
            oNeg.nGasFamTransporte=D.parse(txttransportefam.getText().toString().trim()).doubleValue();
            oNeg.nGasFamAlquiler=D.parse(txtalquilerfam.getText().toString().trim()).doubleValue();
            oNeg.nGasFamServicios=D.parse(txtserviciosfam.getText().toString().trim()).doubleValue();
            oNeg.cComentarios=txtcomentarios.getText().toString().trim();
            // Ingresos y gastos del negocio  // mdipas 2024
            oNeg.nMontoDiaNormal  = 0.0;//D.parse(txtmontonormal.getText().toString().trim()).doubleValue();
            oNeg.nNroDBuenoSeman  = 0;//Integer.valueOf ( txtnumdiabueno.getText().toString().trim() );
            oNeg.nMontoDBueno  = 0.0;//D.parse(txtmontobueno.getText().toString().trim()).doubleValue();

            oNeg.nOtrosIngresos = D.parse( txtotrosingresos.getText().toString().trim() ).doubleValue();
            oNeg.cComentariosOtrosIngresos = txtcomentariosotrosingresos.getText().toString().trim();

            oNeg.nTrabajaConInformales = getValorSwitch( swtrabajoinformal );
            if  ( oNeg.nTrabajaConInformales == 0 ){
                oNeg.nNroInformales = 0;
                oNeg.nMontoInformales  = 0.;
            }else{
                oNeg.nNroInformales = Integer.valueOf ( txtnroinformales.getText().toString().trim() );
                oNeg.nMontoInformales  = D.parse( txtmontoinformales.getText().toString().trim() ).doubleValue();
            }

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
            oNeg.nLatitudDomi = LatitudDomi == null ? 0.0 : LatitudDomi;
            oNeg.nLongitudDomi = LongitudDomi == null ? 0.0 : LongitudDomi;

            // mdipas diciembre
            oNeg.nGasFamOtros = parseDoubleSafe( etGasFamOtros );
            oNeg.nCosOpeTransp = parseDoubleSafe( etCostOpeTransporte );
            oNeg.nUtilidadBrutaTotal = parseDoubleSafe( etUtilidadBrutaTotal );
            oNeg.nGastosNegocio = parseDoubleSafe( etGastosNegocio ) ;
            oNeg.nGastosTotalFam = parseDoubleSafe( etGastosTotalFam ) ;
            oNeg.nDeudasFinancieras = parseDoubleSafe( etDeudasFinTotal );
            oNeg.nUtilidadNetaTotal = parseDoubleSafe( etUtilidadNetaTotal );
            oNeg.nEndeudamientoMax = parseDoubleSafe( etEndeudamientoMax );
            oNeg.nAsumeCuotaDiaria = parseDoubleSafe( tvAsumeCuotaDiaria );
            oNeg.nAsumeSemanal = parseDoubleSafe( tvAsumeSemanal );
            oNeg.nAsumeCatorcenal = parseDoubleSafe( tvAsumeCatorcenal );
            oNeg.nAsumeMensual = parseDoubleSafe( tvAsumeMensual );
            // end

            oNeg.nActualizado=1;
            oNeg.nEnviado=0; // pendiente hasta que el servidor confirme (146)

            // 1) Siempre se graba primero en el celular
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

            //Graba Productos y Servicios
            if (ListaProductosServ!=null){ // mdipas 2024
                appDatabase.GetProductosServDAO().EliminaProductosServicios(oNeg.cDoc);
                eProductosServ PS;
                for(i=0;i<=ListaProductosServ.size()-1;i++){
                    PS=new eProductosServ();
                    PS.cDescripcion=ListaProductosServ.get(i).cDescripcion;
                    PS.cDoc=oNeg.cDoc;
                    PS.nComprasSemanal=ListaProductosServ.get(i).nComprasSemanal;
                    PS.nMontoDiaBueno=ListaProductosServ.get(i).nMontoDiaBueno;
                    PS.nMontoDiaNormal=ListaProductosServ.get(i).nMontoDiaNormal;
                    PS.nNumDiasBuenos=ListaProductosServ.get(i).nNumDiasBuenos;
                    PS.nNumDiasNormal=ListaProductosServ.get(i).nNumDiasNormal;

                    appDatabase.GetProductosServDAO().insert(PS);
                }
            }

            //Grabar rubro - mdipas diciembre
            if ( ListaNegociosRubro != null ){
                appDatabase.GetNegociosRubrosDAO().EliminaNegocioRubro( oNeg.cDoc );
                eNegocioRubros PS;
                for( i=0; i<= ListaNegociosRubro.size()-1; i++ ){
                    PS = new eNegocioRubros();
                    PS.nombre = ListaNegociosRubro.get(i).nombre;
                    PS.cDoc= oNeg.cDoc;
                    PS.ventaDiariaDN = ListaNegociosRubro.get(i).ventaDiariaDN;
                    PS.ventaDiariaDB = ListaNegociosRubro.get(i).ventaDiariaDB;
                    PS.ventaSemanalDN = ListaNegociosRubro.get(i).ventaSemanalDN;
                    PS.ventaSemanalDB = ListaNegociosRubro.get(i).ventaSemanalDB;
                    PS.ventaMensualDN = ListaNegociosRubro.get(i).ventaMensualDN;
                    PS.ventaMensualDB = ListaNegociosRubro.get(i).ventaMensualDB;
                    PS.CostoPorcDN = ListaNegociosRubro.get(i).CostoPorcDN;
                    PS.CostoPorcDB = ListaNegociosRubro.get(i).CostoPorcDB;
                    PS.CostoDN = ListaNegociosRubro.get(i).CostoDN;
                    PS.CostoDB = ListaNegociosRubro.get(i).CostoDB;
                    PS.UtilidadPorcDN = ListaNegociosRubro.get(i).UtilidadPorcDN;
                    PS.UtilidadPorcDB = ListaNegociosRubro.get(i).UtilidadPorcDB;
                    PS.UtilidadDN = ListaNegociosRubro.get(i).UtilidadDN;
                    PS.UtilidadDB = ListaNegociosRubro.get(i).UtilidadDB;
                    PS.totalVentaMensual = ListaNegociosRubro.get(i).totalVentaMensual;
                    PS.totalUtilidadMensual = ListaNegociosRubro.get(i).totalUtilidadMensual;
                    PS.nCodEval = oNeg.nCodEval;
                    appDatabase.GetNegociosRubrosDAO().insert( PS );
                }
            }


            //Grabar financieras deudas - mdipas diciembre
            if ( ListaEntidades != null ){
                appDatabase.GetNegociosEntidadesDAO().EliminaNegocioEntidad( oNeg.cDoc );
                eNegocioEntidades PS;
                for( i=0; i<= ListaEntidades.size()-1; i++ ){
                    PS = new eNegocioEntidades();
                    PS.cDoc = oNeg.cDoc;
                    PS.nombre = ListaEntidades.get(i).nombre;
                    PS.deuda = ListaEntidades.get(i).deuda;
                    appDatabase.GetNegociosEntidadesDAO().insert( PS );
                }
            }

            // 2) Registro en línea (nSolicitud 146)
            EnviaNegocioOnline(oNeg.cDoc);


        } catch (Exception e) {
            Toast.makeText(EvaluacionNueva.this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }


    }

    private void EnviaNegocioOnline(String cDoc){
        final Button cmdGraba = findViewById(R.id.cmdAceptar);
        if (cmdGraba != null) cmdGraba.setEnabled(false);
        this.pd = ProgressDialog.show(this, "Procesando", "Registrando evaluación de negocio...", true, false);

        EnvioPersonaNegocio.enviarNegocio(this, G, cDoc, new EnvioPersonaNegocio.Resultado() {
            @Override
            public void fin(int estado, String mensaje) {
                if (EvaluacionNueva.this.pd != null) EvaluacionNueva.this.pd.dismiss();
                if (cmdGraba != null) cmdGraba.setEnabled(true);
                if (isFinishing()) return;

                if (estado == EnvioPersonaNegocio.RECHAZADO) {
                    // El backend no aceptó el registro: se muestra su mensaje y se queda en pantalla
                    new AlertDialog.Builder(EvaluacionNueva.this)
                            .setTitle("Evaluación de Negocio")
                            .setMessage(mensaje.isEmpty() ? "El servidor no aceptó el registro" : mensaje)
                            .setPositiveButton("Aceptar", null)
                            .show();
                    return;
                }

                if (estado == EnvioPersonaNegocio.ENVIADO) {
                    Toast.makeText(EvaluacionNueva.this, mensaje.isEmpty() ? "Evaluación registrada en línea" : mensaje, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(EvaluacionNueva.this, mensaje, Toast.LENGTH_LONG).show();
                }
                EvaluacionNueva.this.finish();
            }
        });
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


    public void GrabaDatosGeo(View view) {
        if (bSoloLectura) return;
        // mdipas 2024
        /*
        if (Latitud!=null){
            lbllongitud.setText( String.valueOf( Longitud ) );
        }
        if (Latitud!=null){
            lbllatitud.setText( String.valueOf( Latitud ) );
        }
        */
        Intent intent = new Intent( getApplication(), ubicaciongps.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("ncodcred", 0);
        intent.putExtra("nTipoVerificacion", 0);
        intent.putExtra( "Longitud", Longitud );
        intent.putExtra( "Latitud", Latitud );
        startActivityForResult( intent, REQUEST_OBTENER_UBICACION );
    }

    // Reutiliza ubicaciongps para registrar la geolocalización del domicilio
    public void GrabaDatosGeoDomi(View view) {
        if (bSoloLectura) return;
        Intent intent = new Intent( getApplication(), ubicaciongps.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("ncodcred", 0);
        intent.putExtra("nTipoVerificacion", 0);
        intent.putExtra("cTextoBoton", "Registrar Ubicación de Domicilio");
        intent.putExtra( "Longitud", LongitudDomi );
        intent.putExtra( "Latitud", LatitudDomi );
        startActivityForResult( intent, REQUEST_OBTENER_UBICACION_DOMI );
    }

    private int getValorSwitch( Switch sw ){
        return sw.isChecked() ? 1 : 0;
    }

    private boolean getChecked( int valor ){
        return valor == 1 ? true : false;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                abrirCamara();
            } else {
                Toast.makeText(this, "Se necesita el permiso de cámara para tomar fotos", Toast.LENGTH_LONG).show();
            }
            return;
        }
        if (requestCode == MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE ) {
            if ( grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED ) {
                //checkPermissionREAD_EXTERNAL_STORAGE( this );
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
            } else {
                showPopup("Aviso", "Es necesario que active los permisos de ubicación para verificar la zona de cobertura.");
            }
        }
    }

    private void mostrarDialogoAgregar() {

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_rubro, null);

        EditText etNombre   = view.findViewById(R.id.etNombreRubro);

        EditText etVentaNormal = view.findViewById(R.id.etVentaNormal);
        EditText etPorcUtilidadDN = view.findViewById(R.id.etPorcUtilidadDN);
        TextView tvVentaSemanalDN = view.findViewById(R.id.tvVentaSemanalDN);
        TextView tvVentaMensualDN = view.findViewById(R.id.tvVentaMensualDN);
        TextView tvCostoPorcDN = view.findViewById(R.id.tvCostoPorcDN);
        TextView tvCostoDN = view.findViewById(R.id.tvCostoDN);
        TextView tvUtilidadDN = view.findViewById(R.id.tvUtilidadDN);

        EditText etVentaBueno = view.findViewById(R.id.etVentaBueno);
        EditText etPorcUtilidadDB = view.findViewById(R.id.etPorcUtilidadDB);
        TextView tvVentaSemanalDB = view.findViewById(R.id.tvVentaSemanalDB);
        TextView tvVentaMensualDB = view.findViewById(R.id.tvVentaMensualDB);
        TextView tvCostoPorcDB = view.findViewById(R.id.tvCostoPorcDB);
        TextView tvCostoDB = view.findViewById(R.id.tvCostoDB);
        TextView tvUtilidadDB = view.findViewById(R.id.tvUtilidadDB);
        TextView tvTotalUtilidadMensual = view.findViewById(R.id.tvTotalUtilidadMensual);
        TextView tvTotalVentasMensual = view.findViewById( R.id.tvTotalVentasMensual );


        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }

            private void calcular() {
                double ventaDiaria = parse(etVentaNormal.getText().toString());
                double porcUtil    = parse(etPorcUtilidadDN.getText().toString());
                double ventaSemanal = ventaDiaria * 4;
                double ventaMensual = ventaSemanal * 4;
                double porcCosto = 100 - porcUtil;
                double costo     = (ventaMensual * porcCosto) / 100;
                double utilidad  = (ventaMensual * porcUtil) / 100;
                tvVentaSemanalDN.setText(String.valueOf(ventaSemanal));
                tvVentaMensualDN.setText(String.valueOf(ventaMensual));
                tvCostoPorcDN.setText(porcCosto + "%");
                tvCostoDN.setText(String.valueOf(costo));
                tvUtilidadDN.setText(String.valueOf(utilidad));

                double ventaMensualDB = parse( tvVentaMensualDB.getText().toString() );
                double utilidadDN = parse( tvUtilidadDN.getText().toString());
                double utilidadDB  = parse( tvUtilidadDB.getText().toString());
                tvTotalUtilidadMensual.setText( String.valueOf(utilidadDN + utilidadDB) );
                tvTotalVentasMensual.setText( String.valueOf( ventaMensual +  ventaMensualDB ) );
            }

            private double parse(String v) {
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
            }
        };

        TextWatcher watcher2 = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }
            private void calcular() {
                double ventaDiaria = parse(etVentaBueno.getText().toString());
                double porcUtil  = parse(etPorcUtilidadDB.getText().toString());
                double ventaSemanal = ventaDiaria * 2;
                double ventaMensual = ventaSemanal * 4;
                double porcCosto = 100 - porcUtil;
                double costo     = (ventaMensual * porcCosto) / 100;
                double utilidad  = (ventaMensual * porcUtil) / 100;
                tvVentaSemanalDB.setText(String.valueOf(ventaSemanal));
                tvVentaMensualDB.setText(String.valueOf(ventaMensual));
                tvCostoPorcDB.setText(porcCosto + "%");
                tvCostoDB.setText(String.valueOf(costo));
                tvUtilidadDB.setText(String.valueOf(utilidad));

                double ventaMensualDN = parse( tvVentaMensualDN.getText().toString() );
                double utilidadDN = parse( tvUtilidadDN.getText().toString());
                double utilidadDB  = parse( tvUtilidadDB.getText().toString());
                tvTotalUtilidadMensual.setText( String.valueOf(utilidadDN + utilidadDB) );
                tvTotalVentasMensual.setText( String.valueOf( ventaMensual +  ventaMensualDN ) );

            }
            private double parse(String v) {
                /*
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
                 */
                if (v == null) return 0;
                v = v.replace("%", "").trim();
                if (v.isEmpty()) return 0;

                try {
                    return Double.parseDouble(v);
                } catch (NumberFormatException e) {
                    return 0;
                }
            }
        };

        etVentaNormal.addTextChangedListener(watcher);
        etPorcUtilidadDN.addTextChangedListener(watcher);

        etVentaBueno.addTextChangedListener(watcher2);
        etPorcUtilidadDB.addTextChangedListener(watcher2);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Agregar Rubro")
                .setView(view)
                .setPositiveButton("AGREGAR", null) // 👈 luego lo manejamos
                .setNegativeButton("CANCELAR", null)
                .create();
        dialog.setOnShowListener(d -> {
            Button btnAgregar = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnAgregar.setOnClickListener(v -> {
                String nombre =  etNombre.getText().toString();
                double ventaN = parseDoubleSafe(etVentaNormal); //Double.parseDouble( etVentaNormal.getText().toString() );
                double ventaB =  parseDoubleSafe(etVentaBueno); //Double.parseDouble( etVentaBueno.getText().toString() );
                double porcUDB = parseDoubleSafe(etPorcUtilidadDB); //Double.parseDouble( etPorcUtilidadDB.getText().toString() );
                double porcUDN = parseDoubleSafe(etPorcUtilidadDN); //Double.parseDouble( etPorcUtilidadDN.getText().toString() );

                if ( nombre.length() <= 0) {
                    etNombre.setError("Debe ingresar el nombre");
                    etNombre.requestFocus();
                    return;
                }

                if (ventaN <= 0) {
                    etVentaNormal.setError("Debe ser mayor a 0");
                    etVentaNormal.requestFocus();
                    return;
                }
                if (ventaB <= 0) {
                    etVentaBueno.setError("Debe ser mayor a 0");
                    etVentaBueno.requestFocus();
                    return;
                }
                if (porcUDB <= 0) {
                    etPorcUtilidadDB.setError("Debe ser mayor a 0");
                    etPorcUtilidadDB.requestFocus();
                    return;
                }
                if (porcUDN <= 0) {
                    etPorcUtilidadDN.setError("Debe ser mayor a 0");
                    etPorcUtilidadDN.requestFocus();
                    return;
                }

                String rubro = etNombre.getText().toString();
                double ventaDiariaDN = Double.parseDouble( etVentaNormal.getText().toString() );
                double ventaDiariaDB  = Double.parseDouble( etVentaBueno.getText().toString() );
                double ventaSemanalDN  = Double.parseDouble( tvVentaSemanalDN.getText().toString() );
                double ventaSemanalDB  = Double.parseDouble( tvVentaSemanalDB.getText().toString() );
                double ventaMensualDN  = Double.parseDouble( tvVentaMensualDN.getText().toString() );
                double ventaMensualDB  = Double.parseDouble( tvVentaMensualDB.getText().toString() );
                double CostoPorcDN  = 100.00 - Double.parseDouble( etPorcUtilidadDN.getText().toString() );
                double CostoPorcDB  = 100.00 - Double.parseDouble( etPorcUtilidadDB.getText().toString() );
                double CostoDN  = Double.parseDouble( tvCostoDN.getText().toString() );
                double CostoDB  = Double.parseDouble( tvCostoDB.getText().toString() );
                double UtilidadPorcDN  = Double.parseDouble( etPorcUtilidadDN.getText().toString() );
                double UtilidadPorcDB  = Double.parseDouble( etPorcUtilidadDB.getText().toString() );
                double UtilidadDN  = Double.parseDouble( tvUtilidadDN.getText().toString() );
                double UtilidadDB  = Double.parseDouble( tvUtilidadDB.getText().toString() );
                double totalVentaMensual  = Double.parseDouble( tvTotalVentasMensual.getText().toString() );
                double totalUtilidadMensual  = Double.parseDouble( tvTotalUtilidadMensual.getText().toString() );

                Rubro nuevo = new Rubro( rubro, ventaDiariaDN,
                        ventaDiariaDB,
                        ventaSemanalDN,
                        ventaSemanalDB,
                        ventaMensualDN,
                        ventaMensualDB,
                        CostoPorcDN,
                        CostoPorcDB,
                        CostoDN,
                        CostoDB,
                        UtilidadPorcDN,
                        UtilidadPorcDB,
                        UtilidadDN,
                        UtilidadDB,totalVentaMensual, totalUtilidadMensual);

                adapterRubro.agregarRubro(nuevo);
                rvRubros.scrollToPosition( adapterRubro.getItemCount() - 1);
                dialog.dismiss();
            });
        });
        dialog.show();
    }

    private void mostrarDialogoEditar(Rubro rubro, int position) {

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_rubro, null);

        EditText etNombre   = view.findViewById(R.id.etNombreRubro);
        EditText etVentaNormal = view.findViewById(R.id.etVentaNormal);
        EditText etPorcUtilidadDN = view.findViewById(R.id.etPorcUtilidadDN);
        TextView tvVentaSemanalDN = view.findViewById(R.id.tvVentaSemanalDN);
        TextView tvVentaMensualDN = view.findViewById(R.id.tvVentaMensualDN);
        TextView tvCostoPorcDN = view.findViewById(R.id.tvCostoPorcDN);
        TextView tvCostoDN = view.findViewById(R.id.tvCostoDN);
        TextView tvUtilidadDN = view.findViewById(R.id.tvUtilidadDN);
        EditText etVentaBueno = view.findViewById(R.id.etVentaBueno);
        EditText etPorcUtilidadDB = view.findViewById(R.id.etPorcUtilidadDB);
        TextView tvVentaSemanalDB = view.findViewById(R.id.tvVentaSemanalDB);
        TextView tvVentaMensualDB = view.findViewById(R.id.tvVentaMensualDB);
        TextView tvCostoPorcDB = view.findViewById(R.id.tvCostoPorcDB);
        TextView tvCostoDB = view.findViewById(R.id.tvCostoDB);
        TextView tvUtilidadDB = view.findViewById(R.id.tvUtilidadDB);
        TextView tvTotalUtilidadMensual = view.findViewById(R.id.tvTotalUtilidadMensual);
        TextView tvTotalVentasMensual = view.findViewById( R.id.tvTotalVentasMensual );

        // precargar datos
        etNombre.setText(String.valueOf(rubro.nombre));
        etVentaNormal.setText(String.valueOf(rubro.ventaDiariaDN));
        etVentaBueno.setText( String.valueOf( rubro.ventaDiariaDB ) );
        etPorcUtilidadDB.setText( String.valueOf(rubro.UtilidadPorcDB));
        etPorcUtilidadDN.setText( String.valueOf(rubro.UtilidadPorcDN));

        tvVentaSemanalDN.setText(String.valueOf(rubro.ventaSemanalDN));
        tvVentaMensualDN.setText(String.valueOf(rubro.ventaMensualDN));
        tvCostoPorcDN.setText(String.valueOf(rubro.CostoPorcDN  + "%" ));
        tvCostoDN.setText(String.valueOf(rubro.CostoDN));
        tvUtilidadDN.setText(String.valueOf(rubro.UtilidadDN));
        tvVentaSemanalDB.setText(String.valueOf(rubro.ventaSemanalDB));
        tvVentaMensualDB.setText(String.valueOf(rubro.ventaMensualDB));
        tvCostoPorcDB.setText(String.valueOf(rubro.CostoPorcDB  + "%"));
        tvCostoDB.setText(String.valueOf(rubro.CostoDB));
        tvUtilidadDB.setText(String.valueOf(rubro.UtilidadDB));
        tvTotalUtilidadMensual.setText(String.valueOf(rubro.totalUtilidadMensual));
        tvTotalVentasMensual.setText(String.valueOf(rubro.totalVentaMensual));

        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }

            private void calcular() {
                double ventaDiaria = parse(etVentaNormal.getText().toString());
                double porcUtil    = parse(etPorcUtilidadDN.getText().toString());
                double ventaSemanal = ventaDiaria * 4;
                double ventaMensual = ventaSemanal * 4;
                double porcCosto = 100 - porcUtil;
                double costo     = (ventaMensual * porcCosto) / 100;
                double utilidad  = (ventaMensual * porcUtil) / 100;
                tvVentaSemanalDN.setText(String.valueOf(ventaSemanal));
                tvVentaMensualDN.setText(String.valueOf(ventaMensual));
                tvCostoPorcDN.setText(porcCosto + "%");
                tvCostoDN.setText(String.valueOf(costo));
                tvUtilidadDN.setText(String.valueOf(utilidad));

                double ventaMensualDB = parse( tvVentaMensualDB.getText().toString() );
                double utilidadDN = parse( tvUtilidadDN.getText().toString());
                double utilidadDB  = parse( tvUtilidadDB.getText().toString());
                tvTotalUtilidadMensual.setText( String.valueOf(utilidadDN + utilidadDB) );
                tvTotalVentasMensual.setText( String.valueOf( ventaMensual +  ventaMensualDB ) );
            }

            private double parse(String v) {
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
            }
        };

        TextWatcher watcher2 = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                calcular();
            }

            private void calcular() {
                double ventaDiaria = parse(etVentaBueno.getText().toString());
                double porcUtil  = parse(etPorcUtilidadDB.getText().toString());
                double ventaSemanal = ventaDiaria * 2;
                double ventaMensual = ventaSemanal * 4;
                double porcCosto = 100 - porcUtil;
                double costo     = (ventaMensual * porcCosto) / 100;
                double utilidad  = (ventaMensual * porcUtil) / 100;
                tvVentaSemanalDB.setText(String.valueOf(ventaSemanal));
                tvVentaMensualDB.setText(String.valueOf(ventaMensual));
                tvCostoPorcDB.setText(porcCosto + "%");
                tvCostoDB.setText(String.valueOf(costo));
                tvUtilidadDB.setText(String.valueOf(utilidad));

                double ventaMensualDN = parse( tvVentaMensualDN.getText().toString() );
                double utilidadDN = parse( tvUtilidadDN.getText().toString());
                double utilidadDB  = parse( tvUtilidadDB.getText().toString());
                tvTotalUtilidadMensual.setText( String.valueOf(utilidadDN + utilidadDB) );
                tvTotalVentasMensual.setText( String.valueOf( ventaMensual +  ventaMensualDN ) );

            }

            private double parse(String v) {
                if (v == null || v.isEmpty()) return 0.;
                return Double.parseDouble(v);
            }
        };

        etVentaNormal.addTextChangedListener(watcher);
        etPorcUtilidadDN.addTextChangedListener(watcher);
        etVentaBueno.addTextChangedListener(watcher2);
        etPorcUtilidadDB.addTextChangedListener(watcher2);



        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Editar Rubro")
                .setView(view)
                .setPositiveButton("GUARDAR", null) // 👈 luego lo manejamos
                .setNegativeButton("CANCELAR", null)
                .create();
        dialog.setOnShowListener(d -> {
        Button btnEditar = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnEditar.setOnClickListener(v -> {

                String nombre =  etNombre.getText().toString();
                double ventaN = parseDoubleSafe(etVentaNormal); //Double.parseDouble( etVentaNormal.getText().toString() );
                double ventaB =  parseDoubleSafe(etVentaBueno); //Double.parseDouble( etVentaBueno.getText().toString() );
                double porcUDB = parseDoubleSafe(etPorcUtilidadDB); //Double.parseDouble( etPorcUtilidadDB.getText().toString() );
                double porcUDN = parseDoubleSafe(etPorcUtilidadDN); //Double.parseDouble( etPorcUtilidadDN.getText().toString() );

                if ( nombre.length() <= 0) {
                    etNombre.setError("Debe ingresar el nombre");
                    etNombre.requestFocus();
                    return;
                }

                if (ventaN <= 0) {
                    etVentaNormal.setError("Debe ser mayor a 0");
                    etVentaNormal.requestFocus();
                    return;
                }
                if (ventaB <= 0) {
                    etVentaBueno.setError("Debe ser mayor a 0");
                    etVentaBueno.requestFocus();
                    return;
                }
                if (porcUDB <= 0) {
                    etPorcUtilidadDB.setError("Debe ser mayor a 0");
                    etPorcUtilidadDB.requestFocus();
                    return;
                }
                if (porcUDN <= 0) {
                    etPorcUtilidadDN.setError("Debe ser mayor a 0");
                    etPorcUtilidadDN.requestFocus();
                    return;
                }

                rubro.nombre = etNombre.getText().toString();
                rubro.ventaDiariaDN = Double.parseDouble( etVentaNormal.getText().toString() );
                rubro.ventaDiariaDB  = Double.parseDouble( etVentaBueno.getText().toString() );
                rubro.ventaSemanalDN  = Double.parseDouble( tvVentaSemanalDN.getText().toString() );
                rubro.ventaSemanalDB  = Double.parseDouble( tvVentaSemanalDB.getText().toString() );
                rubro.ventaMensualDN  = Double.parseDouble( tvVentaMensualDN.getText().toString() );
                rubro.ventaMensualDB  = Double.parseDouble( tvVentaMensualDB.getText().toString() );
                rubro.CostoPorcDN  = 100.00 - Double.parseDouble( etPorcUtilidadDN.getText().toString() );
                rubro.CostoPorcDB  = 100.00 - Double.parseDouble( etPorcUtilidadDB.getText().toString() );
                rubro.CostoDN  = Double.parseDouble( tvCostoDN.getText().toString() );
                rubro.CostoDB  = Double.parseDouble( tvCostoDB.getText().toString() );
                rubro.UtilidadPorcDN  = Double.parseDouble( etPorcUtilidadDN.getText().toString() );
                rubro.UtilidadPorcDB  = Double.parseDouble( etPorcUtilidadDB.getText().toString() );
                rubro.UtilidadDN  = Double.parseDouble( tvUtilidadDN.getText().toString() );
                rubro.UtilidadDB  = Double.parseDouble( tvUtilidadDB.getText().toString() );
                rubro.totalUtilidadMensual = Double.parseDouble( tvTotalUtilidadMensual.getText().toString() );
                rubro.totalVentaMensual = Double.parseDouble( tvTotalVentasMensual.getText().toString() );

                adapterRubro.update(position, rubro);
                dialog.dismiss();


            });
        });
        dialog.show();
    }

    private void recalcularTotales( List<Rubro> data ) {
        ListaNegociosRubro = new ArrayList<>();
        int totalVentasMensual = 0;
        int totalUtilidad = 0;
        for (Rubro r : data) {
            totalUtilidad += r.totalUtilidadMensual;
            ListaNegociosRubro.add( r );
        }
        etUtilidadBrutaTotal.setText(String.valueOf( totalUtilidad ));

    }

    private double parseDoubleSafe(EditText et) {
        try {
            String v = et.getText().toString().trim();
            if (v.isEmpty()) return 0;
            return Double.parseDouble(v);
        } catch (Exception e) {
            return 0;
        }
    }

    private void mostrarDialogoAgregarFinanciera() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_financiera, null);
        EditText etNombreFin   = view.findViewById(R.id.etNombreFin);
        EditText etDeudaFin = view.findViewById(R.id.etDeudaFin);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Agregar Entidad")
                .setView(view)
                .setPositiveButton("AGREGAR", null)
                .setNegativeButton("CANCELAR", null)
                .create();
        dialog.setOnShowListener(d -> {
            Button btnAgregar = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnAgregar.setOnClickListener(v -> {
                String nombre =  etNombreFin.getText().toString();
                double deudaFin = parseDoubleSafe(etDeudaFin);

                if ( nombre.length() <= 0) {
                    etNombreFin.setError("Debe ingresar la entidad");
                    etNombreFin.requestFocus();
                    return;
                }

                if ( deudaFin <= 0) {
                    etDeudaFin.setError("Debe ser mayor a 0");
                    etDeudaFin.requestFocus();
                    return;
                }

                dEntidad nuevo = new dEntidad( nombre, deudaFin);
                adapterEntidad.agregarEntidad( nuevo );
                rvFinancieras.scrollToPosition( adapterRubro.getItemCount() - 1);

            dialog.dismiss();
            });
        });
        dialog.show();
    }

    private void mostrarDialogoEditarEntidad(dEntidad entidad, int position) {
        View view = LayoutInflater.from(this).inflate( R.layout.dialog_add_financiera, null);

        EditText etNombreFin  = view.findViewById(R.id.etNombreFin);
        EditText etDeudaFin = view.findViewById(R.id.etDeudaFin);

        // precargar datos
        etNombreFin.setText( String.valueOf( entidad.nombre));
        etDeudaFin.setText(String.valueOf( entidad.deuda ));

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Editar Entidad")
                .setView(view)
                .setPositiveButton("GUARDAR", null)
                .setNegativeButton("CANCELAR", null)
                .create();
        dialog.setOnShowListener(d -> {
            Button btnEditar = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnEditar.setOnClickListener(v -> {

                String nombre =  etNombreFin.getText().toString();
                double deuda = parseDoubleSafe(etDeudaFin);

                if ( nombre.length() <= 0) {
                    etNombreFin.setError("Debe ingresar el nombre");
                    etNombreFin.requestFocus();
                    return;
                }

                if ( deuda <= 0) {
                    etDeudaFin.setError("Debe ser mayor a 0");
                    etDeudaFin.requestFocus();
                    return;
                }

                entidad.nombre = etNombreFin.getText().toString();
                entidad.deuda = Double.parseDouble( etDeudaFin.getText().toString() );

                adapterEntidad.update(position, entidad);
                dialog.dismiss();


            });
        });
        dialog.show();

    }

    private void recalcularTotalesEntidad(List<dEntidad> data) {
        ListaEntidades = new ArrayList<>();
        double totalSaldo = 0;
        for (dEntidad r : data) {
            totalSaldo += r.deuda;
            ListaEntidades.add( r );
        }
        etDeudasFinTotal.setText(String.valueOf( totalSaldo ));
    }

    private double parseDoubleSafe(TextView tv) {
        if (tv == null || tv.getText() == null) return 0.0;

        String v = tv.getText().toString().trim();

        // elimina símbolos comunes
        v = v.replace("%", "").replace(",", "");

        if (v.isEmpty()) return 0.0;

        try {
            return Double.parseDouble(v);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_PHOTO_PATH, rutaFotoActual);
    }

}
