package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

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

public class SubirFotos extends AppCompatActivity {

    ImageView foto_gallery;
    public ClaseGlobal G;
    public String sCodEval;
    Uri selectedImage;
    private SharedPreferences mPrefs;
    public String vDoc;
    private String mDirAbsoluto = null;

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
        setContentView(R.layout.activity_subir_fotos);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        vDoc=intent.getStringExtra("vDoc");

        ValidaUsuario("1");

        if (vDoc!=null){
            if (vDoc.length()==8) {

                EditText txtData = (EditText)findViewById(R.id.TxtDoc);
                txtData.setText(vDoc);
                //RecuperaDataNegocio();
                //txtData.setText(vDoc);
            }

        }
        mPrefs = getSharedPreferences("userdetails", MODE_PRIVATE);

        EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
        TxtData.setText( mPrefs.getString("TxtDoc", ""));

        TextView lblData = (TextView)findViewById(R.id.LblCliente);
        lblData.setText( mPrefs.getString("NomCli", ""));

        lblData = (TextView)findViewById(R.id.textView19);
        lblData.setText( mPrefs.getString("NumFotos", "0"));
        sCodEval=mPrefs.getString("sCodEval", "0");

        if (vDoc!=null){
            if (vDoc.length()==8) {

                EditText txtData = (EditText)findViewById(R.id.TxtDoc);
                txtData.setText(vDoc);
                //RecuperaDataNegocio();
                //txtData.setText(vDoc);
            }
        }

    }

    @Override
    protected void onStart() {
        super.onStart();

        RecuperaDataNegocio();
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
        ed.putString("sCodEval", sCodEval);

        ed.commit();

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

        /*
        final int REQUEST_IMAGE_CAPTURE = 1;

        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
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

    public void RecuperaDataNegocio(){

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


        final String Metodo = "RecuperaDatosFotos";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaDatosFotos";

        String url = G.GetURL();

        try {

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psDoc", txtDoc.getText().toString()); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);
            SoapObject obj1 = (SoapObject) sobre.getResponse();

            //Carga Data
            if (obj1.getProperty(1) == null) {

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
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

                txtDocB.requestFocus();
                return;
            }

            //CARGA DATA

            sCodEval=obj1.getProperty(0).toString();
            TextView lblData2= (TextView) findViewById(R.id.textView19);
            lblData2.setText(obj1.getProperty(1).toString());

            lblData2= (TextView) findViewById(R.id.LblCliente);
            lblData2.setText(obj1.getProperty(2).toString());

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void RecuperaNegocio(View view){

        RecuperaDataNegocio();
    }

    public void EnviarFoto(View view){

        if (ValidaDatos()==false){
            return;
        }

        //   Intent intent = new Intent();
        //   intent.setType("image/*");
        //   intent.setAction(Intent.ACTION_GET_CONTENT);//
        //   startActivityForResult(Intent.createChooser(intent, "Select File"),0);
        foto_gallery = (ImageView)findViewById(R.id.ReturnedImageView);

        Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
        startActivityForResult(gallery, 0);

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

                //selectedImage = data.getData();
                String selectedPath=selectedImage.getPath();

                InputStream imageStream = null;
                try {
                    imageStream = getContentResolver().openInputStream(
                            selectedImage);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
                Bitmap bmp = BitmapFactory.decodeStream(imageStream);

                //bmp = Bitmap.createScaledBitmap(bmp, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);
                bmp = escalarBitmap(mDirAbsoluto,1);

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bmp.compress(Bitmap.CompressFormat.JPEG, 30, baos);
                Bitmap resized = ThumbnailUtils.extractThumbnail(bmp, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2);
                bmp.recycle();
                byte bitmapBytes[] = baos.toByteArray();

                String uploadBuffer = Base64.encodeToString(bitmapBytes,Base64.DEFAULT);

                final String Metodo = "GuardarFotoNegocio";
                final String namespace = "http://tempuri.org/";
                final String accionSoap = "http://tempuri.org/GuardarFotoNegocio";

                String url = G.GetURL();


                try {

                    // Modelo el request
                    SoapObject request = new SoapObject(namespace, Metodo);
                    request.addProperty("nImg", uploadBuffer);
                    request.addProperty("sCodEval", sCodEval);

                    // PropertyInfo inputArgs = new PropertyInfo();
                    // inputArgs.setName("nImg");
                    //inputArgs.setValue(bitmapBytes);
                    //inputArgs.setType(byte.class);
                    //request.addProperty(inputArgs);

                    // Modelo el Sobre
                    SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
                    sobre.dotNet = true;
                    sobre.setOutputSoapObject(request);

                    StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
                    StrictMode.setThreadPolicy(policy );


                    // Modelo el transporte
                    HttpTransportSE transporte = new HttpTransportSE(url,25000);

                    // Llamada
                    transporte.call(accionSoap, sobre);

                    // Resultado
                    SoapObject obj1 = (SoapObject) sobre.getResponse();

                    String codmessage = obj1.getProperty(0).toString();
                    String message = obj1.getProperty(1).toString();

                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setMessage(message)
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



                } catch (Exception e) {
                    Log.e("ERROR", e.getMessage());
                }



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

    public Boolean ValidaDatos(){

        EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
        if (TxtData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Documento debe ser de 8 digitos, Digite el Documento y debe Buscar al Cliente")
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

        TextView lblData = (TextView)findViewById(R.id.LblCliente);
        if (lblData.getText().toString().trim().length()==0){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Digite el Documento y debe Buscar al Cliente")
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


    public void LlamaRegistrarSolicitud(View view){
        //Intent intent = new Intent(this, SolCred.class);
        //intent.putExtra("DatosGloables", G);
        //EditText txtData = (EditText)findViewById(R.id.TxtDoc);
        //intent.putExtra("vDoc", txtData.getText().toString().trim());
        //startActivity(intent);
        this.finish();
    }
}
