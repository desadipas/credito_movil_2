package com.example.nsilva.miapp1;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;
import org.ksoap2.serialization.SoapPrimitive;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.StrictMode;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;


public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_MESSAGE = "com.example.myfirstapp.MESSAGE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


    }

    public void SendMessage(View view) {

        Intent intent = new Intent(this, DisplayMessageActivity.class);
        EditText editText = (EditText) findViewById(R.id.editText);
        String message = editText.getText().toString();
        intent.putExtra(EXTRA_MESSAGE, message);
        startActivity(intent);

    }

    public void RegistraFoto(View view){

        final int REQUEST_IMAGE_CAPTURE = 1;

        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }


    }

    Uri imageUri;
    ImageView foto_gallery;

    public void RegistraFoto2(View view){

     //   Intent intent = new Intent();
     //   intent.setType("image/*");
     //   intent.setAction(Intent.ACTION_GET_CONTENT);//
     //   startActivityForResult(Intent.createChooser(intent, "Select File"),0);
        foto_gallery = (ImageView)findViewById(R.id.ReturnedImageView);

        Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
        startActivityForResult(gallery, 0);

    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {

        super.onConfigurationChanged(newConfig);
        setContentView(R.layout.activity_main);
    }

    Uri selectedImageUri = null;
    Uri selectedImage;

    protected class BitmapDataObject implements Serializable {
        private static final long serialVersionUID = 111696345129311948L;
        public byte[] imageByteArray;
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        final int REQUEST_IMAGE_CAPTURE = 1;
        final int THUMBNAIL_SIZE = 280;

        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 1){

                //Bundle extras = data.getExtras();
                //Bitmap imageBitmap = (Bitmap) extras.get("data");
                //ImageView i = (ImageView)findViewById(R.id.ReturnedImageView);
                //i.setImageBitmap(imageBitmap);

                /*
                Bitmap bm=null;
                if (data != null) {
                    try {
                        bm = MediaStore.Images.Media.getBitmap(getApplicationContext().getContentResolver(), data.getData());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                ImageView ivImage = (ImageView)findViewById(R.id.ReturnedImageView);
                ivImage.setImageBitmap(bm);
               */
            }

            else if (requestCode == 0)
            {

                selectedImage = data.getData();
                String selectedPath=selectedImage.getPath();

                InputStream imageStream = null;
                try {
                    imageStream = getContentResolver().openInputStream(
                            selectedImage);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
                Bitmap bmp = BitmapFactory.decodeStream(imageStream);

                bmp = Bitmap.createScaledBitmap(bmp, THUMBNAIL_SIZE, THUMBNAIL_SIZE, false);

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bmp.compress(Bitmap.CompressFormat.JPEG, 80, baos);
                Bitmap resized = ThumbnailUtils.extractThumbnail(bmp, THUMBNAIL_SIZE, THUMBNAIL_SIZE);
                bmp.recycle();
                byte bitmapBytes[] = baos.toByteArray();

                String uploadBuffer = Base64.encodeToString(bitmapBytes,Base64.DEFAULT);

                // Metodo que queremos ejecutar en el servicio web
                final String Metodo = "GuardarFoto";
                // Namespace definido en el servicio web
                final String namespace = "http://tempuri.org/";
                // namespace + metodo
                final String accionSoap = "http://tempuri.org/GuardarFoto";
                // Fichero de definicion del servcio web
                final String url = "http://190.187.249.245:3306/WebService.asmx";


                try {

                    // Modelo el request
                    SoapObject request = new SoapObject(namespace, Metodo);
                    request.addProperty("nImg", uploadBuffer); // Paso parametros al WS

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
                    SoapPrimitive resultado = (SoapPrimitive) sobre.getResponse();

                    Intent intent = new Intent(this, DisplayMessageActivity.class);
                    EditText editText = (EditText) findViewById(R.id.editText);
                    String message = resultado.toString();

                    intent.putExtra(EXTRA_MESSAGE, message);
                    startActivity(intent);


                } catch (Exception e) {
                    Log.e("ERROR", e.getMessage());
                }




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

    public void LlamaWebService(View view){

// Metodo que queremos ejecutar en el servicio web
        final String Metodo = "DemoProc";
        // Namespace definido en el servicio web
        final String namespace = "http://tempuri.org/";
        // namespace + metodo
        final String accionSoap = "http://tempuri.org/DemoProc";
        // Fichero de definicion del servcio web
        final String url = "http://190.187.249.245:3306/WebService.asmx";


        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            //request.addProperty("Param", "valor"); // Paso parametros al WS

            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy );


            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);

            // Resultado
            SoapPrimitive resultado = (SoapPrimitive) sobre.getResponse();

            Intent intent = new Intent(this, DisplayMessageActivity.class);
            EditText editText = (EditText) findViewById(R.id.editText);
            String message = resultado.toString();
            //String message = "HOLA";
            intent.putExtra(EXTRA_MESSAGE, message);
            startActivity(intent);

            //Log.i("Resultado", resultado.toString());

        } catch (Exception e) {
            //Log.e("ERROR", e.getMessage());

            Intent intent = new Intent(this, DisplayMessageActivity.class);
            EditText editText = (EditText) findViewById(R.id.editText);
            String message = e.getMessage();
            //String message = "HOLA";
            intent.putExtra(EXTRA_MESSAGE, message);
            startActivity(intent);

        }

    }

}
