package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class marcadoasistencia extends AppCompatActivity implements AdapterView.OnItemSelectedListener,LocationListener {

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


    String sValida;
    public ClaseGlobal G;
    public List<String> ArrZonas;
    public List<String> ArrDistritos;
    public List<String> ArrActEcon;
    public String psNuevo;
    public String sCodEval;
    public String vDoc;
    public LocationManager locationManager;
    public Double Latitud=0.00;
    public Double Longitud=0.00;
    public int nIndexFoto;
    ImageView iv;
    public List<String> ArrTiposMarcado;

    Bitmap bitmapAsesor1 = null;

    Uri selectedImage;
    private String mDirAbsoluto = null;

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


    public void LLamarCamara(){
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
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marcadoasistencia);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        bitmapAsesor1=null;


        ClsValidaUsuario MyProg;
        MyProg=new ClsValidaUsuario();
        MyProg.execute("tarea 1");

        iv = (ImageView)findViewById(R.id.imageView3);
        iv.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                LLamarCamara();

            }
        });

        Spinner spTipoMarcados = (Spinner)findViewById(R.id.cboTipoMarcado);
        spTipoMarcados.setOnItemSelectedListener(this);
        ArrTiposMarcado=new ArrayList<>();
        ArrTiposMarcado.add("INICIO DE OPERACIONES");
        ArrTiposMarcado.add("FIN DE OPERACIONES");

        ArrayAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrTiposMarcado);
        spTipoMarcados.setAdapter(adapter);

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            //return;
        }
        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
                5000, 1, this);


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


    private  class  ClsValidaUsuario extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {

            //aqui va el proceso a ejecutar en segundo plano
            try{

                ValidaUsuario("1");


            } catch (Exception e) {
                Log.e("ERROR", e.getMessage());
            }


            return null;
        }

        @Override
        protected void onPreExecute(){

            //Aqui se puede inicializar un progressbar a cero y otras variables antes que empieze la tarea;


        }

        @Override
        protected void onPostExecute(String result) {


        }

        @Override
        protected void onProgressUpdate(Integer... values) {

            //Aqui se actualiza el progreess bar para que vaya avanzando

        }

    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Integer i;

        switch (parent.getId()){
            case R.id.cboDist:


                break;



        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }


    @Override
    public void onLocationChanged(Location location) {

        Latitud=location.getLatitude();
        Longitud=location.getLongitude();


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
        Toast.makeText(getBaseContext(), "Gps Esta Apagado!!, Es Obligatorio que Encienda el GPS para Usar la Aplicacion ",
                Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        final int REQUEST_IMAGE_CAPTURE = 1;
        //final int THUMBNAIL_SIZE = 280;
        //final int THUMBNAIL_SIZE = 1024;
        final int THUMBNAIL_SIZE = 640;
        final int THUMBNAIL_SIZE_2 = 360;

        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            if (requestCode == 1){


                String selectedPath=selectedImage.getPath();

                Bitmap bmp = escalarBitmap(mDirAbsoluto,4);


                bitmapAsesor1=bmp;
                    bmp = escalarBitmap(mDirAbsoluto,16);
                    iv = (ImageView)findViewById(R.id.imageView3);
                    iv.setImageBitmap(bmp);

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

    public Boolean ValidaDatos() {

        if (bitmapAsesor1==null){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("No ha tomado la foto del DNI de Reverso")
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

    public void EnviarFoto_A_BD(String sCodUsu, String sFile){

        if (Latitud==null){
            Latitud=0.0;
        }
        if (Longitud==null){
            Longitud=0.0;
        }


        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=55;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.oAsistencia= new clsAsistencia();
        CC.oAsistencia.sCodUsu=sCodUsu;
        CC.oAsistencia.nImg=sFile;
        CC.oAsistencia.sLatitud=String.valueOf(Latitud);
        CC.oAsistencia.sLongitud=String.valueOf(Longitud);

        Spinner spTipoMarcados = (Spinner)findViewById(R.id.cboTipoMarcado);
        CC.oAsistencia.sTipoMarcado=spTipoMarcados.getSelectedItem().toString();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    AlertDialog.Builder builder = new AlertDialog.Builder(marcadoasistencia.this);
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
                    AlertDialog.Builder builder = new AlertDialog.Builder(marcadoasistencia.this);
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

                    Toast.makeText(marcadoasistencia.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(marcadoasistencia.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(marcadoasistencia.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });




    }

    public void GrabaDatos(View view){

        final int THUMBNAIL_SIZE = 640;
        final int THUMBNAIL_SIZE_2 = 360;

        if (ValidaDatos()==false){
            //return;
        }


        try {

                //Registra Foto
                if (bitmapAsesor1 != null) {


                    ByteArrayOutputStream baos;
                    byte bitmapBytes[];
                    String uploadBuffer;

                    baos = new ByteArrayOutputStream();
                    bitmapAsesor1 = Bitmap.createScaledBitmap(bitmapAsesor1, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                    bitmapAsesor1.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                    bitmapBytes = baos.toByteArray();
                    uploadBuffer = Base64.encodeToString(bitmapBytes, Base64.DEFAULT);

                    //Metodo Enviar Foto a BD
                    EnviarFoto_A_BD(G.GetUser(), uploadBuffer);



                }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

}
