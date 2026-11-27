package com.example.nsilva.miapp1.ui;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import com.example.nsilva.miapp1.ActionCallback;
import com.example.nsilva.miapp1.BaseActivity;
import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.Constantes;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.RestService;
import com.example.nsilva.miapp1.adaptador.clsAdapterListaArticuloTasacion;
import com.example.nsilva.miapp1.adaptador.clsAdapterListaFotosTasacion;
import com.example.nsilva.miapp1.dFotosNegocio;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.clsArticuloTasacion;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;
import com.example.nsilva.miapp1.entidad.dFotos;
import com.example.nsilva.miapp1.entidad.eArticuloFamilia;
import com.example.nsilva.miapp1.entidad.eArticuloMarcas;
import com.example.nsilva.miapp1.entidad.eArticuloModelo;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.inNegocio;
import com.example.nsilva.miapp1.outNegocio;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.utils.Utilidades;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class Tasacion extends BaseActivity implements AdapterView.OnItemSelectedListener {

    EditText etDoc;
    EditText etNombres;
    EditText etMovil;
    EditText etDireccion;
    EditText etCorreo;
    EditText etMotivoEmpeno;
    EditText etMontoFinal;
    Spinner spFamilia;
    Spinner spMarca;
    Spinner spModelo;
    EditText etAnioCompra;
    Spinner spEstadoArticulo;
    Switch swLoUsa;
    EditText etMontoSol;
    Switch swAccesorios;
    Button btnFoto;
    RecyclerView rvFotos;
    RecyclerView rvArticulos;
    LinearLayout llyDatosArticulo;

    public ClaseGlobal G;
    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;
    Uri selectedImage;
    ArrayList<dFotos> ListaFotos;
    public boolean bCargaDatos = false;
    ArrayList<clsArticuloTasacion> ListaArticulos;

    private List<eArticuloFamilia> listFamilia;
    private List<eArticuloMarcas> listMarca;
    private List<eArticuloModelo> listModelo;
    private List<eCatalogocodigos> listEstado;
    private clsTasacionCliente clsTasacionCliente;

    private clsAdapterListaFotosTasacion adapterFotos;
    private clsAdapterListaArticuloTasacion adapter;

    private static final int PERMISSION_REQUEST_CAMERA = 3000;
    private static final int REQUEST_GRANT_PERMISSION_MANUALLY = 102;
    private static final int REQUEST_IMAGE_CAPTURE = 2;

    EditText etMarca;
    EditText etModelo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasacion);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGlobales");

        etDoc = findViewById( R.id.etDoc );
        etNombres = findViewById( R.id.etNombres );
        etMovil = findViewById( R.id.etMovil );
        etDireccion = findViewById( R.id.etDireccion );
        etCorreo = findViewById( R.id.etCorreo );
        etMotivoEmpeno = findViewById( R.id.etMotivoEmpeno );
        etMontoFinal = findViewById( R.id.etMontoFinal );
        spFamilia = findViewById( R.id.spFamilia );
        spMarca = findViewById( R.id.spMarca );
        spModelo = findViewById( R.id.spModelo );
        etAnioCompra =  findViewById( R.id.etAnioCompra );
        spEstadoArticulo = findViewById( R.id.spEstadoArticulo );
        swLoUsa = findViewById( R.id.swLoUsa );
        etMontoSol = findViewById( R.id.etMontoSol );
        swAccesorios = findViewById( R.id.swAccesorios );
        btnFoto = findViewById( R.id.btnFoto );
        rvFotos = findViewById( R.id.rvFotos );
        rvArticulos = findViewById( R.id.rvArticulos );
        llyDatosArticulo = findViewById( R.id.llyDatosArticulo );
        etMarca = findViewById( R.id.etMarca );
        etModelo = findViewById( R.id.etModelo );

        listFamilia = new ArrayList<>();
        listMarca = new ArrayList<>();
        listModelo = new ArrayList<>();

        spFamilia.setOnItemSelectedListener(this);
        spMarca.setOnItemSelectedListener(this);
        spModelo.setOnItemSelectedListener(this);

        LimpiaPantalla();

        adapterFotos = new clsAdapterListaFotosTasacion();
        rvFotos.setLayoutManager(new LinearLayoutManager( this ));
        rvFotos.setAdapter(adapterFotos);
        adapterFotos.setOnEliminarFoto(new clsAdapterListaFotosTasacion.OnEliminarFoto() {
            @Override
            public void onEliminarFoto(dFotos oRefe) {
                onClickEliminar( oRefe );
            }
        });

        adapter = new clsAdapterListaArticuloTasacion();
        rvArticulos.setLayoutManager( new LinearLayoutManager(this) );
        rvArticulos.setAdapter(adapter);
        adapter.setOnEliminarArticulo(new clsAdapterListaArticuloTasacion.OnEliminarArticulo() {
            @Override
            public void onEliminarArticulo(clsArticuloTasacion oArticulo) {
                onClickArticuloEliminar(oArticulo);
            }
        });

        getDatos();
    }

    private void getDatos() {
        try {
            appDatabase = AppDatabas.getIntance(this);
            listFamilia = appDatabase.GetArticulofamiliaDAO().ListaFamilias();
            Utilidades.setSpinnerArrayAdapter( spFamilia, listFamilia);
        } catch ( Exception e ) {
            Log.e("ERROR", e.getMessage());
        }
        try {
            listEstado = appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(Constantes.CATALOGO_DETERIORADO,String.valueOf( Constantes.CATALOGO_DETERIORADO ));
            Utilidades.setSpinnerArrayAdapter( spEstadoArticulo, listEstado);
        } catch ( Exception e ) {
            Log.e("ERROR", e.getMessage());
        }
    }

    public void SeleccionarGaleria(View view){
        if( !ValidaDatosArticulo() ){
            return;
        }
        habilitarArticulo(false);

        takePhoto();
        //getGallery()

    }

    private void getGallery(){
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

    private void habilitarArticulo( boolean b ) {
        spFamilia.setEnabled( b );
        spMarca.setEnabled( b );
        spModelo.setEnabled( b );
        spEstadoArticulo.setEnabled( b );
        swLoUsa.setEnabled( b );
        swAccesorios.setEnabled( b );
        etAnioCompra.setEnabled( b );
        etMontoSol.setEnabled( b );
        etModelo.setEnabled( b );
        etMarca.setEnabled( b );
        if ( b ){
            etMontoSol.setText("");
            etAnioCompra.setText("");
            swLoUsa.setChecked( false );
            swAccesorios.setChecked( false );
            etAnioCompra.requestFocus();
            etModelo.setText("");
            etMarca.setText("");
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Integer i;
        Spinner spZonas;
        ArrayAdapter adapter;
        if ( bCargaDatos ){
            return;
        }
        switch ( parent.getId() ){
            case R.id.spFamilia:
                appDatabase = AppDatabas.getIntance(this);
                    listMarca = appDatabase.GetArticuloMarcasDAO().ListaMarcasTodo( (int) listFamilia.get( spFamilia.getSelectedItemPosition() ).nIDFam );
                Utilidades.setSpinnerArrayAdapter( spMarca, listMarca);
                break;
            case R.id.spMarca:
                appDatabase = AppDatabas.getIntance(this);
                listModelo = appDatabase.GetArticuloModeloDAO().ListaModelosTodo( (int) listMarca.get( spMarca.getSelectedItemPosition() ).nCodMarca );
                Utilidades.setSpinnerArrayAdapter( spModelo, listModelo);
                if ( spMarca.getSelectedItem().toString().equals("OTROS") ){
                    etMarca.setVisibility( View.VISIBLE );
                }
                else{
                    etMarca.setVisibility( View.GONE );
                    etMarca.setText("");
                }
                break;
            case R.id.spModelo:
                if ( spModelo.getSelectedItem().toString().equals("OTROS") ){
                    etModelo.setVisibility( View.VISIBLE );
                }
                else{
                    etModelo.setVisibility( View.GONE );
                    etModelo.setText("");
                }
                break;
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }

    public void AgregarArticulo(View view){
        if( !ValidaDatosArticulo() ){
            return;
        }
        if( ListaFotos.size() == 0 ){
            showPopupValidate("Ingresar Fotos del Articulo.");
            return;
        }

        clsArticuloTasacion art;
        art = new clsArticuloTasacion();
        art.nCodFamilia = (int) listFamilia.get( spFamilia.getSelectedItemPosition() ).nIDFam;
        art.nCodMarca = (int) listMarca.get( spMarca.getSelectedItemPosition() ).nCodMarca;
        art.nCodModelo = (int) listModelo.get( spModelo.getSelectedItemPosition() ).nCodModelo;
        art.nMontoSolicitado = Double.valueOf( etMontoSol.getText().toString() );
        art.nAnioCompra = Integer.valueOf( etAnioCompra.getText().toString() );
        art.nEstadoArt = Integer.valueOf( listEstado.get( spEstadoArticulo.getSelectedItemPosition() ).cValor );
        art.nUsa = swLoUsa.isChecked()?1:0;
        art.nCuentaAccesorio = swAccesorios.isChecked()?1:0;
        art.cArticuloNombre = spFamilia.getSelectedItem().toString() + " / " + spMarca.getSelectedItem().toString() +" / "+ spModelo.getSelectedItem().toString();
        art.nID = ListaArticulos.size() + 1;
        if ( spMarca.getSelectedItem().toString().equals("OTROS") ){
            art.cMarca = etMarca.getText().toString().trim().toUpperCase();
            art.cModelo = etModelo.getText().toString().trim().toUpperCase();
            art.cArticuloNombre = spFamilia.getSelectedItem().toString() + " / " + art.cMarca +" / "+ art.cModelo;
        }/*
        if ( spModelo.getSelectedItem().toString().equals("OTROS") ){
            art.cModelo = etModelo.getText().toString().trim().toUpperCase();
        }*/
        dFotosNegocio FN;
        ArrayList<dFotosNegocio> listPhoto = new ArrayList<>();
        for ( int i = 0; i <= ListaFotos.size() - 1; i++ ) {
            FN = new dFotosNegocio();
            FN.nCodFoto = 0;//Integer.valueOf( ListaFotos.get(i).cCodTipo );
            FN.nImg = ListaFotos.get(i).uploadBuffer;
            listPhoto.add( FN );
        }
        art.oListFotos = listPhoto; // ListaFotos;
        ListaArticulos.add( art );
        adapter.setArticuloList( ListaArticulos );
        getMontoFinal();
        getListaoArticuloView();
        cleanArticulo();
    }

    private void getListaoArticuloView() {
        if( ListaArticulos.size() > 0 ){
            rvArticulos.getLayoutParams().height = 350;
        }
        else {
            rvArticulos.getLayoutParams().height = ViewGroup.LayoutParams.WRAP_CONTENT;
        }
    }

    private void getMontoFinal(){
        double monto = 0.;
        if( ListaArticulos.size() > 0 ){
            for(int i=0;i<= ListaArticulos.size()-1; i++){
                monto = monto + ListaArticulos.get(i).nMontoSolicitado ;
            }
        }
        etMontoFinal.setText(String.valueOf( monto ));
    }

    private void cleanArticulo() {
        ListaFotos = new ArrayList<>();
        adapterFotos.setFotoList( ListaFotos );
        habilitarArticulo( ListaFotos.size() == 0 );
    }

    public void RegistrarTasacion(View view){

        if ( !ValidaDatos() ){
            return;
        }

        restService= new RestService();
        CC= new inNegocio();
        //Recupera creditos que ya estan guardados
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 102;
        CC.sToken = "";
        CC.sCodUsu = G.sUser.trim();


        clsTasacionCliente.cDoc = etDoc.getText().toString().trim();
        clsTasacionCliente.cNombresApellidos = etNombres.getText().toString().trim().toUpperCase();
        clsTasacionCliente.cMovil = etMovil.getText().toString().trim();
        clsTasacionCliente.cDireccion = etDireccion.getText().toString().trim().toUpperCase();
        clsTasacionCliente.cCorreo = etCorreo.getText().toString().trim();
        clsTasacionCliente.cMotivoEmpeno = etMotivoEmpeno.getText().toString().trim().toUpperCase();
        clsTasacionCliente.nMontoFinal = Double.valueOf( etMontoFinal.getText().toString() );
        clsTasacionCliente.oArticulos = ListaArticulos;

        CC.oTasacionRegistro = clsTasacionCliente;
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                Toast.makeText( Tasacion.this, response.sRespuesta, Toast.LENGTH_SHORT).show();
                if( response.nResultado == 1 ) {
                    CerrarVentana();
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });

    }

    public void CerrarVentana(){
        this.finish();
    }

    public Boolean ValidaDatos(){
        if ( etDoc.getText().length() != 8 ) {
            showPopupValidate("Número de Documento debe ser de 8 digitos.");
            etDoc.requestFocus();
            return  false;
        }
        if ( etNombres.getText().length() == 0 ) {
            showPopupValidate("Debe Ingresar los Nombres y Apellidos.");
            etNombres.requestFocus();
            return  false;
        }
        if ( etMovil.getText().length() != 9 ) {
            showPopupValidate("Número de Celular Incorrecto.");
            etMovil.requestFocus();
            return  false;
        }
        if ( etDireccion.getText().length() == 0 ) {
            showPopupValidate("Ingresar Direccción de Domicilio.");
            etDireccion.requestFocus();
            return  false;
        }
        if ( !etCorreo.getText().toString().trim().equals("") ){
            if ( !Utilidades.validarFormatoEmail( etCorreo.getText().toString().trim() ) ){
                showPopupValidate("Ingresar Correctamene el Correo.");
                etCorreo.requestFocus();
                return false;
            }
        }
        else {
            showPopupValidate("Ingresar Correctamene el Correo.");
            etCorreo.requestFocus();
            return false;
        }
        if ( etMotivoEmpeno.getText().length() == 0 ) {
            showPopupValidate("Ingresar Motivo del Empeño.");
            etMotivoEmpeno.requestFocus();
            return false;
        }
        if ( ListaArticulos.size() == 0 ) {
            showPopupValidate("Ingresar Artículos.");
            return false;
        }
        return true;
    }

    public void Cancelar( View view ){
        LimpiaPantalla();
        habilitarArticulo(true );
    }

    private void LimpiaPantalla() {
        etDoc.setText("");
        etNombres.setText("");
        etMovil.setText("");
        etDireccion.setText("");
        etCorreo.setText("");
        etMotivoEmpeno.setText("");
        etMontoFinal.setText("");

        clsTasacionCliente = new clsTasacionCliente();
        ListaFotos = new ArrayList<>();
        ListaArticulos = new ArrayList<>();

        if ( adapterFotos != null ){
            adapterFotos.setFotoList( ListaFotos );
        }
        if ( adapter != null ){
            adapter.setArticuloList(ListaArticulos);
        }

        getListaoArticuloView();

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        try{
            //final int REQUEST_IMAGE_CAPTURE = 1;
            final int THUMBNAIL_SIZE = 640;
            final int THUMBNAIL_SIZE_2 = 360;

            super.onActivityResult(requestCode, resultCode, data);
            if (resultCode == RESULT_OK) {
                if (requestCode == 1) {
                    if (data.getClipData() == null) {
                        selectedImage = data.getData();
                        Bitmap bmp;
                        Bitmap bmpTempo;
                        bmpTempo = Utilidades.getThumbnail(selectedImage, 80, this);

                        bmp = Utilidades.getThumbnail(selectedImage, 640, this);
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                        bmp.recycle();
                        byte bitmapBytes[] = baos.toByteArray();
                        String uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                        dFotos F;
                        F = new dFotos();
                        F.iFoto = bmpTempo;
                        F.cTipo = spFamilia.getSelectedItem().toString();
                        F.cCodTipo = "";
                        F.uploadBuffer = uploadBuffer;
                        F.cRutaFoto = getRealPathFromURI(selectedImage);
                        //F.cRutaFoto=data.getDataString();
                        F.nId = ListaFotos.size() + 1;
                        ListaFotos.add(F);
                        /*
                        RecyclerView ListaData = findViewById( R.id.rvFotos );
                        ListaData.setHasFixedSize( true );
                        ListaData.setLayoutManager(new LinearLayoutManager(this));
                        ListaData.setAdapter(new clsAdapterListaFotos(ListaFotos));
                        */
                        adapterFotos.setFotoList( ListaFotos );
                    } else {
                        ClipData clipData = data.getClipData();
                        if (clipData != null) {
                            for (int i = 0; i < clipData.getItemCount(); i++) {
                                ClipData.Item item = clipData.getItemAt(i);
                                selectedImage = item.getUri();
                                Bitmap bmp;
                                Bitmap bmpTempo;
                                bmpTempo = Utilidades.getThumbnail(selectedImage, 80, this);
                                bmp = Utilidades.getThumbnail(selectedImage, 640, this);
                                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                                bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                                bmp.recycle();
                                byte bitmapBytes[] = baos.toByteArray();
                                String uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                                dFotos F;
                                F = new dFotos();
                                F.iFoto = bmpTempo;
                                F.cTipo = spFamilia.getSelectedItem().toString();
                                F.cCodTipo = "";
                                F.uploadBuffer = uploadBuffer;
                                F.cRutaFoto = getRealPathFromURI(selectedImage);
                                //F.cRutaFoto=data.getDataString();
                                F.nId = ListaFotos.size() + 1;
                                ListaFotos.add(F);
/*
                                RecyclerView ListaData = findViewById(R.id.rvFotos);
                                ListaData.setHasFixedSize(true);
                                ListaData.setLayoutManager(new LinearLayoutManager(this));
                                ListaData.setAdapter(new clsAdapterListaFotos(ListaFotos));
                                */
                            }
                            adapterFotos.setFotoList( ListaFotos );
                        }
                    }
                }
                else if ( requestCode == REQUEST_IMAGE_CAPTURE ) {
                    Bitmap bitmap = BitmapFactory.decodeFile(currentPhotoPath);
                    //Bundle extras = data.getExtras();
                    //Bitmap imageBitmap = (Bitmap) extras.get("data");
                    //imageView.setImageBitmap(imageBitmap);

                    /*
                    selectedImage = data.getData();
                    Bitmap bmp;
                    Bitmap bmpTempo;
                    bmpTempo = Utilidades.getThumbnail(selectedImage, 80, this);

                    bmp = Utilidades.getThumbnail(selectedImage, 640, this);
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                    bmp.recycle();
                    byte bitmapBytes[] = baos.toByteArray();
                    String uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);
                    */

                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 30, outputStream);
                    //bitmap.recycle();
                    String uploadBuffer = Base64.encodeToString(outputStream.toByteArray(), Base64.DEFAULT);

                    dFotos F;
                    F = new dFotos();
                    F.iFoto = bitmap;
                    F.cTipo = spFamilia.getSelectedItem().toString();
                    F.cCodTipo = "";
                    F.uploadBuffer = uploadBuffer;
                    F.cRutaFoto = currentPhotoPath;//getRealPathFromURI(selectedImage);
                    F.nId = ListaFotos.size() + 1;
                    ListaFotos.add(F);

                    adapterFotos.setFotoList( ListaFotos );
                }

            }
            else{
                habilitarArticulo( ListaFotos.size() == 0 );
            }//onCaptureImageResult(data);
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void onClickEliminar( dFotos delete ){
        int i;
        for( i=0;i<= ListaFotos.size()-1; i++){
            if ( ListaFotos.get(i).nId == delete.nId ){
                //appDatabase.GetVerificacionReferenciaDAO().delete( eVerificacionReferenciaList.get(i) );
                ListaFotos.remove(i);
            }
        }
        adapterFotos.setFotoList( ListaFotos );
        habilitarArticulo( ListaFotos.size() == 0 );
    }

    private void onClickArticuloEliminar( clsArticuloTasacion delete ){
        int i;
        for( i=0;i<= ListaArticulos.size()-1; i++){
            if ( ListaArticulos.get(i).nID == delete.nID ){
                ListaArticulos.remove(i);
            }
        }
        adapter.setArticuloList( ListaArticulos );
        getListaoArticuloView();
        getMontoFinal();
        //habiltarArticulo( ListaArticulos.size() == 0 );
    }

    private String getRealPathFromURI(Uri contentUri) {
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

    public Boolean ValidaDatosArticulo(){
        if ( spModelo.getSelectedItem() == null){
            showPopupValidate("Artículo no Ubicado.");
            spModelo.requestFocus();
            return false;
        }

        if ( !etAnioCompra.getEditableText().toString().trim().equals("") ) {
            if ( Integer.valueOf( etAnioCompra.getText().toString().trim() ) <= 0 ){
                showPopupValidate("Ingresar el Año de Compra.");
                etAnioCompra.requestFocus();
                return false;
            }
        }
        else{
            showPopupValidate("Ingresar el Año de Compra.");
            etAnioCompra.requestFocus();
            return false;
        }

        if ( !etMontoSol.getEditableText().toString().trim().equals("") ) {
            if ( Double.valueOf( etMontoSol.getText().toString().trim() ) <= 0 ){
                showPopupValidate("Ingresar el Monto Solicitado.");
                etMontoSol.requestFocus();
                return false;
            }
        }
        else{
            showPopupValidate("Ingresar el Monto Solicitado.");
            etMontoSol.requestFocus();
            return false;
        }

        if ( spMarca.getSelectedItem().toString().equals("OTROS") ){
            if ( etMarca.getText().length() == 0 ) {
                showPopupValidate("Ingresar la Marca.");
                etMarca.requestFocus();
                return  false;
            }
        }
        if ( spMarca.getSelectedItem().toString().equals("OTROS") ){
            if ( etModelo.getText().length() == 0 ) {
                showPopupValidate("Ingresar el Modelo.");
                etModelo.requestFocus();
                return  false;
            }
        }

        return true;
    }

    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );
        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    String currentPhotoPath;

    protected void takePhoto() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                File photoFile = null;
                try {
                    photoFile = createImageFile();
                } catch (IOException ex) {
                    ex.getMessage();
                }
                if (photoFile != null) {
                    Uri photoURI = FileProvider.getUriForFile(this,
                            "com.example.nsilva.miapp1.provider", photoFile);
                    takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                    startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE );
                }
            }
        } else {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CAMERA)) {
                showPopup("Permisos", "Es necesario que otorgue permisos de cámara para poder tomar una foto.",
                        getString(R.string.common_action_ok), new ActionCallback() {
                            @Override
                            public void onAction() {
                                ActivityCompat.requestPermissions(Tasacion.this,
                                        new String[] {Manifest.permission.CAMERA}, PERMISSION_REQUEST_CAMERA);
                            }
                        } );
            } else {
                ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.CAMERA}, PERMISSION_REQUEST_CAMERA);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CAMERA) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                takePhoto();
            } else {
                if (!ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CAMERA)) {
                    showPopup("Permisos", "Para tomar foto es necesario que otorgue manualmente los permisos de cámara.", "Configuración",
                            new ActionCallback() {
                                @Override
                                public void onAction() {
                                    try {
                                        Intent intent = new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                                        intent.setData(Uri.parse("package:" + getPackageName()));
                                        startActivityForResult(intent, REQUEST_GRANT_PERMISSION_MANUALLY);

                                    } catch ( ActivityNotFoundException e ) {
                                        Intent intent = new Intent(android.provider.Settings.ACTION_MANAGE_APPLICATIONS_SETTINGS);
                                        startActivity(intent);
                                    }
                                }
                            }
                    );
                }
            }
        }
    }

}
