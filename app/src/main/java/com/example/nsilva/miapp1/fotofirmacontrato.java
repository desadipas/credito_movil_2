package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import retrofit2.Call;
import retrofit2.Callback;

public class fotofirmacontrato extends AppCompatActivity implements LocationListener {

    ImageView foto_gallery;
    public ClaseGlobal G;
    public String sCodPers;
    public String psComentario;
    public String sCodAge;
    public String sCodCred;
    public String sLatitud;
    public String sLongitud;
    public String sLatitudAct;
    public String sLongitudAct;
    public LocationManager locationManager;
    public Double Latitud;
    public Double Longitud;
    public String sDNI;
    public String sImagen1;
    private String mDirAbsoluto = null;

    EditText TxtDoc;

    Uri selectedImage;
    private SharedPreferences mPrefs;

    private String getCurrentDateAndTime() {
        Calendar c = Calendar.getInstance();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd-HH-mm-­ss");
        String formattedDate = df.format(c.getTime());
        return formattedDate;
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
        setContentView(R.layout.activity_fotofirmacontrato);

        try{

        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDNI=intent.getStringExtra("sDNI");

        //ValidaUsuario("-1");

        TxtDoc=(EditText) findViewById(R.id.TxtDoc);
        TxtDoc.setText("");

        mPrefs = getSharedPreferences("userdetails", MODE_PRIVATE);

        EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
        //TxtData.setText( mPrefs.getString("TxtDoc", ""));

        TextView lblData = (TextView)findViewById(R.id.LblCliente);
        lblData.setText( mPrefs.getString("NomCli", ""));

        lblData = (TextView)findViewById(R.id.textView19);
        lblData.setText( mPrefs.getString("NumFotos", "0"));


        if (sDNI.trim().length()>0) {
            TxtData = (EditText)findViewById(R.id.TxtDoc);
            TxtData.setText( sDNI);

        }

        sCodPers=mPrefs.getString("sCodPers", "0");
        sCodAge=mPrefs.getString("sCodAge", "0");
        sCodCred=mPrefs.getString("sCodCred", "0");
        sLatitud=mPrefs.getString("sLatitud", "0");
        sLongitud=mPrefs.getString("sLongitud", "0");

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

        Criteria criteria = new Criteria();
        criteria.setAccuracy(Criteria.ACCURACY_FINE);
        criteria.setAltitudeRequired(false);
        criteria.setBearingRequired(false);
        criteria.setCostAllowed(true);
        criteria.setPowerRequirement(Criteria.POWER_LOW);
        String provider = locationManager.getBestProvider(criteria, true);

        locationManager.requestLocationUpdates(provider,20000, 10, this);

        Location location=locationManager.getLastKnownLocation(provider);
        Latitud=location.getLatitude();
        Longitud=location.getLongitude();

        } catch (Exception e) {

            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void RecuperaNegocio(){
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


        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

        CC.nSolicitud = 50;
        CC.sToken = "";
        CC.sCodUsu = G.GetUser();
        CC.cDoc=txtDoc.getText().toString().trim();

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

                    if(oNegResp.oFirmaContratoData!=null){
                        sCodPers=String.valueOf(oNegResp.oFirmaContratoData.nCodPers);
                        TextView lblData2= (TextView) findViewById(R.id.textView19);
                        lblData2.setText(String.valueOf(oNegResp.oFirmaContratoData.nNumFotos));

                        lblData2= (TextView) findViewById(R.id.LblCliente);
                        lblData2.setText(oNegResp.oFirmaContratoData.Cliente);

                        sCodAge=String.valueOf(oNegResp.oFirmaContratoData.nCodAge);
                        sCodCred=String.valueOf(oNegResp.oFirmaContratoData.nCodCred);
                        sLatitud=String.valueOf(oNegResp.oFirmaContratoData.nLatitud);
                        sLongitud=String.valueOf(oNegResp.oFirmaContratoData.nLongitud);;

                    }else{

                        AlertDialog.Builder builder = new AlertDialog.Builder(fotofirmacontrato.this);
                        builder.setMessage("No se encontró Datos")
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

                        EditText txtDocB = (EditText)findViewById(R.id.TxtDoc);
                        txtDocB.requestFocus();
                        return;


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
    public void RecuperaDataNegocio(View view){

        RecuperaNegocio();

    }

    public void TomarFoto(View view){

        if(TxtDoc.getText().toString().trim().length()!=8){
            Toast.makeText(this,"Numero de DNI Incorrecto",Toast.LENGTH_SHORT).show();
            return;
        }

        /*
        final int REQUEST_IMAGE_CAPTURE = 1;

        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            //startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
            startActivityForResult(takePictureIntent, 1);
        }

        */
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

    public void EnviarFoto(View view){

        //   Intent intent = new Intent();
        //   intent.setType("image/*");
        //   intent.setAction(Intent.ACTION_GET_CONTENT);//
        //   startActivityForResult(Intent.createChooser(intent, "Select File"),0);
        foto_gallery = (ImageView)findViewById(R.id.ReturnedImageView);

        Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
        startActivityForResult(gallery, 0);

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

                bmp = escalarBitmap(mDirAbsoluto,16);
                ImageView iv = (ImageView)findViewById(R.id.imageView10);
                iv.setImageBitmap(bmp);

                InputStream imageStream = null;
                try {
                    imageStream = getContentResolver().openInputStream(
                            selectedImage);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }

                bmp = BitmapFactory.decodeStream(imageStream);

                //bmp = Bitmap.createScaledBitmap(bmp, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                bmp = escalarBitmap(mDirAbsoluto,1);

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                Bitmap resized = ThumbnailUtils.extractThumbnail(bmp, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2);
                bmp.recycle();
                byte bitmapBytes[] = baos.toByteArray();

                String uploadBuffer = Base64.encodeToString(bitmapBytes,Base64.DEFAULT);


                RestService restService;
                inNegocio CC;

                ProgressDialog pd = null;

                restService = new RestService();
                CC = new inNegocio();

                CC.nSolicitud = 49;
                CC.sToken = "";
                CC.sCodUsu = G.GetUser();
                CC.oFirmaContrato=new clsFirmaContrato();
                CC.oFirmaContrato.psCodUsu=G.GetUser();
                CC.oFirmaContrato.sCodPers=sCodPers;
                CC.oFirmaContrato.nImg=uploadBuffer;
                CC.nLatitud=Latitud;
                CC.nLongitud=Longitud;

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
                            AlertDialog.Builder builder = new AlertDialog.Builder(fotofirmacontrato.this);
                            builder
                                    .setTitle("Atencion!!!")
                                    .setMessage("Registro Correcto")
                                    .setIcon(android.R.drawable.ic_dialog_alert)
                                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int which) {
                                            //Yes button clicked, do something


                                        }
                                    })
                                    .show();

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

            else if (requestCode == 0)
            {

                /*



                */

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

    @Override
    protected void onStart() {
        super.onStart();

        RecuperaNegocio();
    }

    protected void onPause() {
        super.onPause();
        //1

        mPrefs = getSharedPreferences("userdetails", MODE_PRIVATE);
        SharedPreferences.Editor ed = mPrefs.edit();

        EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
        ed.putString("TxtDoc", TxtData.getText().toString());

        TextView lblData = (TextView)findViewById(R.id.LblCliente);
        ed.putString("NomCli", lblData.getText().toString());

        lblData = (TextView)findViewById(R.id.textView19);
        ed.putString("NumFotos", lblData.getText().toString());
        ed.putString("sCodPers", sCodPers);
        ed.putString("sCodAge", sCodAge);
        ed.putString("sCodCred", sCodCred);
        ed.putString("sLatitud", sLatitud);
        ed.putString("sLongitud", sLongitud);


        ed.commit();

    }

}
