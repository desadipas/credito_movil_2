package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eDepositos;
import com.example.nsilva.miapp1.service.APICallback;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class EntregaDinero extends BaseActivity {

    ImageView foto_gallery;
    public ClaseGlobal G;
    public String sCodEval;
    Uri selectedImage;
    private SharedPreferences mPrefs;
    public String vDoc;

    clsvoucher oVoucher;
    RestService restService;
    inNegocio CC;
    AppDatabas appDatabase;
    outNegocio oNegResp;
    EditText Txtnumoperacion;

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
        setContentView(R.layout.activity_entrega_dinero);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        Txtnumoperacion = findViewById(R.id.Txtnumoperacion);

        //ValidaUsuario("2");

        mPrefs = getSharedPreferences("userdetails", MODE_PRIVATE);

        EditText TxtData = findViewById(R.id.TxtMonto);
        TxtData.setText( mPrefs.getString("TxtMonto", ""));


    }

    @Override
    protected void onStart() {
        super.onStart();


    }

    protected void onPause() {
        super.onPause();
        //1

        mPrefs = getSharedPreferences("userdetails", MODE_PRIVATE);
        SharedPreferences.Editor ed = mPrefs.edit();

        EditText TxtData = findViewById(R.id.TxtMonto);
        ed.putString("TxtMonto", TxtData.getText().toString());


        ed.commit();

    }

    public void TomarFoto(View view){

        EditText TxtData = findViewById(R.id.Txtnumoperacion);
        if (TxtData.getText().toString().trim().length()==0) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Operacion Invalido")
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
            return;
        }

        final int REQUEST_IMAGE_CAPTURE = 1;

        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }


    }

    public void EnviarFoto(View view){

        EditText TxtData = findViewById(R.id.Txtnumoperacion);
        if (TxtData.getText().toString().trim().length()==0) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Numero de Operacion Invalido")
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
            return;
        }

        if (ValidaDatos()==false){
            return;
        }

        //   Intent intent = new Intent();
        //   intent.setType("image/*");
        //   intent.setAction(Intent.ACTION_GET_CONTENT);//
        //   startActivityForResult(Intent.createChooser(intent, "Select File"),0);
        foto_gallery = findViewById(R.id.ReturnedImageView);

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

                bmp = Bitmap.createScaledBitmap(bmp, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2, false);

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bmp.compress(Bitmap.CompressFormat.JPEG, 85, baos);
                Bitmap resized = ThumbnailUtils.extractThumbnail(bmp, THUMBNAIL_SIZE, THUMBNAIL_SIZE_2);
                bmp.recycle();
                byte[] bitmapBytes = baos.toByteArray();

                String uploadBuffer = Base64.encodeToString(bitmapBytes,Base64.DEFAULT);
                EditText TxtData = findViewById(R.id.TxtMonto);
                EditText Txtnumoperacion = findViewById(R.id.Txtnumoperacion);

                //RegistraFotoEntregaDinero(uploadBuffer,TxtData.getText().toString().trim(),"1",Txtnumoperacion.getText().toString().trim());
                ValidarRegistro(uploadBuffer,TxtData.getText().toString().trim(),"1",Txtnumoperacion.getText().toString().trim());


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

    public void CerrarVentana(){
        this.finish();
    }

    public void RegistraFotoEntregaDinero(String uploadBuffer, String sMonto, String sAgencia,String cNumOperacion){

        AppDatabas appDatabase;
        RestService restService;
        inNegocio CC;

        ProgressDialog pd = null;

        restService = new RestService();
        CC = new inNegocio();

        CC.nSolicitud = 46;
        CC.oVoucher=new clsvoucher();
        CC.oVoucher.cCodUsu=G.GetUser();
        CC.oVoucher.iFoto=uploadBuffer;
        CC.oVoucher.nCodAge=Integer.valueOf(sAgencia);
        CC.oVoucher.nMonto=Double.valueOf(sMonto);
        CC.oVoucher.cNumOperacion=cNumOperacion;

        oVoucher=new clsvoucher();
        oVoucher=CC.oVoucher;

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

                    AppDatabas appDatabase;
                    eDepositos D;
                    D= new eDepositos();
                    D.cUser=G.sUser;
                    D.nMonto=oVoucher.nMonto;
                    appDatabase = AppDatabas.getIntance(EntregaDinero.this);
                    appDatabase.GetDepositosDAO().insert(D);

                    AlertDialog.Builder builder = new AlertDialog.Builder(EntregaDinero.this);
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            CerrarVentana();
                                            dialog.cancel();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();


                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(EntregaDinero.this);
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

                if (t instanceof IOException) {


                } else {

                }
            }
        });


    }

    public void RegistraEntregaEfectivo(View view){

        if (ValidaDatos()==false){
            return;
        }

        final String Metodo = "RegistraEntregaEfectivo";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RegistraEntregaEfectivo";

        String url = G.GetURL();


        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            EditText TxtData = findViewById(R.id.TxtMonto);
            request.addProperty("sMonto", TxtData.getText().toString().trim());
            request.addProperty("sCodAge", "1");
            request.addProperty("psUser", G.GetUser());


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

            if (codmessage.compareTo("1")==0){
                this.finish();
            }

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

    public Boolean ValidaDatos(){

        EditText TxtData = findViewById(R.id.TxtMonto);
        if (isNumeric(TxtData.getText().toString().trim())==false) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Valor de Monto A Entregar es Incorrecto")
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

        TxtData = findViewById(R.id.TxtMonto);

        if (Double.parseDouble(TxtData.getText().toString().trim())<=0 ){
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto a Entregar debe ser mayor a Cero")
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

    public void ValidarRegistro(String uploadBuffer, String sMonto, String sAgencia,String cNumOperacion){
        restService= new RestService();
        CC= new inNegocio();
        appDatabase = AppDatabas.getIntance(this);
        CC.nSolicitud = 114;
        CC.sCodUsu = G.sUser.trim();
        CC.cCodCat = cNumOperacion.trim();
        showLoading();
        restService.getServiceNegocioNew(CC, new APICallback<outNegocio>() {
            @Override
            public void onSuccess(outNegocio response) {
                hideLoading();
                oNegResp = response;
                if( response.nResultado == 2 ) {
                    Log.i("ValidarRegistro",String.valueOf( response.nResultado ));
                    showPopupValidate( response.sRespuesta );
                }
                else if( response.nResultado == 1 ) {
                    RegistraFotoEntregaDinero( uploadBuffer,sMonto,sAgencia,cNumOperacion );
                }
            }

            @Override
            public void onFailure(int errorCode, String errorMessage, outNegocio errorResponse) {
                hideLoading();
                showPopupValidate(errorMessage);
            }
        });
    }

}
