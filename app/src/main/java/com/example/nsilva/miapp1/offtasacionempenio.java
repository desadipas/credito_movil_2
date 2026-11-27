package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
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
import com.example.nsilva.miapp1.entidad.eArticuloFamilia;
import com.example.nsilva.miapp1.entidad.eArticuloMarcas;
import com.example.nsilva.miapp1.entidad.eArticuloModelo;
import com.example.nsilva.miapp1.entidad.eTarifarioAgencia;
import com.example.nsilva.miapp1.entidad.eTasacion;
import com.example.nsilva.miapp1.entidad.eTasacionimagenes;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class offtasacionempenio extends AppCompatActivity implements AdapterView.OnItemSelectedListener{

    public ClaseGlobal G;

    Spinner cbofamilia;
    Spinner cbomarca;
    Spinner cbomodelo;
    EditText txtotrafam;
    EditText txtotramarca;
    EditText txtotromodelo;
    EditText txtprestamo;
    TextView lblcuota;
    Button cmdtomarfoto;
    Button cmdaddsolicitud;

    List<eArticuloFamilia> ListaFamilias;
    List<eArticuloMarcas> ListaMarcas;
    List<eArticuloModelo> ListaModelos;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


    List<String> ArrMarcas;
    List<String> ArrFamilias;
    List<String> ArrModelos;

    private String mDirAbsoluto = null;
    Uri selectedImage;
    ArrayList<dFotos> ListaFotos;
    String vDoc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offtasacionempenio);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");

        ListaFotos=new ArrayList<dFotos>();

        //Carga Familias
        appDatabase = AppDatabas.getIntance(this);
        ListaFamilias=appDatabase.GetArticulofamiliaDAO().ListaFamilias();


        ArrFamilias=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaFamilias.size()-1;i++){
            ArrFamilias.add(String.format("%1$-100s",ListaFamilias.get(i).cNomFamilia)+String.valueOf(ListaFamilias.get(i).nIDFam));
        }

        Spinner spData = (Spinner)findViewById(R.id.cbofamilia);
        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrFamilias);
        spData.setAdapter(adapter);

        cbofamilia = (Spinner)findViewById(R.id.cbofamilia);
        cbomarca = (Spinner)findViewById(R.id.cbomarca);
        cbomodelo = (Spinner)findViewById(R.id.cbomodelo);

        txtotrafam=(EditText) findViewById(R.id.txtotrafam);
        txtotramarca=(EditText) findViewById(R.id.txtotramarca);
        txtotromodelo=(EditText) findViewById(R.id.txtotromodelo);
        txtprestamo=(EditText) findViewById(R.id.txtprestamo);
        lblcuota=(TextView) findViewById(R.id.lblcuota);
        cmdtomarfoto=(Button) findViewById(R.id.cmdtomarfoto);
        cmdaddsolicitud=(Button) findViewById(R.id.cmdaddsolicitud);

        cbofamilia.setOnItemSelectedListener(this);
        cbomarca.setOnItemSelectedListener(this);
        cbomodelo.setOnItemSelectedListener(this);

        txtprestamo.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before,
                                      int count) {
                Double nMontCuota;
                nMontCuota=0.0;
                String sTasa;

                appDatabase = AppDatabas.getIntance(offtasacionempenio.this);
                sTasa="23.00";
                List<eTarifarioAgencia> T;
                T=appDatabase.GetTarifarioagenciaDAO().ListaTarifario(Integer.valueOf(G.sCodAge),5);
                if(T!=null){
                    if(T.size()>0){
                        sTasa=String.valueOf(T.get(0).nTasaComp);
                    }
                }
                if(isNumeric(txtprestamo.getText().toString().trim())){
                    nMontCuota=G.MontoCuota_2(Double.valueOf(txtprestamo.getText().toString().trim()),1,Double.valueOf(sTasa),1,G.GetTarifario(),5,30);
                    DecimalFormat D;
                    D= new DecimalFormat("#.##");
                    lblcuota.setText(D.format(nMontCuota));
                }

            }

            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {

            }

            public void afterTextChanged(Editable s) {

            }
        });

    }

    public void CargaMarcas(int pnFamilia){
        appDatabase = AppDatabas.getIntance(this);
        ListaMarcas=appDatabase.GetArticuloMarcasDAO().ListaMarcas(pnFamilia);


        ArrMarcas=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaMarcas.size()-1;i++){
            ArrMarcas.add(String.format("%1$-100s",ListaMarcas.get(i).cNomMarca)+String.valueOf(ListaMarcas.get(i).nCodMarca));
        }

        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrMarcas);
        cbomarca.setAdapter(adapter);

    }

    public void CargaModelos(int pnCdoMArca){
        appDatabase = AppDatabas.getIntance(this);
        ListaModelos=appDatabase.GetArticuloModeloDAO().ListaModelos(pnCdoMArca);


        ArrModelos=new ArrayList<>();

        Integer i;
        for (i=0;i<=ListaModelos.size()-1;i++){
            ArrModelos.add(String.format("%1$-100s",ListaModelos.get(i).cNomModelo)+String.valueOf(ListaModelos.get(i).nCodModelo));
        }

        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrModelos);
        cbomodelo.setAdapter(adapter);

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        Integer i;
        Spinner spZonas;
        ArrayAdapter adapter;

        switch (parent.getId()){
            case R.id.cbofamilia:

                CargaMarcas(Integer.valueOf(ArrFamilias.get(position).toString().substring(ArrFamilias.get(position).toString().length() - 12).toString().trim()));

                if(ListaFamilias.get(position).cNomFamilia.toUpperCase().compareTo("OTROS")==0){
                    txtotrafam.setText("");
                    txtotrafam.setEnabled(true);
                    txtotrafam.requestFocus();
                    txtprestamo.setEnabled(true);
                    txtprestamo.setText("0.00");
                }else{
                    txtotrafam.setText("");
                    txtotrafam.setEnabled(false);
                    txtprestamo.setEnabled(false);
                }

                break;

            case R.id.cbomarca:

                CargaModelos(Integer.valueOf(ArrMarcas.get(position).toString().substring(ArrMarcas.get(position).toString().length() - 12).toString().trim()));

                if(ListaMarcas.get(position).cNomMarca.toUpperCase().compareTo("OTROS")==0){
                    txtotramarca.setText("");
                    txtotramarca.setEnabled(true);
                    txtotramarca.requestFocus();
                    txtprestamo.setEnabled(true);
                    txtprestamo.setText("0.00");

                }else{
                    txtotramarca.setText("");
                    txtotramarca.setEnabled(false);
                    txtprestamo.setEnabled(false);
                }

                break;
            case R.id.cbomodelo:
                if(ListaModelos.get(position).cNomModelo.toUpperCase().compareTo("OTROS")==0){
                    txtotromodelo.setText("");
                    txtotromodelo.setEnabled(true);
                    txtotromodelo.requestFocus();
                    txtprestamo.setEnabled(true);
                    txtprestamo.setText("0.00");
                }else{
                    txtotromodelo.setText("");
                    txtotromodelo.setEnabled(false);
                    txtprestamo.setEnabled(false);
                    txtprestamo.setText(String.valueOf(ListaModelos.get(position).nValorXGrUni));
                }
                break;

        }


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        final int REQUEST_IMAGE_CAPTURE = 1;
        //final int THUMBNAIL_SIZE = 1024;
        final int THUMBNAIL_SIZE = 640;
        final int THUMBNAIL_SIZE_2 = 360;

        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 1){

                String selectedPath=selectedImage.getPath();
                Bitmap bmp = escalarBitmap(mDirAbsoluto,4);
                Bitmap bmpTempo;
                bmp = escalarBitmap(mDirAbsoluto,16);

                //ImageView iv = (ImageView)findViewById(R.id.imageView10);
                //iv.setImageBitmap(bmp);
                bmpTempo=bmp;

                InputStream imageStream = null;
                try {
                    imageStream = getContentResolver().openInputStream(
                            selectedImage);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }

                bmp = BitmapFactory.decodeStream(imageStream);
                bmp = escalarBitmap(mDirAbsoluto,1);

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                bmp.recycle();
                byte bitmapBytes[] = baos.toByteArray();
                String uploadBuffer = Base64.encodeToString(bitmapBytes,Base64.DEFAULT);

                //final String Metodo = "GuardarFotoFirmaContrato";

                dFotos F;
                F= new dFotos();
                F.iFoto=bmpTempo;
                F.cTipo="FOTO ARTICULO";
                F.cCodTipo="0";
                F.uploadBuffer=uploadBuffer;

                ListaFotos.add(F);
                RecyclerView ListaData = (RecyclerView) findViewById(R.id.lstfotos);
                ListaData.setHasFixedSize(true);
                ListaData.setLayoutManager(new LinearLayoutManager(this));
                ListaData.setAdapter(new clsAdapterListaFotos(ListaFotos));

            }

            else if (requestCode == 0)
            {


            }//onCaptureImageResult(data);
        }

 /*
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            ImageView i = (ImageView)findViewById(R.id.ReturnedImageView);
            i.setImageBitmap(imageBitmap);
        }
  */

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

    public void messagebox(String psMensaje){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(psMensaje)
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

    public boolean ValidaDatos(){

        if (cbofamilia.getSelectedItem().toString().toUpperCase().substring(0,10).trim().compareTo("OTROS")==0){
            if(txtotrafam.getText().toString().trim().length()==0){
                messagebox("Debe Ingresar el nombre de la nueva Familia");
                return  false;
            }
        }
        if (cbomarca.getSelectedItem().toString().toUpperCase().substring(0,10).trim().compareTo("OTROS")==0){
            if(txtotramarca.getText().toString().trim().length()==0){
                messagebox("Debe Ingresar el nombre de la nueva Marca");
                return  false;
            }
        }
        if (cbomodelo.getSelectedItem().toString().toUpperCase().substring(0,10).trim().compareTo("OTROS")==0){
            if(txtotromodelo.getText().toString().trim().length()==0){
                messagebox("Debe Ingresar el nombre del Nuevo Modelo");
                return  false;
            }
        }
        if(!isNumeric(txtprestamo.getText().toString().trim())){
            messagebox("Monto de Prestamo Incorrecto");
            return  false;
        }

        if(ListaFotos.size()<3){
            messagebox("Debe Registrar por lo menos 3 fotos del Articulo");
            return  false;
        }

        return  true;
    }

    public void RegistraTasacion(View v){

        if (!ValidaDatos()){
            return;
        }

        appDatabase = AppDatabas.getIntance(offtasacionempenio.this);

        eTasacion oTasacion;
        oTasacion= new eTasacion();

        oTasacion.cDoc=vDoc;
        if (cbofamilia.getSelectedItem().toString().toUpperCase().substring(0,10).trim().compareTo("OTROS")==0){
            oTasacion.cNomFamilia=txtotrafam.getText().toString().trim();
            oTasacion.nCodFamilia=-1;

        }else{
            oTasacion.cNomFamilia=cbofamilia.getSelectedItem().toString().toUpperCase().substring(0,70).trim();
            oTasacion.nCodFamilia=Long.valueOf(cbofamilia.getSelectedItem().toString().toUpperCase().substring(cbofamilia.getSelectedItem().toString().length()-10).trim());
        }

        if (cbomarca.getSelectedItem().toString().toUpperCase().substring(0,10).trim().compareTo("OTROS")==0){
            oTasacion.cNomMarca=txtotramarca.getText().toString().trim();
            oTasacion.nCodMarca=-1;

        }else{
            oTasacion.cNomMarca=cbomarca.getSelectedItem().toString().toUpperCase().substring(0,70).trim();
            oTasacion.nCodMarca=Long.valueOf(cbomarca.getSelectedItem().toString().toUpperCase().substring(cbomarca.getSelectedItem().toString().length()-10).trim());
        }

        if (cbomodelo.getSelectedItem().toString().toUpperCase().substring(0,10).trim().compareTo("OTROS")==0){
            oTasacion.cNomModelo=txtotromodelo.getText().toString().trim();
            oTasacion.nCodModelo=-1;

        }else{
            oTasacion.cNomModelo=cbomodelo.getSelectedItem().toString().toUpperCase().substring(0,70).trim();
            oTasacion.nCodModelo=Long.valueOf(cbomodelo.getSelectedItem().toString().toUpperCase().substring(cbomodelo.getSelectedItem().toString().length()-10).trim());
        }

        oTasacion.cUser=G.sUser;
        oTasacion.nMontoTasado=Double.valueOf(txtprestamo.getText().toString().trim());

        appDatabase.GetTasacionDAO().insert(oTasacion);
        oTasacion.nID=appDatabase.GetTasacionDAO().ListaMaxTasacion(vDoc);

        int i;
        eTasacionimagenes oTasaImagen;
        for(i=0;i<=ListaFotos.size()-1;i++){
            oTasaImagen=new eTasacionimagenes();
            oTasaImagen.cDoc=vDoc;
            oTasaImagen.cCodTipo=ListaFotos.get(i).cCodTipo;
            oTasaImagen.nIDtasacion=oTasacion.nID;
            oTasaImagen.nImagen=ListaFotos.get(i).uploadBuffer;

            appDatabase.GetTasacionimagenesDAO().insert(oTasaImagen);
        }

        Toast.makeText(this,"Registro de Tasacion Correcto",Toast.LENGTH_SHORT).show();
        this.finish();
    }


}
