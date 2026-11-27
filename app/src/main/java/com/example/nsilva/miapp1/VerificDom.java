package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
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
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dFotos;
import com.example.nsilva.miapp1.entidad.dVerificacion;
import com.example.nsilva.miapp1.entidad.dVerificacionimagenes;
import com.example.nsilva.miapp1.entidad.eVerificacion;
import com.example.nsilva.miapp1.entidad.eVerificacionFotos;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class VerificDom extends AppCompatActivity implements LocationListener {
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
    public String sTipo;
    public String sTarea;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    private String mDirAbsoluto = null;
    Uri selectedImage;
    ArrayList<dFotos> ListaFotos;
    public List<eVerificacion> V;

    RestService restService_Pagos;
    inNegocio CC_Pagos;
    outNegocio oNegResp_Pagos;

    Button cmdRegistrar;

    private SharedPreferences mPrefs;

    RecyclerView lsfotos;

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
                    appDatabase = AppDatabas.getIntance(VerificDom.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    VerificDom.this.finish();
                    Toast.makeText(VerificDom.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("3",VerificDom.this);
                    if (R.compareTo("1")!=0){
                        VerificDom.this.finish();
                        Toast.makeText(VerificDom.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("3",VerificDom.this);
                    if (R.compareTo("1")!=0){
                        VerificDom.this.finish();
                        Toast.makeText(VerificDom.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(VerificDom.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(VerificDom.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verific_dom);


        cmdRegistrar = (Button) findViewById(R.id.cmdRegistrar);

        ListaFotos=new ArrayList<dFotos>();
        lsfotos=(RecyclerView)findViewById(R.id.lsfotos);

        Latitud=0.0;
        Longitud=0.0;

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sDNI=intent.getStringExtra("sDNI");
        sTipo=intent.getStringExtra("sTipo");
        sTarea=intent.getStringExtra("sTarea");

        if (sTipo==null){
            sTipo="";
        }

        ValidaUsuario();

        appDatabase = AppDatabas.getIntance(VerificDom.this);
        V=appDatabase.GetVerificacionDAO().ListaVerificacionPersona(sDNI);

        if(V.size()>0){
            EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
            TxtData.setText(V.get(0).cDoc);

            TextView lblData = (TextView)findViewById(R.id.LblCliente);
            lblData.setText(V.get(0).cCliente);
            TextView lblData2;
            lblData2= (TextView) findViewById(R.id.lblDireccDom);
            lblData2.setText(V.get(0).cDirecDom);
            lblData2= (TextView) findViewById(R.id.lblDirecNeg);
            lblData2.setText(V.get(0).cDirecNegocio);
            lblData2= (TextView) findViewById(R.id.lblMovil1);
            lblData2.setText(V.get(0).cMovil1);
            lblData2= (TextView) findViewById(R.id.lblMovil2);
            lblData2.setText(V.get(0).cMovil2);


            lblData2= (TextView) findViewById(R.id.lblMontoUltCred);
            lblData2.setText(String.valueOf(V.get(0).nMontoPrestamoUltCred));
            lblData2= (TextView) findViewById(R.id.lblDiasAtrasoPromedio);
            lblData2.setText(String.valueOf(V.get(0).nDiasAtrasoPromUltCred));
            lblData2= (TextView) findViewById(R.id.lblCategoriaCiente);
            lblData2.setText(V.get(0).cCategoria2);
            lblData2= (TextView) findViewById(R.id.lblcuotaspagadas);
            lblData2.setText(String.valueOf(V.get(0).nCuotasPagadas));
            lblData2= (TextView) findViewById(R.id.lblCuotasPendientes);
            lblData2.setText(String.valueOf(V.get(0).nCuotasPendientes));
            lblData2= (TextView) findViewById(R.id.lblCalificExterna);
            lblData2.setText(String.valueOf(V.get(0).nCalifMax));


            if (sDNI.trim().length()>0) {
                TxtData = (EditText)findViewById(R.id.TxtDoc);
                TxtData.setText( sDNI);

            }

            sCodPers="0";
            sCodAge="0";
            sCodCred=String.valueOf(V.get(0).nCodCred);
            sLatitud=String.valueOf(V.get(0).nLatDom);
            sLongitud=String.valueOf(V.get(0).nLonDom);

        }else{

            Toast.makeText(VerificDom.this,"No se encontró los datos de la persona, vuelva a importra datos",Toast.LENGTH_SHORT).show();
            this.finish();

        }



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
                20000, 10, this);


        TextView tv = (TextView) findViewById(R.id.lblMovil1);
        tv.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                TextView tv2 = (TextView) findViewById(R.id.lblMovil1);
                    Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + tv2.getText().toString().trim()));
                startActivity(intent);

            }
        });

    }

    @Override
    protected void onStart() {
        super.onStart();

        //RecuperaNegocio();
    }

    protected void onPause() {
        super.onPause();
        //1

        /*
        mPrefs = getSharedPreferences("userdetails", MODE_PRIVATE);
        SharedPreferences.Editor ed = mPrefs.edit();

        EditText TxtData = (EditText)findViewById(R.id.TxtDoc);
        ed.putString("TxtDoc", TxtData.getText().toString());

        TxtData = (EditText)findViewById(R.id.TxtComentario);
        ed.putString("TxtComentario", TxtData.getText().toString());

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

*/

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


        //final String Metodo = "RecuperaVerificacionDatos";
        appDatabase = AppDatabas.getIntance(VerificDom.this);
        V=appDatabase.GetVerificacionDAO().ListaVerificacionPersona(txtDocB.getText().toString().trim());

        try {

            EditText txtDoc = (EditText) findViewById(R.id.TxtDoc);

            //Carga Data
            if (V.size()==0) {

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

            sCodPers="0";
            TextView lblData2;

            lblData2= (TextView) findViewById(R.id.LblCliente);
            lblData2.setText(V.get(0).cCliente);
            lblData2= (TextView) findViewById(R.id.lblDireccDom);
            lblData2.setText(V.get(0).cDirecDom);
            lblData2= (TextView) findViewById(R.id.lblDirecNeg);
            lblData2.setText(V.get(0).cDirecNegocio);
            lblData2= (TextView) findViewById(R.id.lblMovil1);
            lblData2.setText(V.get(0).cMovil1);
            lblData2= (TextView) findViewById(R.id.lblMovil1);
            lblData2.setText(V.get(0).cMovil2);

            psComentario="";
            sCodAge="";
            sCodCred=String.valueOf(V.get(0).nCodCred);
            sLatitud=String.valueOf(V.get(0).nLonDom);
            sLongitud=String.valueOf(V.get(0).nLonDom);


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }
    }
    public void RecuperaDataNegocio(View view){

        RecuperaNegocio();

    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            new AlertDialog.Builder(this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Salir de Pantalla de Verificacion")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            VerificDom.this.finish();
                        }
                    })
                    .show();

            // Si el listener devuelve true, significa que el evento esta procesado, y nadie debe hacer nada mas
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }


    public void LlamaAMapa(View view){


        Double dLat;
        Double dLong;
        dLat=Double.valueOf(sLatitud).doubleValue();
        dLong=Double.valueOf(sLongitud).doubleValue();
        dLat=dLat-0.0001;
        sLatitudAct=dLat.toString();
        sLongitudAct=dLong.toString();

        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        startActivity(intent);


    }

    public void LlamaRuta(View view){

        sLatitudAct=Double.toString(Latitud);
        sLongitudAct=Double.toString(Longitud);

        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        startActivity(intent);

    }
    public void LlamaRutaNeg(View view){

        sLatitudAct=Double.toString(Latitud);
        sLongitudAct=Double.toString(Longitud);

        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+String.valueOf(V.get(0).nLatNeg)+","+String.valueOf(V.get(0).nLonNeg)));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        startActivity(intent);

    }


    public void LlamaVerFotos(View view){

        EditText TxtData = (EditText)findViewById(R.id.TxtDoc);

        Intent intent = new Intent(this, OfflineVerfotosVerif.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("cDoc", TxtData.getText().toString().trim());
        startActivity(intent);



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
                        F.cTipo = "Verifiacion";
                        F.cCodTipo = "1";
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
                                F.cTipo = "verificacion";
                                F.cCodTipo = "1";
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
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }



    }

    public  boolean ValidaDatos(){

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
            return false;
        }


        txtDocB = (EditText)findViewById(R.id.TxtComentario);
        if (txtDocB.getText().toString().trim().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Ingresar un comentario")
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
            return false;
        }

        txtDocB = (EditText)findViewById(R.id.txtRefVec1);
        if (txtDocB.getText().toString().trim().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Ingresar Comentario de Referencias del Vecino 1")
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
            return false;
        }

        txtDocB = (EditText)findViewById(R.id.txtRefVec2);
        if (txtDocB.getText().toString().trim().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Ingresar Comentario de Referencias del Vecino 2")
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
            return false;
        }

        txtDocB = (EditText)findViewById(R.id.txtRefVec3);
        if (txtDocB.getText().toString().trim().length()==0) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Ingresar Comentario de Referencias del Vecino 3")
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
            return false;
        }

        if (ListaFotos.size()<5) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Debe Registrar por lo menos 5 fotos")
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
            return false;
        }


        return  true;
    }


    public void RegistraVerificacionOnLine(){

        dVerificacion T;
        T= new dVerificacion();

        eVerificacion VF;
        VF= new eVerificacion();
        VF=V.get(0);

        T.cDoc=V.get(0).cDoc;
        T.dFechaReg=V.get(0).dFechaReg;
        T.nCodCred=V.get(0).nCodCred;

        EditText txtData;
        txtData = (EditText)findViewById(R.id.TxtComentario);
        T.cComentario = txtData.getText().toString().trim();

        txtData = (EditText)findViewById(R.id.txtRefVec1);
        T.cReferencia1 = txtData.getText().toString().trim();
        txtData = (EditText)findViewById(R.id.txtRefVec2);
        T.cReferencia2= txtData.getText().toString().trim();
        txtData = (EditText)findViewById(R.id.txtRefVec3);
        T.cReferencia3 = txtData.getText().toString().trim();

        T.cUser= G.GetUser();
        if (Latitud==null){
            Latitud=0.0;
        }
        if (Longitud==null){
            Longitud=0.0;
        }
        T.nLatDom= Latitud;
        T.nLonDom= Longitud;


        //Graba fotos
        int i;
        Date FHoy;
        FHoy=new Date();


        T.oImagenes= new ArrayList<dVerificacionimagenes>();
        dVerificacionimagenes oVI;

        for(i=0;i<=ListaFotos.size()-1;i++){
            oVI= new dVerificacionimagenes();
            oVI.cDoc=txtData.getText().toString().trim();
            oVI.nID=i+1;
            oVI.nImagen=ListaFotos.get(i).uploadBuffer;
            T.oImagenes.add(oVI);
        }


        restService_Pagos= new RestService();
        CC_Pagos= new inNegocio();

        CC_Pagos.nSolicitud=30;
        CC_Pagos.sToken="";
        CC_Pagos.sCodUsu=G.GetUser();
        CC_Pagos.oVerificacion=T;
        CC_Pagos.cDoc=V.get(0).cDoc;

        cmdRegistrar.setEnabled(false);
        Call<outNegocio> Response=restService_Pagos.getServiceNegocio().PostNegocio(CC_Pagos);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp_Pagos=response.body();

                Toast.makeText(VerificDom.this,oNegResp_Pagos.sRespuesta,Toast.LENGTH_SHORT).show();
                if(oNegResp_Pagos.nResultado==1){
                    RegistraVerificacionOffline(true);
                    CerrarVentana();
                }else{
                    cmdRegistrar.setEnabled(true);
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                RegistraVerificacionOffline(false);

                if (t instanceof IOException){

                    Toast.makeText(VerificDom.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(VerificDom.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(VerificDom.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }
                CerrarVentana();

            }


        });

    }

    public void CerrarVentana(){
        this.finish();
    }
    public void RegistraVerificacionOffline(Boolean bRegistroOnline){

        try {

            eVerificacion VF;
            VF= new eVerificacion();
            VF=V.get(0);

            EditText txtData;
            txtData = (EditText)findViewById(R.id.TxtComentario);
            VF.cComentario = txtData.getText().toString().trim();

            txtData = (EditText)findViewById(R.id.txtRefVec1);
            VF.cReferencia1 = txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.txtRefVec2);
            VF.cReferencia2= txtData.getText().toString().trim();
            txtData = (EditText)findViewById(R.id.txtRefVec3);
            VF.cReferencia3 = txtData.getText().toString().trim();

            VF.cUser= G.GetUser();
            if (Latitud==null){
                Latitud=0.0;
            }
            if (Longitud==null){
                Longitud=0.0;
            }
            VF.nLatDom= Latitud;
            VF.nLonDom= Longitud;
            VF.nVerificado=1;
            VF.nCodCred=V.get(0).nCodCred;

            if (bRegistroOnline){
                VF.nEnviado=1;
                VF.nEnvioCorrecto=1;
            }else{
                VF.nEnviado=0;
                VF.nEnvioCorrecto=0;
            }

            appDatabase = AppDatabas.getIntance(this);
            appDatabase.GetVerificacionDAO().update(VF);

            //Graba fotos
            int i;
            Date FHoy;
            FHoy=new Date();

            eVerificacionFotos F;
            for(i=0;i<=ListaFotos.size()-1;i++){
                F=new eVerificacionFotos();
                F.nImagen=ListaFotos.get(i).uploadBuffer;
                txtData = (EditText)findViewById(R.id.TxtDoc);
                F.cDoc= txtData.getText().toString().trim();
                F.cUser=G.GetUser();
                F.nEnviado=0;
                F.dFechareg=FHoy;

                appDatabase.GetVerificacionFotosDAO().insert(F);
            }

            Toast.makeText(this,"Registro de Verificacion Correcto",Toast.LENGTH_SHORT).show();
            this.finish();


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }



    }

    public void GrabaDatos(View view){

        if (ValidaDatos()==false){
            return;
        }

        RegistraVerificacionOnLine();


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

    private static int getPowerOfTwoForSampleRatio(double ratio){
        int k = Integer.highestOneBit((int)Math.floor(ratio));
        if(k==0) return 1;
        else return k;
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

}
